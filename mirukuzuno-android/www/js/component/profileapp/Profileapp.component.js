class ProfileApp extends HTMLElement {




  constructor() {
    super();

  }

  async connectedCallback() {



    const templateloader = new TemplateLoader();


    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/profileapp/Profileapp.template.html");

    }
    catch (e) {

      this.innerHTML = "<p>Conection error</p> <button id=\"btnreloadappprofile\" type=\"button\">Retry</button>"


    }

    if (document.getElementById("btnreloadappprofile") != null) {
      document.getElementById("btnreloadappprofile").onclick = this.btnreloadClick;
    }
    else {
      document.getElementById("btnprofile").onclick = this.btnprofileClick
      document.getElementById("btnprofileclose").onclick = this.btnprofilecloseClick
      document.getElementById("btnprofileclose2").onclick = this.btnprofilecloseClick
      document.getElementById("btnprofilesave").onclick = this.btnprofilesaveClick;
    }


  }


  btnreloadClick() {

    location.reload();

  }

  async btnprofileClick() {

    let loginservice;
    let userservice;
    let mobileservice;
    let authuser;
    let user;
    let mobile;
    let dialogs;


    dialogs = new Dialogs("Mirukuzuno", "error")
    loginservice = new LoginService();
    userservice = new UserService(loginservice);
    mobileservice = new MobileService(loginservice);

    try {

      authuser = await loginservice.getAuthUser();
      user = await userservice.getCurrentUser();

      try {
        mobile = await mobileservice.getMobile(authuser.getMobileid())
      }
      catch (e2) {

        mobile = null;
      }
    
      document.getElementById("txtprofileemail").value = user.email;
      document.getElementById("txtprofilepassword").value = user.password;
      document.getElementById("txtprofilerepassword").value = user.password;
      document.getElementById("txtprofilename").value = user.name;
      document.getElementById("txtprofilelastname").value = user.lastname;

      if (mobile != null) {

        document.getElementById("txtprofilephonenumber").value = mobile.phonenumber;
        document.getElementById("txtprofilepinok").value = mobile.pinok;
        document.getElementById("txtprofilepinfail").value = mobile.pinfail;



      }

      document.getElementById("layerprofile").className = "d-block modal";


    }
    catch (e) {

      dialogs.alert(e.toString());


    }

  }


  btnprofilecloseClick() {

    document.getElementById("layerprofile").className = "d-none modal";


  }

  async btnprofilesaveClick() {

    let loginservice;
    let userservice;
    let mobileservice;
    let authuser;
    let user;
    let mobile;
    let dialogs;


    dialogs = new Dialogs("Mirukuzuno", "error")


    if (document.getElementById("txtprofileemail").checkValidity() == false) {


      dialogs.alert("Email is not valid")


    }
    else if (document.getElementById("txtprofilepassword").checkValidity() == false) {

      dialogs.alert("Password is not valid")



    }


    else if (document.getElementById("txtprofilepassword").value != document.getElementById("txtprofilerepassword").value) {

      dialogs.alert("Password does not match")



    }

    else if (document.getElementById("txtprofilename").checkValidity() == false) {

      dialogs.alert("Name is not valid")



    }

    else if (document.getElementById("txtprofilelastname").checkValidity() == false) {

      dialogs.alert("Last name is not valid")



    }

    else if (document.getElementById("txtprofilephonenumber").checkValidity() == false) {

      dialogs.alert("Phome number is not valid")



    }
    else if (document.getElementById("txtprofilepinok").checkValidity() == false) {

      dialogs.alert("Pin OK is not valid")



    }
    else if (document.getElementById("txtprofilepinfail").checkValidity() == false) {

      dialogs.alert("Pin Fail is not valid")



    }

    else if (document.getElementById("txtprofilepinok").value == document.getElementById("txtprofilepinfail").value) {

      dialogs.alert("Pin OK can not be same than pin fail")



    }


    else {

      loginservice = new LoginService();
      userservice = new UserService();
      mobileservice = new MobileService();

      try {

        authuser = await loginservice.getAuthUser();
        user = await userservice.getCurrentUser();

        try {
          mobile = await mobileservice.getMobile(authuser.getMobileid())
        }
        catch (e2) {

          mobile = null;
        }

        user.password = document.getElementById("txtprofilepassword").value;
        user.name = document.getElementById("txtprofilename").value;
        user.lastname = document.getElementById("txtprofilelastname").value;

        await userservice.updateUser(user.id, user);

        if (mobile == null) {

          mobile = new Object();
          mobile.id = 0;
          mobile.batery = 100;
          mobile.status = "LOGON"
          mobile.update = "1970-01-01T00:00:00"
          mobile.victim = new Object();
          mobile.victim.id = user.id;
          mobile.phonenumber = document.getElementById("txtprofilephonenumber").value;
          mobile.pinok = document.getElementById("txtprofilepinok").value;
          mobile.pinfail = document.getElementById("txtprofilepinfail").value;
          mobile = await mobileservice.insertMobile(mobile);
          localStorage.setItem("mobileid", mobile.id)

        }
        else {

          mobile.phonenumber = document.getElementById("txtprofilephonenumber").value;
          mobile.pinok = document.getElementById("txtprofilepinok").value;
          mobile.pinfail = document.getElementById("txtprofilepinfail").value;
          await mobileservice.updateMobile(mobile.id, mobile);



        }


        localStorage.setItem("password", document.getElementById("txtprofilepassword").value)
        dialogs.setIcon("success")
        dialogs.alert("Profile saved", function () {
        document.getElementById("layerprofile").className = "d-none modal";
        });




      }
      catch (e) {

        dialogs.alert(e.toString());

      }

    }



  }


}

window.customElements.define("profile-app", ProfileApp);