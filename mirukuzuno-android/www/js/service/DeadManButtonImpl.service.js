"use strict";
class DeadManButtonImpl extends DeadManButton {



  constructor() {
    super();
    this._successcallback=null;
    this._errorcallback=null;
    this._connect=false;
  }


  getAvalaibleNetworks() {
    let successevt;
    let errorevt;

    successevt=this._successcallback;
    errorevt=this._errorcallback;

    bluetoothSerial.discoverUnpaired(function(success) {


      let retval;


      retval=new Array();
      for (var i=0;i<success.length;i++) {


            retval[i]=new AvalaibleNetworksDTO(success[i].name,success[i].address,AvalaibleNetworksDTO.BLUETOOTH);
      }

      if (typeof(successevt)=="function") {

        successevt(retval,"SCAN");

      }




    }, function(error) {

      if (typeof(errorevt)=="function") {

        errorevt(error,"SCAN");

      }


    });

  }
  setSuccessCallback(successcallback) {

    this._successcallback=successcallback;

  }
  getSuccessCallback() {

    return this._successcallback;

  }
  setErrorCallback(errorcallback) {

    this._errorcallback=errorcallback;

  }
  getErrorCallback() {

    return this._errorcallback;

  }

  connect(networkname) {


        let currentobj;
        let successevt;
        let errorevt;

        currentobj=this;
        successevt=this._successcallback;
        errorevt=this._errorcallback;
        this.disconnect();
        bluetoothSerial.discoverUnpaired(function(success) {


          let mac;
          let i;

          mac="";
          i=0;
          while (i<success.length && mac.trim()=="") {


              if (success[i].name==networkname.trim()) {

                mac=success[i].address.trim();
              }
              i++;


          }

          if (mac!="") {

            currentobj.connectByMac(mac);


          }
          else{

            if (typeof(errorevt)=="function") {

              errorevt("Network name  not found","CONNECT");

            }


          }



        }, function(error) {

          if (typeof(errorevt)=="function") {

            errorevt(error,"SCAN");

          }


        });



  }
  connectByMac(networkmac) {

    let currentobj;
    let successevt;
    let errorevt;

    currentobj=this;
    successevt=this._successcallback;
    errorevt=this._errorcallback;

    this.disconnect();
    bluetoothSerial.connect(networkmac, function(success) {

        if (typeof(successevt)=="function") {

          currentobj._connect=true;
          successevt("OK","CONNECT");

        }


        }, function(error) {

            if (typeof(errorevt)=="function") {

              errorevt(error,"CONNECT");

            }
        });


  }

  listenAlert() {

    let successevt;
    let errorevt;


    successevt=this._successcallback;
    errorevt=this._errorcallback;

    if (this._connect==true) {


      bluetoothSerial.subscribe("\n",function(success) {

        if (success.trim().toUpperCase()=="ALERT") {

              bluetoothSerial.write("OK\n");

              if (typeof(successevt)=="function") {

                successevt("OK","LISTENALERT");

              }



        }

  }, function(error) {

        if (typeof(errorevt)=="function") {

          errorevt(error,"LISTENALERT");

        }

      });


    }
    else {

      if (typeof(errorevt)=="function") {

        errorevt("It is not connect to network","CONNECT");

      }

    }

  }
  disconnect() {
    if (this._connect==true) {

      bluetoothSerial.disconnect();
      this._connect=false;

    }



  }



}
