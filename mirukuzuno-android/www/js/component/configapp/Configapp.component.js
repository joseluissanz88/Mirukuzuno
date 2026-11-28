class ConfigApp extends HTMLElement {




  constructor() {
    super();

  }

  async connectedCallback() {



    const templateloader = new TemplateLoader();


    try {

      this.innerHTML = await templateloader.loadAsJSON("/js/component/configapp/Configapp.template.html");

    }
    catch (e) {

      this.innerHTML = "<p>Conection error</p> <button id=\"btnreloadconfigapp\" type=\"button\">Retry</button>"


    }

    if (document.getElementById("btnreloadconfigapp") != null) {
      document.getElementById("btnreloadconfigapp").onclick = this.btnreloadClick;
    }
    else {

      document.getElementById("btnconfig").onclick = this.btnconfigClick;
      document.getElementById("btnconfigclose").onclick = this.btnconfigcloseClick
      document.getElementById("btnconfigclose2").onclick = this.btnconfigcloseClick
      document.getElementById("btnconfigsave").onclick = this.btnconfigsaveClick;
      document.getElementById("btnconfigdetectbluetooth").onclick=this.btnconfigdetectbluetoothClick
      //document.getElementById("chkconfigactivespeach").onclick=this.chkconfigactivespeachClick
      



    }


  }
  

  btnreloadClick() {

    location.reload();

  }  


  btnconfigClick() {



    //if (localStorage.getItem("activespechalert")=="1") {

   //   document.getElementById("chkconfigactivespeach").checked=true;
   //   document.getElementById("txtconfigactivephrase").disabled=false;
   //   document.getElementById("txtconfigdeactivephrase").disabled=false;
      

   // }
   // else {

   //   document.getElementById("chkconfigactivespeach").checked=false;
   //   document.getElementById("txtconfigactivephrase").disabled=true;
   //   document.getElementById("txtconfigdeactivephrase").disabled=true;
 
      

      

    //}

    //if (localStorage.getItem("activephrase")!=null) {

    //  document.getElementById("txtconfigactivephrase").value=localStorage.getItem("activephrase");

    //}
    //else {

    //  document.getElementById("txtconfigactivephrase").value="";


    //}


    //if (localStorage.getItem("deactivephrase")!=null) {

   //   document.getElementById("txtconfigdeactivephrase").value=localStorage.getItem("deactivephrase");

   // }
   // else {

   //   document.getElementById("txtconfigdeactivephrase").value="";


    //}

    if (localStorage.getItem("encryptationkey")!=null) {

      document.getElementById("txtencryptationkey").value=localStorage.getItem("encryptationkey");

    }
    else {

      document.getElementById("txtencryptationkey").value="";


    }

    



    document.getElementById("layerconfig").className="d-block modal";






    
  }

  btnconfigsaveClick() {

    let dialog;
    dialog=new Dialogs("Mirukuzuno","error");

    if (document.getElementById("txtencryptationkey").checkValidity() == false) {


      dialog.alert("Encryptation key is not valid")


    }

    //else if (document.getElementById("chkconfigactivespeach").checked==true) {

    //  if (document.getElementById("txtconfigactivephrase").checkValidity() == false) {


    //    dialog.alert("Active pharse is not valid")
  
  
    //  }

    //  else if (document.getElementById("txtconfigdeactivephrase").checkValidity() == false) {


    //    dialog.alert("Deactive pharse is not valid")
  
  
   //   }
      
   //   else if (document.getElementById("txtconfigactivephrase").value.trim().toUpperCase()==document.getElementById("txtconfigdeactivephrase").value.trim().toUpperCase()) {


  //      dialog.alert("Active phrase and deactive phrase can be the same")
  
  
  //    }

  //    else {

  //      localStorage.setItem("activespechalert","1");
  //      localStorage.setItem("activephrase",document.getElementById("txtconfigactivephrase").value);
  //      localStorage.setItem("deactivephrase",document.getElementById("txtconfigdeactivephrase").value);
  //      localStorage.setItem("encryptationkey",document.getElementById("txtencryptationkey").value)
  //      document.getElementById("layerconfig").className = "d-none modal";
  //    }
    


  // }
    else {


      //localStorage.setItem("activespechalert","0");
      //localStorage.setItem("activephrase","");
      //localStorage.setItem("deactivephrase","");
      localStorage.setItem("encryptationkey",document.getElementById("txtencryptationkey").value)
      document.getElementById("layerconfig").className = "d-none modal";

    }


  }

  btnconfigcloseClick() {

    document.getElementById("layerconfig").className = "d-none modal";


  }

  async btnconfigdetectbluetoothClick() {

    let deadmanbutton;
    let successcallback
    let errorcallback;


    document.getElementById("btnconfigdetectbluetooth").disabled=true;
    deadmanbutton=DeadManButtonFactory.getInstance("BLUETOOTH");
    successcallback=deadmanbutton.getSuccessCallback()
    errorcallback=deadmanbutton.getSuccessCallback()
    deadmanbutton.setSuccessCallback(function(success) {

      let dialog;
      dialog = new Dialogs("Mirukuzuno", "success");
      deadmanbutton.setSuccessCallback(successcallback);
      deadmanbutton.setErrorCallback(errorcallback)
      dialog.alert("It is connect to bluetooth device");
      document.getElementById("btnconfigdetectbluetooth").disabled=false;
      deadmanbutton.listenAlert();
    
    });
    deadmanbutton.setErrorCallback(function(error) {

      let dialog;
      dialog = new Dialogs("Mirukuzuno", "error");
  
  
  
  
      dialog.confirm("It can not connect to bluetooth device. Do you try again?", function (result) {
  
  
        if (result == true) {
          deadmanbutton.connect("steagall");
        }
        else {
          deadmanbutton.setSuccessCallback(successcallback);
          deadmanbutton.setErrorCallback(errorcallback)
          document.getElementById("btnconfigdetectbluetooth").disabled=false;
     

        }
      });

    }) 

    deadmanbutton.connect("steagall");
  }


  //chkconfigactivespeachClick() {
  //  if (document.getElementById("chkconfigactivespeach").checked==true) {

 //     document.getElementById("txtconfigactivephrase").disabled=false;
 //     document.getElementById("txtconfigdeactivephrase").disabled=false;
    

 //   }
 //   else {

 //     document.getElementById("txtconfigactivephrase").disabled=true;
 //     document.getElementById("txtconfigdeactivephrase").disabled=true;
      

 //   }


//  }

}

window.customElements.define("config-app", ConfigApp);