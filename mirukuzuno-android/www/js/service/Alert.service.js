class AlertService extends TimerInterface {

    #loginservice
    #guardservice
    #mobileservice
    #callservice
    #locationservice;
    #messengerservice
    #active;
    #timerAlert
    #timerRecord;
    #timerSendrecord
    #captureAudioService
    constructor() {

        super()
        this.#loginservice = new LoginService();
        this.#mobileservice = new MobileService();
        this.#guardservice = new GuardsService();
        this.#callservice = new DialCallerService();
        this.#locationservice = new LocationService();
        this.#messengerservice = MobileMessengerFactory.getInstance("SMS");
        this.#active = false;
        this.#timerAlert = new TimerService(this);
        this.#timerAlert.setInterval(300000);
        this.#timerRecord = new TimerService(this);
        this.#timerRecord.setInterval(180000);
        this.#timerSendrecord = new TimerService(this);
        this.#timerSendrecord.setInterval(100);
        this.#captureAudioService = new CaptureAudioService();


        if (localStorage.getItem("encryptationkey") == null || localStorage.getItem("encryptationkey").trim() == "") {

            localStorage.setItem("encryptationkey", "MIRUKUZUNO")
        }

        this.#timerSendrecord.start();

    }


    isActive() {


        return this.#active;


    }

    async startAlert() {


        if (await this.#canActive() == true) {

            try {
                await this.#actviveServerAlert();
                this.#callGuards();
                //this.#smsGuards();
            }
            catch (e) {


            }


            try {
                if (this.#captureAudioService.isCapturing() == false) {
                    await this.#captureAudioService.start();
                }
            }
            catch (e) {


            }

            this.#active = true;
            this.#timerAlert.start();
            this.#timerRecord.start();






        }
        else {

            throw new Error("You have  not got any guardian. Please, you add some guardian for active geolocation features")



        }


    }


    async stopAlert() {


        if (await this.#canActive() == true) {

            this.#active = false;
            this.#timerAlert.stop();
            try {



                await this.#deactviveServerAlert();
            }
            catch (e) {


            }
            finally {
                await this.#proccessRecord();
            }


        }
        else {

            throw new Error("You have  not got any guardian. Please, you add some guardian for active geolocation features")



        }


    }


    async timer(currenttimer) {


        if (currenttimer == this.#timerAlert && await this.#isMarkViewAlert() == false) {

            this.#timerAlert.stop();
            this.#callGuards();
            //this.#smsGuards();

            if (this.isActive() == true) {

                this.#timerAlert.start();

            }

        }
        else if (currenttimer == this.#timerRecord) {


            this.#timerRecord.stop();

            await this.#proccessRecord();


            if (this.isActive() == true) {

                try {

                    if (this.#captureAudioService.isCapturing() == false) {
                        await this.#captureAudioService.start();
                    }
                }
                catch (e) {

                }

                this.#timerRecord.start();

            }



        }
        else if (currenttimer == this.#timerSendrecord) {

            this.#timerSendrecord.stop();
            await this.#sendRecordsToServer();
            this.#timerSendrecord.start();
        

        }
    }


    async #canActive() {

        let retval;
        let hasgotmobile;
        let hasgotguards

        retval = false;

        try {



            hasgotmobile = this.#mobileservice.hasgotMobile();
            hasgotguards = await this.#guardservice.hasgotGuards()
            retval = (hasgotmobile == true && hasgotguards == true);

        }
        catch (e) {


        }

        return retval;


    }



    async #actviveServerAlert() {

        let url;
        let headers;
        let token;
        let retval;


        retval = new Array();

        token = await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/Mobile/ActiveAlert/" + this.#loginservice.getAuthUser().getMobileid();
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
        })


        if (retval.status != 201) {

            throw new Error("Error to active alert")


        }

    }

    async #deactviveServerAlert() {

        let url;
        let headers;
        let token;
        let retval;


        retval = new Array();

        token = await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/Mobile/DeactiveAlert/" + this.#loginservice.getAuthUser().getMobileid();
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
        })


        if (retval.status != 201) {

            throw new Error("Error to deactive alert")


        }

    }


    async #isMarkViewAlert() {

        let retval;


        retval = false;


        try {
            retval = await this.#mobileservice.getMobile(this.#loginservice.getAuthUser().getMobileid());
            retval = retval.viewalert;
        }
        catch (e) {


        }


        return retval;

    }


    async #callGuards() {


        let guards;
        let result;
        let i;
        i = 0;




        guards = await this.#guardservice.getDownloadedGuards();

        while (i < guards.length) {


            this.#callservice.setPhonecall(guards[i].phone);

            try {


                result = await this.#callservice.callPhone();
                if (result.trim().toUpperCase() == "OK") {

                    calling = true;

                }

            }
            catch (e) {




            }

            i++;

        }





    }



    async #smsGuards() {

        let location;
        let guards;
        let i;
        i = 0;



        this.#loginservice.getAuthUser();
        location = await this.#locationservice.getCurrentLocation();
        guards = await this.#guardservice.getDownloadedGuards();

        while (i < guards.length) {



            try {

                await this.#messengerservice.send(guards[i].phone, "Acabo de activar una alerta porque estoy en problemas, estoy en la siguiente localización  http://maps.google.com/maps?q=" + location.latitude + "," + location.longitude + "Utiliza la siguiente URL: "+ ((new AppConst())).BACKENDURL + "?" + guards[i].token +" para saber más.");


            }
            catch (e) {




            }

            i++;

        }





    }


    async #proccessRecord() {

        let record;
        let forensic;
        let processrecord;
        let db;
        try {


            if (this.#captureAudioService.isCapturing() == true) {


                record = await this.#captureAudioService.stop();
                forensic = new ForensicEncryptationService(localStorage.getItem("encryptationkey"))
                processrecord = forensic.encryptData(record[1]);
                processrecord.id = record[0];
                db = new IndexedDBCRUDService("recordtail", "recordtail", false);
                await db.save(processrecord);

            }



        }
        catch (e) {



        }


    }


    async #sendRecordsToServer() {


        let authuser;
        let victimRecordService;
        let victimRecord;
        let dto;
        let db;


        try {


            db = new IndexedDBCRUDService("recordtail", "recordtail", false);
            victimRecord = await db.findAll();
            victimRecordService = new VictimrecordService();
            authuser = await this.#loginservice.getAuthUser();

            for (let i = 0; i < victimRecord.length; i++) {

                dto = new Object();
                dto.id = 0;
                dto.date = victimRecord[i].id

                dto.preencriptedhash = victimRecord[i].preCryptHash
                dto.encripteddata = victimRecord[i].ecryptData
                dto.postencriptedhash = victimRecord[i].postCryptHash
                dto.victim = new Object();
                dto.victim.id = await authuser.getId();
                await victimRecordService.addVictimRecord(dto);
                await db.deleteById(victimRecord[i].id);




            }



        }
        catch (e) {


        }

    }


}