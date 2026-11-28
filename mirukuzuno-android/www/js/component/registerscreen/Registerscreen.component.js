class RegisterScreen extends HTMLElement {

  constructor() {
    super();
  }

  async connectedCallback() {

    const templateloader = new TemplateLoader();

    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/registerscreen/Registerscreen.template.html");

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


  btnloginClick() {

    if (document.getElementById("main") != null) {

      document.getElementById("main").innerHTML = "<login-screen></login-screen>"

    }



  }

  async btnregisterClick() {

    let userservice;
    let dto
    let dialogs;
    dialogs = new Dialogs("Mirukuzuno", "error");



    if (document.getElementById("txtemail").checkValidity() == false) {


      dialogs.alert("Email is not valid")


    }
    else if (document.getElementById("txtpassword").checkValidity() == false) {

      dialogs.alert("Password is not valid")



    }


    else if (document.getElementById("txtpassword").value != document.getElementById("txtrepassword").value) {

      dialogs.alert("Password does not match")



    }

    else if (document.getElementById("txtname").checkValidity() == false) {

      dialogs.alert("Name is not valid")



    }

    else if (document.getElementById("txtlastname").checkValidity() == false) {

      dialogs.alert("Last name is not valid")



    }


    else {


      dto = new userDTO();
      dto.setEmail(document.getElementById("txtemail").value);
      dto.setPassword(document.getElementById("txtpassword").value);
      dto.setRole(new RoleDTO(2, "ROLE_VICTIM"));
      dto.setName(document.getElementById("txtname").value);
      dto.setLastname(document.getElementById("txtlastname").value);

      userservice = new UserService()

      try {
        await userservice.addUser(dto);
        dialogs.setIcon("success");
        dialogs.alert("User created", function () {

          if (document.getElementById("main") != null) {

            document.getElementById("main").innerHTML = "<login-screen></login-screen>"

          }
        });
      }
      catch (e) {


        dialogs.alert(e.toString());



      }
    }


  }


}

window.customElements.define("register-screen", RegisterScreen);