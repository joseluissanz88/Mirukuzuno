class RecordApp extends HTMLElement {




  constructor() {
    super();
    RecordApp.prototype.obj = this;

  }

  async connectedCallback() {



    const templateloader = new TemplateLoader();


    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/recordapp/Recordapp.template.html");

    }
    catch (e) {

      this.innerHTML = "<p>Conection error</p> <button id=\"btnreloadappprofile\" type=\"button\">Retry</button>"


    }

    if (document.getElementById("btnreloadapprecord") != null) {
      document.getElementById("btnreloadapprecord").onclick = this.btnreloadClick;
    }
    else {

      document.getElementById("btnrecord").onclick = this.btnrecordClick;
      document.getElementById("btnrecordclose").onclick = this.btnrecordcloseClick
      document.getElementById("btnrecordreload").onclick = this.btnrecordreloadClick
      document.getElementById("btnrecordplay").onclick = this.btnrecordplayClick
     
     
    }


  }


  btnreloadClick() {

    location.reload();

  }

  async btnrecordClick() {


    let dialog;

    dialog=new Dialogs("Mirukuzuno","error");


    try {

 
      await RecordApp._getInstance().btnrecordreloadClick();
      document.getElementById("layerrecord").className = "d-block modal";


    }
    catch (e) {

      dialog.alert(e.toString());


    }

  }


  btnrecordcloseClick() {

    document.getElementById("layerrecord").className = "d-none modal";


  }


  async btnrecordreloadClick() {

    let record;
    let victimRecordService;
    let slcrecorddate;
    let node;
    let text;
    let dialog;

    dialog=new Dialogs("Mirukuzuno","error");


    victimRecordService=new VictimrecordService();
    try {
      record=await victimRecordService.getVictimRecords();
      slcrecorddate=document.getElementById("slcrecorddate")
      slcrecorddate.innerHTML="";
      for (let i=0;i<record.length;i++) {


        node=document.createElement("option");
        node.setAttribute("value",record[i].id);
        text=document.createTextNode(record[i].date);
        node.appendChild(text);
        slcrecorddate.append(node);
        


      }
    }
    catch(e) {

      dialog.alert("Error to read victim record")

    }  



  }

  async btnrecordplayClick() {

    let slcrecorddate;
    let victimRecordService;
    let record;
    let forensic;
    let dto;
    let audio;
    let dialog;

    dialog=new Dialogs("Mirukuzuno","error");
    slcrecorddate=document.getElementById("slcrecorddate")
    if (slcrecorddate.value!="") {


      victimRecordService=new VictimrecordService();

      try {

        record=await victimRecordService.getVictimRecord(slcrecorddate.value);
        forensic=new ForensicEncryptationService(localStorage.getItem("encryptationkey"))
        dto=new Object();
        dto.preCryptHash = record.preencriptedhash;
        dto.ecryptData = record.encripteddata;
        dto.postCryptHash = record.postencriptedhash;
        record=forensic.deencryptData(dto);
        audio=new AudioClipService(record);
        audio.play();
      }
      catch(e) {

        dialog.alert(e);

      }      

    }
    else {

      dialog.alert("You must select a date");

    }

    
  }


  static _getInstance() {



    return RecordApp.prototype.obj;

  }
}

window.customElements.define("record-app", RecordApp);