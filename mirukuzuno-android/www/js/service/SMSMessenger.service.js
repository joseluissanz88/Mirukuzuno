class SMSMessenger extends MobileMessenger {

  #config;

  constructor(config = array()) {

    super();
    this.#config = config;



  }

  setConfig(config) {

    this.#config = config;

  }

  getConfig() {

    return this.#config;

  }



  //setSuccesscallback(successcallback) {

  //  this.successcallback=successcallback

  //}
  //getSuccesscallback() {

  //  return this.successcallback;

  //}
  //setErrorcallback(errorcallback) {

  //  this.errorcallback=errorcallback

  //}
  //getErrorcallback() {

  //  return this.errorcallback;

  //}
  async send(phone, message) {

    let config;
    let retval;


    retval = null;
    config = this.#config;

    retval = new Promise(function (resolv, reject) {



      sms.hasPermission(function (success) {

        if (success == true) {
          sms.send(phone, message, config, function (datas) {


            resolv();



          }, function (error) {

            reject("Error to send SMS");

          });

       
        }
        else {
          sms.requestPermission(function (success) {


            sms.send(phone, message, config, function (datas) {


              resolv();



            }, function (error) {

              reject("Error to send SMS");

            });


          }, function (error) {

            reject("Error to request permisions")


          })


        }

      }, function (error) {

        reject("Error to check SMS Permisions")

      })


    });



    return retval;
  }
}
