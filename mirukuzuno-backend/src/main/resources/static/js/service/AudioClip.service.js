class AudioClipService {

    #media

    constructor(url) {


        this.#media=new Audio(url)

    
    }


    play() {

        this.#media.play();


    }


    stop() {

        this.#media.stop();


    }
    loop() {

        this.#media.loop();


    }
    

}