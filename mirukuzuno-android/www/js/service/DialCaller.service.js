class DialCallerService {

  #phonecall

  constructor(phonecall = "") {

    this.#phonecall = phonecall;
  }

  setPhonecall(phonecall) {

    this.#phonecall = phonecall;

  }


  getPhonecall() {

    return this.#phonecall;

  }




  async callPhone() {

    let phonecall;
    let retval;

    retval=null;
    phonecall=this.#phonecall

    retval = new Promise(function (resolv, reject) {



      let phone;
      phone = window.plugins.CallNumber;



      phone.callNumber(function (succes) {

        CallTrap.onCall(function (success) {



         if (success.state == CallTrap.STATE.OFFHOOK) {


            resolv("OK");
        }


        },
          function (err) {

            reject(err)
          });

      }, function (err) {

         reject(err)


      }, phonecall, true);


    });

    return retval;


  }
}
