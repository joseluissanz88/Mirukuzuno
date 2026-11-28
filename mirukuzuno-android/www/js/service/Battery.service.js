class BatteryService {

    #level;
    #plugged;


    constructor() {

        this.#level=100;
        this.#plugged=false;
        window.addEventListener("batterystatus", this._getBatteryStatus, false);
        
    }


    setLevel(level) {


        this.#level=level;

    }

    getLevel() {

        return this.#level;

    }


    setPlugged(plugged) {

        this.#plugged=plugged;

    }

    isPlugged() {

        return this.#plugged;

    }

    static getInstance() {


        if (BatteryService.prototype.obj==null) {
            BatteryService.prototype.obj=new BatteryService();
        }
        return BatteryService.prototype.obj;

    }

    _getBatteryStatus(status) {

        let batteryservice;
        batteryservice=BatteryService.getInstance();


        batteryservice.setLevel(status.level);
        batteryservice.setPlugged(status.isPlugged);


    }


    


}
BatteryService.prototype.obj=null;