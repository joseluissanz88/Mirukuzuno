class LocationService {



    constructor() {


    }

    async getCurrentLocation() {

        let retval;
        retval=null;

        retval=new Promise(function(resolv,reject) {

            navigator.geolocation.getCurrentPosition(function(position) {

                let retval;
                retval=new Object()
          
                retval.latitude=position.coords.latitude;
                retval.longitude=position.coords.longitude;
                resolv(retval);
          
          
              },
              function (err) {
          
                  reject(err);
          
          
              }
              ,{enableHighAccuracy: true});
          
    

        });


        return retval;


    }

    


}