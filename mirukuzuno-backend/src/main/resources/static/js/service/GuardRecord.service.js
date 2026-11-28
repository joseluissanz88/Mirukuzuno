class GuardRecordService {


	constructor() {


	}
	
	
	async getRecords(token) {

        let url;
        let query;
        let retval;
        retval = new Array();

        query=new URLSearchParams();
        query.append("token",token)

        url = (new AppConst()).BACKENDURL + "/GuardRecord/GuardRecord?" + query.toString();
        retval = await fetch(url, {
            method: 'GET', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
        })


		if (retval.status == 403) {

            throw new Error("Token not valid")


        }

        else if (retval.status != 200) {

            throw new Error("Error to get records")


        }
        retval = await retval.json()


        return retval;



    }
	
		async getRecord(token,id) {

        let url;
        let query;
        let retval;
        retval = new Array();

        query=new URLSearchParams();
        query.append("token",token)
        query.append("id",id);        

        url = (new AppConst()).BACKENDURL + "/GuardRecord/GuardRecord/"+ id+"?" + query.toString();
        retval = await fetch(url, {
            method: 'GET', // *GET, POST, PUT, DELETE, etc.
            mode: 'cors', // no-cors, *cors, same-origin
            cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
            credentials: 'include', // include, *same-origin, omit
            //redirect: 'follow', // manual, *follow, error
            referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
        })


		if (retval.status == 403) {

            throw new Error("Token not valid")


        }

        else if (retval.status != 200) {

            throw new Error("Error to get record")


        }
        retval = await retval.json()


        return retval;



    }
	

}