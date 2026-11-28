class ManualAlertApp extends HTMLElement {


  #alertservice;
  #imagestart
  #imagestop
  #iconchange




  constructor() {
    super();
    this.#alertservice = new AlertService();
    this.#imagestart = new Image();
    this.#imagestart.src = "/js/component/manualalertapp/Manualalertapp.png";
    this.#imagestop = new Image("/js/component/manualalertapp/Manualalertapp2.png");
    this.#imagestop.src = "/js/component/manualalertapp/Manualalertapp2.png";
    this.#iconchange = new ManualAppIconChange(this);
    this.#iconchange.start();
    this._deadmanbutton = DeadManButtonFactory.getInstance("BLUETOOTH");
    this._deadmanbutton.setSuccessCallback(this._deadmanbuttonsuccesevent);
    this._deadmanbutton.setErrorCallback(this._deadmanbuttonerrorevent);
    this._spechservice = new SpechToTextService("es-ES");
    ManualAlertApp.prototype.obj = this;

  }

  async connectedCallback() {



    const templateloader = new TemplateLoader();



    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/manualalertapp/Manualalertapp.template.html");

    }
    catch (e) {

      this.innerHTML = "<p>Conection error</p> <button id=\"btnreloadmanuaalertapp\" type=\"button\">Retry</button>"


    }




    document.getElementById("btnmanualalert").onclick = this.btnmanualalertClick;

    //this._spechalert();


    if (document.getElementById("btnreloadmanuaalertapp") != null) {
      document.getElementById("btnreloadmanuaalertapp").onclick = this.btnreloadClick;
    }

  }

  btnreloadClick() {

    location.reload();

  }

  disconnectedCallback() {


    try {

      this.#iconchange.destroy();


    }
    catch (e) {


    }

  }


  btnmanualalertClick() {

    let dialogs;


    dialogs = new Dialogs("Mirukuzuno", "error")


    try {
      if (ManualAlertApp._getInstance().isActive() == true) {

        ManualAlertApp._getInstance()._stopAlert();



      }
      else {

        ManualAlertApp._getInstance()._startAlert();



      }

    }
    catch (e) {

      dialogs.alert(e.message)

    }


  }

  btnreloadClick() {

    location.reload();

  }


  isActive() {

    return this.#alertservice.isActive();


  }


  _getImageStart() {

    return this.#imagestart

  }

  _getImageStop() {

    return this.#imagestop

  }

  async _startAlert() {

    let dialogs;
    dialogs = new Dialogs("Mirukuzuno", "error");

    try {
      await this.#alertservice.startAlert();
    }
    catch (e) {

      dialogs.alert(e.toString());
    }
  }

  async _stopAlert() {

    let dialogs;
    dialogs = new Dialogs("Mirukuzuno", "error");

    try {
      await this.#alertservice.stopAlert();
    }
    catch (e) {

      dialogs.alert(e.toString());
    }

  }

  _deadmanbuttonsuccesevent(result, step) {

    let dialog;
    dialog = new Dialogs("Mirukuzuno", "success");

    if (step == "CONNECT") {

      ManualAlertApp._getInstance()._deadmanbutton.listenAlert();
      dialog.alert("It is connect to bluetooth device");
    }
    else if (step == "LISTENALERT") {

      ManualAlertApp._getInstance().btnmanualalertClick();



    }



  }


  _deadmanbuttonerrorevent(error, step) {

    let dialog;
    dialog = new Dialogs("Mirukuzuno", "error");




    dialog.confirm("It can not connect to bluetooth device. Do you try again?", function (result) {


      if (result == true) {
        ManualAlertApp._getInstance()._deadmanbutton.connect("steagall");
      }

    });


  }

  //async _spechalert() {

  //  let phrase;


  //  while (true) {

 //     try {
 //       phrase = await ManualAlertApp._getInstance()._spechservice.start()
 //       phrase=phrase.join(" ");

 //       if (localStorage.getItem("activespechalert") == "1") {

 //         if (phrase.trim().toUpperCase().indexOf(localStorage.getItem("activephrase").trim().toUpperCase()) != -1) {

 //           ManualAlertApp._getInstance()._startAlert();

 //         }
 //         else if (phrase.trim().toUpperCase().indexOf(localStorage.getItem("deactivephrase").trim().toUpperCase()) != -1) {

//          ManualAlertApp._getInstance()._stopAlert();


//          }

//        }

//      }
//      catch (e) {

//      }
//    }

//  }



  static _getInstance() {



    return ManualAlertApp.prototype.obj;

  }

}

class ManualAppIconChange extends TimerInterface {

  #app
  #timer
  #active

  constructor(app) {

    super();
    this.#app = app;
    this.#timer = new TimerService(this);
    this.#timer.setInterval(100);
    this.#active = false;


  }


  start() {

    this.#active = true;
    this.#timer.start();


  }



  destroy() {

    this.#active = false;
    this.#timer.stop();


  }



  async timer() {

    this.#timer.stop();



    if (this.#app.isActive() == true) {


      document.getElementById("imgmanualalert").src = this.#app._getImageStop().src;

    }
    else {

      document.getElementById("imgmanualalert").src = this.#app._getImageStart().src;


    }


    if (this.#active == true) {

      this.#timer.start();

    }


  }


}



window.customElements.define("manualalert-app", ManualAlertApp);