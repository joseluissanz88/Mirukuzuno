class CaptureAudioService {





    constructor() {


        if (!window.audioinput) {


            throw new Error("It has not got audio input support");

        }

        this._tempURL = "";



    }




    async start() {


        let obj;
        let retval;

        retval = null;

        obj = this;


        retval = new Promise(function (resolv, reject) {

            let date;

            if (window.audioinput.isCapturing() == true) {

                reject("It is yet capturing")

            }
            else {

                window.audioinput.initialize({
                    sampleRate: 16000,
                    bufferSize: 8192,
                    channels: 1,
                    format: audioinput.FORMAT.PCM_16BIT,
                    audioSourceType: audioinput.AUDIOSOURCE_TYPE.DEFAULT,
                    fileUrl: cordova.file.cacheDirectory
                }, function () {
                    window.audioinput.checkMicrophonePermission(function (permision) {

                        if (permision == true) {

                            date = new Date();
                            obj._tempURL = cordova.file.cacheDirectory + date.getTime() + ".wav";
                            audioinput.start({
                                fileUrl: obj._tempURL
                            });
                            resolv("");

                        }
                        else {

                            window.audioinput.getMicrophonePermission(function (permision) {


                                if (permision == true) {


                                    date = new Date();
                                    obj._tempURL = cordova.file.cacheDirectory + date.getTime() + ".wav";
                                    audioinput.start({
                                        fileUrl: obj._tempURL
                                    });
                                    resolv("");




                                }
                                else {

                                    reject("Permision Error");


                                }

                            });

                        }

                    });

                });


            }

        });





        return retval;

    }

    async stop() {

        let obj;
        let retval;

        retval = null;
        obj = this;

        retval = new Promise(function (resolv, reject) {
            if (window.audioinput.isCapturing() == false) {

                reject("It is not capturing")

            }
            else {



                audioinput.stop(function (url) {


                    function sleep() {

                        window.resolveLocalFileSystemURL(obj._tempURL, function (tempFile) {
                            tempFile.file(function (tempWav) {
                                let reader
                                reader = new FileReader();
                                reader.onloadend = function (e) {
                                    let blob 
                                    blob= new Blob([new Uint8Array(this.result)], { type: "audio/wav" });
    
                                    reader = new FileReader()
                                    reader.onloadend = function (e) {

                                        let data=new Array()
                                        data[0]=(new Date()).toISOString()
                                        data[1]=this.result
                                        resolv(data)

                                    }
                                    reader.readAsDataURL(blob)


                                }
                                reader.readAsArrayBuffer(tempWav);
                            });
                        }, function (e) {
                            setTimeout(sleep,5000);
                        });
                    }

                    setTimeout(sleep,5000);


                });

            }
        });
        return retval;

    }


    isCapturing() {

        return window.audioinput.isCapturing();

    }


}