class MainScreen extends HTMLElement {

  #cronservice

  constructor() {
    super();



    this.#cronservice = new CronService();

  }

  async connectedCallback() {

    const templateloader = new TemplateLoader();

 
    try {
      await this.#cronservice.registerLiveInfo();
    }
    catch(e) {


    }
    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/mainscreen/Mainscreen.template.html");

    }
    catch (e) {

      this.innerHTML = "<p>Conection error</p> <button id=\"btnreload\" type=\"button\">Retry</button>"


    }

    if (document.getElementById("btnreload") != null) {
      document.getElementById("btnreload").onclick = this.btnreloadClick;
    }

  }


  disconnectedCallback() {


    try {
      
      this.#cronservice.stopRegisterLiveInfo();


    }
    catch(e) {


    }

  }


  btnreloadClick() {

    location.reload();

  }




}

window.customElements.define("main-screen", MainScreen);