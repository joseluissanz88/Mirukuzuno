class TimerService {


    #interval
    #timerinterface
    #worker
    constructor(timerinterface) {

        this.#interval=100
        if (timerinterface==null || (timerinterface instanceof TimerInterface)==false) {

            throw new Error("No valid TimerInterface");

        }
        else {

            this.#timerinterface=timerinterface;
        }

        this.#worker=null;            


    }


    setInterval(interval) {


        if (this.#interval<100) {

            throw new Error("Interval can not be less 100 milliseconds")

        }
        else {


            this.#interval=interval;


        }

    }

    getIntertval() {

        return this.#interval;

    }


    start() {


        let timer;
        timer=this;
        this.stop()
        this.#worker=new Worker("js/service/workers/TimerWorker.js")
        this.#worker.timerinterface=this.#timerinterface
        this.#worker.onmessage=function(e) {

                this.timerinterface.timer(timer);


        }
        this.#worker.postMessage(this.#interval)


    }
    stop() {

        try {

            this.#worker.terminate();

        }
        catch(e) {


        }
        finally {

            this.#worker=null;

        }
        

    }

}