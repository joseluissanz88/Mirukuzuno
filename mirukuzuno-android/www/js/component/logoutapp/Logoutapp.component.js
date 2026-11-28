class LogoutApp extends HTMLElement {

  constructor() {
    super();
  }

  async connectedCallback() {



    const templateloader = new TemplateLoader();

    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/logoutapp/Logoutapp.template.html");

    }
    catch (e) {

      this.innerHTML = "<p>Conection error</p> <button id=\"btnreloadapplogout\" type=\"button\">Retry</button>"


    }

    if (document.getElementById("btnreloadapplogout") != null) {
      document.getElementById("btnreloadapplogout").onclick = this.btnreloadClick;
    }
    else {
      document.getElementById("btnlogout").onclick = this.btnlogoutClick
    }

  }


  btnreloadClick() {

    location.reload();

  }

  btnlogoutClick() {


    let mobileid;
    let dialog;
    let login;

    login = new LoginService();
    dialog = new Dialogs("Mirukuzuno", "success")

    mobileid = login.getAuthUser().getMobileid()



    if (mobileid < 1) {
      login.logout();

      //if (document.getElementById("main") != null) {

      //  document.getElementById("main").innerHTML = "<login-screen></login-screen>"

      //}


      location.reload();

    }
    else {

      dialog.setTitle("Enter logout pin code")
      dialog.phoneInput("Enter logout pin code", async function (pin) {

        dialog.setTitle("Mirukuzuno")
        dialog.setIcon("error")

        if (pin != null && pin.trim() != "") {


          try {

            login = await login.logoutWithPin(mobileid, pin);

            //if (document.getElementById("main") != null) {

            //  document.getElementById("main").innerHTML = "<login-screen></login-screen>"

            //}

            location.reload();


          }
          catch (e) {

            dialog.alert(e.toString());

          }

        }
        else {

          dialog.alert("Pin code is not valid");


        }

      })
    }

  }


}



window.customElements.define("logout-app", LogoutApp);