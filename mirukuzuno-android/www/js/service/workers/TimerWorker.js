let interval;

function timer() {


    postMessage("");
    setTimeout(timer,interval)
}

onmessage=function(e) {

    interval=e.data;
    setTimeout(timer,interval);


}