class LoginScreen extends HTMLElement {

  constructor() {
    super();
  }

  async connectedCallback() {

    const templateloader = new TemplateLoader();

    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/loginscreen/Loginscreen.template.html");

    }
    catch (e) {

      this.innerHTML = "<p>Conection error</p> <button id=\"btnreload\" type=\"button\">Retry</button>"


    }

    if (document.getElementById("btnreload") != null) {

      document.getElementById("btnreload").onclick = this.btnreloadClick;

    }
    else {
      document.getElementById("btnlogin").onclick = this.btnloginClick;
      document.getElementById("btnregister").onclick = this.btnregisterClick;
    }




  }


  btnreloadClick() {

    location.reload();

  }

  async btnloginClick() {


    let loginservice;
    let userservice;
    let mobileservice;
    let mobiles;
    let authuser;
    let dialogs;
    dialogs = new Dialogs("Mirukuzuno", "error");



    if (document.getElementById("txtemail").checkValidity() == false) {


      dialogs.alert("Email is not valid")


    }
    else if (document.getElementById("txtpassword").checkValidity() == false) {

      dialogs.alert("Password is not valid")



    }
    else {
      loginservice = new LoginService(document.getElementById("txtemail").value, document.getElementById("txtpassword").value);
      userservice = new UserService(loginservice);
      mobileservice = new MobileService(loginservice);
      try {
        await loginservice.getToken();
        localStorage.setItem("id", (await userservice.getCurrentUser()).id);
        mobiles=await mobileservice.getMobiles();
        
        try {
          localStorage.setItem("mobileid", mobiles[0].id);
        }
        catch (e2) {

          localStorage.setItem("mobileid", 0);
 

        }

    

        authuser = loginservice.getAuthUser()
        if (authuser != null && authuser.getRole().toUpperCase() != "ROLE_ADMIN") {

          if (document.getElementById("main") != null) {

            document.getElementById("main").innerHTML = "<main-screen></main-screen>"

          }


        }
        else {

          dialogs.alert("User role can not acceess here");


        }
      }
      catch (e) {

        dialogs.alert(e.toString());


      }
    }


  }

  btnregisterClick() {

    if (document.getElementById("main") != null) {

      document.getElementById("main").innerHTML = "<register-screen></register-screen>"

    }

  }


}

window.customElements.define("login-screen", LoginScreen);