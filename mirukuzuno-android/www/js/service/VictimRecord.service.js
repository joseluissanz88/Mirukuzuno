class VictimrecordService {


    #loginservice

    constructor() {
        this.#loginservice=new LoginService();
    }


    async getVictimRecords() {

        let url;
        let headers;
        let token;
        let retval;


        token=await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/VictimRecord/VictimRecord";
        headers = new Headers();
        headers.append("Authorization", "Bearer " + token);
        headers.append("Content-Type", "application/json");
        retval = await fetch(url, {
            method: 'GET', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
        })
       

        if (retval.status!=200) {


       
            throw new Error("Error to get victim  record");
            

        }
        
        retval=await retval.json();
        return retval;

    }


    async getVictimRecord(id_victimrecord) {

        let url;
        let headers;
        let token;
        let retval;


        token=await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/VictimRecord/VictimRecord/" + id_victimrecord;
        headers = new Headers();
        headers.append("Authorization", "Bearer " + token);
        headers.append("Content-Type", "application/json")
        retval = await fetch(url, {
            method: 'GET', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
        })
       

        if (retval.status!=200) {


       
            throw new Error("Error to get victim record");
            

        }
        
        retval=await retval.json();
        return retval;

    }

    async addVictimRecord(dto) {

        let url;
        let headers;
        let token;
        let retval;
        
        token=await this.#loginservice.getToken();
        url = (new AppConst()).BACKENDURL + "/VictimRecord/VictimRecord";
        headers = new Headers();
        headers.append("Authorization", "Bearer " + token);
        headers.append("Content-Type", "application/json")
        retval = await fetch(url, {
            method: 'POST', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
            body: JSON.stringify(dto)// body data type must match "Content-Type" header
        })
       

        if (retval.status!=201) {


       
            throw new Error("Error to create victim record");
            

        }

        retval=await retval.json();
        return retval;

    }


    async updateVictimRecord(id_victimrecord,dto) {

        let url;
        let headers;
        let token;
        let retval;

        token=await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/VictimRecord/VictimReCord/" + id_victimrecord;
        headers = new Headers();
        headers.append("Authorization", "Bearer " + token);
        headers.append("Content-Type", "application/json")
        retval = await fetch(url, {
            method: 'PUT', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
            body: JSON.stringify(dto)// body data type must match "Content-Type" header
        })
       

        if (retval.status!=201) {


       
            throw new Error("Error to update victim record");
            

        }

        retval=await retval.json;
        return retval;

    }


    async deleteUser(id_victimrecord) {

        let url;
        let headers;
        let token;

        token=await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/VictimRecord/VictimRecord/" + id_victimrecord;
        headers = new Headers();
        headers.append("Authorization", "Bearer " + token);
        headers.append("Content-Type", "application/json")
        retval = await fetch(url, {
            method: 'GET', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
        })
       

        if (retval.status!=204) {


       
            throw new Error("Error to delete victim record");
            

        }
        
  

    }




}