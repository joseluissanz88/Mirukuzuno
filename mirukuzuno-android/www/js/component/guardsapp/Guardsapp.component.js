class GuardsApp extends HTMLElement {


  constructor() {
    super();
    GuardsApp.prototype.obj = this;

  }

  async connectedCallback() {



    const templateloader = new TemplateLoader();
    let dialogs;


    dialogs = new Dialogs("Mirukuzuno", "error");


    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/guardsapp/Guardsapp.template.html");

    }
    catch (e) {

      this.innerHTML = "<p>Conection error</p> <button id=\"btnreloadappguards\" type=\"button\">Retry</button>"


    }


    this.downloadsGuards()


    if (document.getElementById("btnreloadappguards") != null) {
      document.getElementById("btnreloadappguards").onclick = this.btnreloadClick;
    }
    else {

      document.getElementById("btnguards").onclick = this.btnguardsClick;
      document.getElementById("btnguardsclose").onclick = this.btnguardscloseClick
      document.getElementById("btnguardsclose2").onclick = this.btnguardsclose2Click
      document.getElementById("btnguardssave").onclick = this.btnguardssaveClick;
      document.getElementById("btnguardsadd").onclick = this.btnguardsaddeditClick;
      document.getElementById("btnguardsedit").onclick = this.btnguardsaddeditClick;
      document.getElementById("btnguardsremove").onclick = this.btnguardsremoveClick;


    }

  }


  async downloadsGuards() {

    let guardsservice;
    let repeat;
    let haserror;

    repeat = true;
    haserror = false;

    while (repeat == true) {

      repeat = false;
      haserror = false;

      try {


      
        guardsservice = new GuardsService()

        await guardsservice.downloadsGuards();

      }
      catch (e) {

        haserror = true;
        repeat = confirm("Error to download your guards info.  Do it try again?");


      }


    }
    if (haserror == true) {
      this.btnreloadClick();
    }
  }

  async btnguardsClick() {

    let loginservice;
    let guardsservice;
    let guard;
    let node;
    let text;
    let dialogs;


    dialogs = new Dialogs("Mirukuzuno", "error")
    loginservice = new LoginService()
    guardsservice = new GuardsService(loginservice)


    try {
      
      guard = await guardsservice.getGuardsFromServer();
      document.getElementById("slcguards").innerHTML = "";
      for (let i = 0; i < guard.length; i++) {


        node = document.createElement("option");
        node.setAttribute("value", guard[i].name);
        node.datainfo = guard[i];
        text = document.createTextNode(guard[i].name);
        node.appendChild(text);
        document.getElementById("slcguards").appendChild(node);



      }




      document.getElementById("layerguardsselection").className = "";
      document.getElementById("layerguardsdata").className = "d-none";
      document.getElementById("layerguards").className = "d-block modal";

      document.getElementById("btnguardsedit").disabled = (document.getElementById("slcguards").value == "")
      document.getElementById("btnguardsremove").disabled = (document.getElementById("slcguards").value == "")



    }
    catch (e) {

      dialogs.alert(e.toString());


    }
  }

  btnreloadClick() {

    location.reload();

  }

  btnguardscloseClick() {

    document.getElementById("layerguards").className = "d-none modal";


  }

  btnguardsclose2Click() {

    document.getElementById("layerguardsselection").className = "";
    document.getElementById("layerguardsdata").className = "d-none";

  }




  async btnguardssaveClick() {

    let loginservice;
    let dto;
    let guardsservice;
    let dialogs;


    loginservice=new LoginService();
    guardsservice = new GuardsService()
    dialogs = new Dialogs("Mirukuzuno", "error");

    if (document.getElementById("txtguardsname").checkValidity() == false) {

      dialogs.alert("Name is not valid")

    }

    else if (document.getElementById("txtguardsemail").checkValidity() == false) {

      dialogs.alert("Email is not valid")

    }
    else if (document.getElementById("txtguardsphonenumber").checkValidity() == false) {

      dialogs.alert("Phone number is not valid")

    }


    else if (GuardsApp._getInstance()._existsname(document.getElementById("txtguardsname").value, document.getElementById("btnguardssave").getAttribute("datarrecord"))) {

      dialogs.alert("A guards has got same  name")

    }


    else if (GuardsApp._getInstance()._existsemail(document.getElementById("txtguardsemail").value, document.getElementById("btnguardssave").getAttribute("datarrecord"))) {

      dialogs.alert("A guards has got same email")

    }

    else if (GuardsApp._getInstance()._existsphone(document.getElementById("txtguardsphonenumber").value, document.getElementById("btnguardssave").getAttribute("datarrecord"))) {

      dialogs.alert("A guards has got same phone number")

    }

    else {


      dto = new Object;
      dto.id = parseInt(document.getElementById("btnguardssave").getAttribute("datarrecord"), 10);
      dto.name = document.getElementById("txtguardsname").value;
      dto.email = document.getElementById("txtguardsemail").value;
      dto.phone = document.getElementById("txtguardsphonenumber").value;
      dto.victim = new Object();
      dto.victim.id = loginservice.getAuthUser().getId();

      try {
        if (parseInt(document.getElementById("btnguardssave").getAttribute("datarrecord"), 10) <= 0) {


          await guardsservice.addGuard(dto);
          GuardsApp._getInstance().downloadsGuards();
          dialogs.setIcon("success");
          dialogs.alert("Guard added");


      }
        else {

          await guardsservice.updateGuard(dto.id,dto);
          GuardsApp._getInstance().downloadsGuards();
          dialogs.setIcon("success");
          dialogs.alert("Guard updated");


        }

        GuardsApp._getInstance().btnguardsClick();

      }
      catch (e) {

        dialogs.alert(e.toString())

      }
    }
  }

  async btnguardsaddeditClick() {



    if (this.id == "btnguardsadd") {
      document.getElementById("txtguardsname").value = "";
      document.getElementById("txtguardsemail").value = "";
      document.getElementById("txtguardsphonenumber").value = "";
      document.getElementById("btnguardssave").setAttribute("datarrecord", "0");
    }
    else {

      document.getElementById("txtguardsname").value = document.getElementById("slcguards").options[document.getElementById("slcguards").selectedIndex].datainfo.name;
      document.getElementById("txtguardsemail").value = document.getElementById("slcguards").options[document.getElementById("slcguards").selectedIndex].datainfo.email;
      document.getElementById("txtguardsphonenumber").value = document.getElementById("slcguards").options[document.getElementById("slcguards").selectedIndex].datainfo.phone;
      document.getElementById("btnguardssave").setAttribute("datarrecord", document.getElementById("slcguards").options[document.getElementById("slcguards").selectedIndex].datainfo.id);



    }


    document.getElementById("layerguardsselection").className = "d-none";
    document.getElementById("layerguardsdata").className = "";


  }
  async btnguardsremoveClick() {

    let loginservice;
    let guardsservice;
    let dialogs;


    loginservice = new LoginService();
    guardsservice = new GuardsService(loginservice)
    dialogs = new Dialogs("Mirukuzuno", "error");

  

      try {
      
          await guardsservice.deleteGuard(document.getElementById("slcguards").options[document.getElementById("slcguards").selectedIndex].datainfo.id);
          GuardsApp._getInstance().downloadsGuards();
          dialogs.setIcon("success");
          dialogs.alert("Guard removed");  

        GuardsApp._getInstance().btnguardsClick();

      }
      catch (e) {

        dialogs.alert(e.toString())

      }   

  }


  _existsname(name, id) {

    let retval
    let i;

    retval = false;
    i = 0;

    while (i < document.getElementById("slcguards").options.length && retval == false) {


      retval = (document.getElementById("slcguards").options[i].datainfo.name.toUpperCase().trim() == name.toUpperCase().trim() && document.getElementById("slcguards").options[i].datainfo.id != id);
      i++;


    }

    return retval;

  }


  _existsemail(email, id) {

    let retval
    let i;

    retval = false;
    i = 0;

    while (i < document.getElementById("slcguards").options.length && retval == false) {


      retval = (document.getElementById("slcguards").options[i].datainfo.email.toUpperCase().trim() == email.toUpperCase().trim() && document.getElementById("slcguards").options[i].datainfo.id != id);
      i++;


    }

    return retval;

  }


  _existsphone(phone, id) {

    let retval
    let i;

    retval = false;
    i = 0;

    while (i < document.getElementById("slcguards").options.length && retval == false) {


      retval = (document.getElementById("slcguards").options[i].datainfo.phone.trim() == phone.trim() && document.getElementById("slcguards").options[i].datainfo.id != id);
      i++;


    }

    return retval;

  }


  static _getInstance() {



    return GuardsApp.prototype.obj;

  }

  /*
    async #downloadsguards() {
  
      let loginservice;
      let guardsservice;
      let repeat;
      let haserror;
  
  
      try {
  
  
        loginservice = new LoginService()
        guardsservice = new GuardsService(loginservice)
  
  
        await guardsservice.downloadsGuards();
  
      }
      catch (e) {
  
  
        repeat = true;
        haserror = false;
  
        while (repeat == true) {
  
          repeat = false;
          haserror = false;
          try {
            await this.#downloadsguards()
          }
          catch (e) {
            haserror = true;
            repeat = confirm("Error to download your guards info.  Do it try again?");
  
          }
  
        }
  
        if (haserror == true) {
          this.btnreloadClick();
        }
      }
    }
  */








}

window.customElements.define("guards-app", GuardsApp);