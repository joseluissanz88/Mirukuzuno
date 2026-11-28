class LoginService {

    constructor(email = "", password = "") {

        if (typeof (email) == "string" && typeof (password) == "string" && email.trim() != "" & password.trim() != "") {
            localStorage.setItem("email", email);
            localStorage.setItem("password", password);
            localStorage.setItem("token", "");

        }
    }


    setEmail(email) {

        localStorage.setItem("email", email);
        localStorage.setItem("token", "");


    }


    getEmail() {

        return localStorage.getItem("email");
    }

    setPassword(password) {

        localStorage.setItem("password", password);
        localStorage.setItem("token", "");


    }


    getEmail() {

        return localStorage.getItem("password");
    }




    async getToken() {

        let url;
        let headers;
        let data;
        let retval;




        if (localStorage.getItem("token") != null && localStorage.getItem("token").trim() != "" && this.#isExpiredToken() == false) {


            retval = localStorage.getItem("token");


        }
        else {



            url = (new AppConst()).BACKENDURL + "/oauth/token";
            headers = new Headers();
            headers.append("Authorization", "Basic " + btoa("hello:hello"));
            headers.append("Content-Type", "application/x-www-form-urlencoded")
            data = new URLSearchParams();
            data.append("username", localStorage.getItem("email"));
            data.append("password", localStorage.getItem("password"));
            data.append("grant_type", "password")
            retval = await fetch(url, {
                method: 'POST', // *GET, POST, PUT, DELETE, etc.
                mode: 'cors', // no-cors, *cors, same-origin
                cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
                credentials: 'include', // include, *same-origin, omit
                headers: headers,
                //redirect: 'follow', // manual, *follow, error
                referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
                body: data.toString() // body data type must match "Content-Type" header
            })


            if (retval.status != 200) {

                throw new Error("Authentication exception")


            }

            retval = await retval.json()
            retval = retval.access_token;
            localStorage.setItem("token", retval);
            


        }

        await this.#logon(retval);
        return retval;



    }

    getAuthUser() {

        let token;
        let claimtoken;
        let retval;

        retval = null;

        if (localStorage.getItem("id") != null && localStorage.getItem("id").trim() != "" && localStorage.getItem("token") != null && localStorage.getItem("token").trim() != "" && this.#isExpiredToken() == false && localStorage.getItem("mobileid") != null && localStorage.getItem("mobileid").trim() != "") {



            token = localStorage.getItem("token");


            try {
                claimtoken = JSON.parse(atob(token.split(".")[1]));
                retval = new AuthUserDTO(localStorage.getItem("id"), claimtoken.user_name, claimtoken.authorities[0], localStorage.getItem("mobileid"));

            }
            catch (e) {

                retval = null;

            }



        }

        return retval;


    }

    logout() {

        localStorage.removeItem("email");
        localStorage.removeItem("password");
        localStorage.removeItem("token");
    }

    async logoutWithPin(id_mobile, pin) {


        let json;
        let url;
        let headers;
        let token;
        let retval;

        retval = null;
        json = new Object();
        json.pin = pin;
        json = JSON.stringify(json)


        token = await this.getToken();

        url = (new AppConst()).BACKENDURL + "/Mobile/Logout/" + id_mobile;
        headers = new Headers();
        headers.append("Content-Type", "application/json")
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


        if (retval.status == 201) {

            retval = await retval.json();
            if (retval == true) {


                this.logout();


            }
            else {
                throw new Error("Pin code is not valid");


            }
        }
        else {
            throw new Error("Error to logout");
        }








    }


    #isExpiredToken() {


        let token;
        let claimtoken;
        let expseconds;
        let nowseconds;
        let retval

        retval = false;
        token = localStorage.getItem("token");


        try {
            claimtoken = JSON.parse(atob(token.split(".")[1]));
            if (claimtoken.exp != undefined) {

                expseconds = parseInt(claimtoken.exp);
                nowseconds = parseInt((new Date()).getTime() / 1000);
                retval = (nowseconds >= expseconds);



            }
        }
        catch (e) {

            retval = true;

        }



        return retval;

    }


    async #logon(token) {

        let url;
        let headers;
        let mobileid;
        let retval;


        if (this.getAuthUser() != null) {


            mobileid = this.getAuthUser().getMobileid()
            if (mobileid >= 1) {


                url = (new AppConst()).BACKENDURL + "/Mobile/Logon/" + mobileid;
                headers = new Headers();
                headers.append("Content-Type", "application/json")
                headers.append("Authorization", "Bearer " + token);
                retval = await fetch(url, {
                    method: 'PUT', // *GET, POST, PUT, DELETE, etc.
                    mode: 'cors', // no-cors, *cors, same-origin
                    cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
                    credentials: 'include', // include, *same-origin, omit
                    headers: headers,
                    //redirect: 'follow', // manual, *follow, error
                    referrerPolicy: 'origin-when-cross-origin' // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
                })


                if (retval.status != 201) {
                    throw new Error("Error to logon");
                }

            }
        }

    }

}