class GuardCoordinateService {


	constructor() {


	}
	
	
	async getCoordinateDay(token,day) {

        let url;
        let query;
        let retval;
        retval = new Array();

        query=new URLSearchParams();
        query.append("token",token)
        query.append("day",day);        

        url = (new AppConst()).BACKENDURL + "/GuardCoordinate/GuardCoordinateDay?" + query.toString();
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

            throw new Error("Error to get coordinates")


        }
        retval = await retval.json()


        return retval;



    }
	
	

}