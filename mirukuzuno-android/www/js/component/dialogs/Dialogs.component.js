class Dialogs {

    #title;
    #icon;

    constructor(title = "", icon = "") {

        this.#title = title;
        this.#icon = icon;

    }


    setTitle(title) {

        this.#title = title;

    }

    getTitle() {

        return this.#title;

    }

    setIcon(icon) {

        this.#icon = icon;

    }

    getIcon() {

        return this.#icon;

    }





    alert(text,callback=null) {

        Swal.fire({
            title: this.#title,
            icon: this.#icon,
            text: text,
            confirmButtonText: 'Accept',
        }).then((result) => {
            if (callback!=null) {

                callback()
            }
            
        });


    }


    confirm(text, callback) {

        Swal.fire({
            title: this.#title,
            icon: this.#icon,
            text: text,
            showCancelButton: true,
            confirmButtonText: 'Accept',
            cancelButtonText: 'Cancel',
        }).then((result) => {
            if (result.isConfirmed) {

                callback(true);

            }
            else {

                callback(false);

            }
        });


    }

phoneInput(text,callback) {

    Swal.fire({
        title: this.#title,
        icon: this.#icon,
        text: text,
        html:
          '<input id="phone" class="swal2-input" pattern="[0-9]{4,8}">',
        focusConfirm: false,
        //preConfirm: () => {
        //  return 
        //    document.getElementById('phone').value
          
        //}
      }).then((result) =>{

        if (document.getElementById("phone").checkValidity()==true) {

            callback(document.getElementById("phone").value)

        }
        else {

            callback("");
        }
      });
      
}

}