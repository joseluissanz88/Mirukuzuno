class CronService extends TimerInterface {


    #loginservice
    #guardservice
    #mobileservice
    #locationservice;
    #timercron

    constructor() {

        super();

        this.#loginservice = new LoginService();
        this.#mobileservice = new MobileService();
        this.#guardservice = new GuardsService();
        this.#locationservice = new LocationService();
        this.#timercron=new TimerService(this);
        this.#timercron.setInterval(60000)


    }



    async registerLiveInfo() {



        this.#timercron.start();
    
        if (await this._canActive()==false)  {

            throw new Error("You have  not got any guardian. Please, you add some guardian for active geolocation features")

        }
     

    }


    stopRegisterLiveInfo() {



        this.#timercron.stop();
     

    }


    async timer() {

        let location;
        let battery;
        let json;
        let url;
        let headers;
        let token;
        let retval;


        
        if (await this._canActive()==true)  {

            this.#timercron.stop();
            try {


                location=await this.#locationservice.getCurrentLocation();
                battery=BatteryService.getInstance().getLevel();
                json=new Object();
                json.lat=location.latitude;
                json.lng=location.longitude;
                json.batery=battery;
                json.id_mobile=this.#loginservice.getAuthUser().getMobileid();
                json=JSON.stringify(json);
                

        

                
        
                token = await this.#loginservice.getToken();
        
                url = (new AppConst()).BACKENDURL + "/Cron/LiveInfo/" + this.#loginservice.getAuthUser().getMobileid();
                headers = new Headers();
                headers.append("Content-Type", "application/json");
                headers.append("Authorization", "Bearer " + token);
                retval = await fetch(url, {
                    method: 'PUT', // *GET, POST, PUT, DELETE, etc.
                    mode: 'cors', // no-cors, *cors, same-origin
                    cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
                    credentials: 'include', // include, *same-origin, omit
                    headers: headers,
                    //redirect: 'follow', // manual, *follow, error
                    referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
                    body: json
                })
        
        
                if (retval.status != 201) {
        
                    throw new Error("Error to update info")
        
        
                }
        



            }
            catch(e) {

                console.log(e);

            }
            finally {

                this.#timercron.start();
     

            }
     

        }
        
    }


    async _canActive()  {


        let retval;
        let hasgotmobile;
        let hasgotguards

        retval=false;
        
        try  {



            hasgotmobile=this.#mobileservice.hasgotMobile(); 
            hasgotguards=await this.#guardservice.hasgotGuards() 
            retval=(hasgotmobile==true && hasgotguards==true);

        }
        catch(e) {


        }

        return retval;


    }


}