class SpechToTextService {


    #language
    constructor(language = "es-ES") {

        this.#language = language;

    }

    setLanguage(language) {

        this.#language = language;

    }

    getLanguage() {


        return this.#language;


    }

    async getAvalaibleLanguages() {

        let retval;
        retval = new Promise(function (resolv, reject) {

            window.plugins.speechRecognition.getSupportedLanguage(function (success) {

                resolv(success);

            }, function (error) {

                reject = "Error to get avalaible languages";
            });

        });

        return retval;


    }

    async start() {

        let obj;
        let retval;
        retval = null;
        obj=this;
        retval = new Promise(function (resolv, reject) {

            let options = {
                "language":obj.getLanguage(),
                "showPopup":false
              }





            window.plugins.speechRecognition.isRecognitionAvailable(
                function (success) {


                    if (success == true) {
                        window.plugins.speechRecognition.hasPermission(
                            function (success) {

                                if (success == true) {
                                    window.plugins.speechRecognition.startListening(function (success) {

                                        resolv(success);

                                    }, function (error) {

                                        resolv(new Array());


                                    },options);

                                }
                                else {


                                    window.plugins.speechRecognition.requestPermission(function (success) {

                                        window.plugins.speechRecognition.startListening(function (success) {

                                            resolv(success);

                                        }, function (error) {

                                            resolv(new Array());


                                        },options);


                                    }, function (error) {
                                        reject = "Error to request permisions";

                                    });


                                }



                            }, function (error) {

                                reject = "Error to check permisions";

                            });


                    }
                    else {

                        reject = "Spech to text is not avalaible";

                    }



                }, function (error) {

                    reject = "Error to check if spech to text is not avalaible";



                });



        })

        return retval;


    }

    async stop() {
        let retval;
        retval = null;
        retval = new Promise(function (resolv, reject) {

        window.plugins.speechRecognition.stopListening(function (success){


            resolv(success);

        }, function(error) {

            reject("Error to stop spech to text")

        });

        });
        return retval;
    }



}