class MobileService {

    #loginservice


    constructor() {

        this.#loginservice = new LoginService();

    }





    async getMobiles() {

        let url;
        let headers;
        let token;
        let retval;

        retval = new Array();

        token = await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/Mobile/Mobile";
        headers = new Headers();
        headers.append("Authorization", "Bearer " + token);
        retval = await fetch(url, {
            method: 'GET', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
        })


        if (retval.status != 200) {

            throw new Error("Error to get mobile")


        }
        retval = await retval.json()


        return retval;



    }

    async getMobile(id_mobile) {

        let url;
        let headers;
        let token;
        let retval;

        retval = new Array();

        token = await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/Mobile/Mobile/" + id_mobile;
        headers = new Headers();
        headers.append("Authorization", "Bearer " + token);
        retval = await fetch(url, {
            method: 'GET', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
        })


        if (retval.status != 200) {

            throw new Error("Error to get mobile")


        }
        retval = await retval.json()


        return retval;


    }

    /*
        async hasgotMobile() {
    
            let mobiles;
            let retval;
    
            retval=false;
    
            mobiles=await this.getMobiles();
    
            retval=(mobiles.length>=1);
    
    
            return retval;
    
    
    
        }
    */


    hasgotMobile() {

        let retval; 

        retval = false;


        try {

            retval = parseInt(this.#loginservice.getAuthUser().getMobileid(), 10)>=1;
        }
        catch (e) {


        }

        return retval;



    }



    async insertMobile(dto) {

        let url;
        let headers;
        let token;
        let retval;

        retval = new Array();

        token = await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/Mobile/Mobile";
        headers = new Headers();
        headers.append("Content-Type", "application/json");
        headers.append("Authorization", "Bearer " + token);
        retval = await fetch(url, {
            method: 'POST', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
            body: JSON.stringify(dto)
        })


        if (retval.status != 201) {

            throw new Error("Error to insert mobile")


        }

        retval = await retval.json()
        return retval;
    }

    async updateMobile(id_mobile, dto) {

        let url;
        let headers;
        let token;
        let retval;

        retval = new Array();

        token = await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/Mobile/Mobile/" + id_mobile;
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
            body: JSON.stringify(dto)
        })


        if (retval.status != 201) {

            throw new Error("Error to update mobile")


        }

        retval = await retval.json()
        return retval;
    }


    async deleteMobile(id_mobile) {

        let url;
        let headers;
        let token;
        let retval;

        retval = new Array();

        token = await this.#loginservice.getToken();

        url = (new AppConst()).BACKENDURL + "/Mobile/Mobile/" + id_mobile;
        headers = new Headers();
        headers.append("Authorization", "Bearer " + token);
        retval = await fetch(url, {
            method: 'DELETE', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            headers: headers,
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
            body: JSON.stringify(dto)
        })


        if (retval.status != 204) {

            throw new Error("Error to delete mobile")


        }

    }



}