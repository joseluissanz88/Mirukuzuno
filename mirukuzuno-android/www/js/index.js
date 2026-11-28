document.addEventListener('deviceready', onDeviceReady, false);


function onDeviceReady() {

    if (typeof (cordova) != "undefined") {

        cordova.plugins.backgroundMode.on("enable", function() {

        });


        cordova.plugins.backgroundMode.on("disable", function() {

        });

   

        cordova.plugins.backgroundMode.on("activate", function() {

            cordova.plugins.backgroundMode.disableWebViewOptimizations();
        });
        cordova.plugins.backgroundMode.on("deactivate", function() {

        });
        cordova.plugins.backgroundMode.on("failure", function() {

        });



        cordova.plugins.backgroundMode.enable();
        cordova.plugins.backgroundMode.wakeUp();
        //cordova.plugins.backgroundMode.unlock();
        cordova.plugins.backgroundMode.disableBatteryOptimizations();
        cordova.plugins.backgroundMode.isIgnoringBatteryOptimizations(function(isIgnoring) {
        
        });
    }

}
