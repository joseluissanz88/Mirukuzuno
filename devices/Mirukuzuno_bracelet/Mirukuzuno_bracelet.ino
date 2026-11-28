
#include "BluetoothSerial.h"

#if !defined(CONFIG_BT_ENABLED) || !defined(CONFIG_BLUEDROID_ENABLED)
#error Bluetooth is not enabled! Please run `make menuconfig` to and enable it
#endif
#if !defined(CONFIG_BT_SPP_ENABLED)
#error Serial Bluetooth not available or not enabled. It is only available for the ESP32 chip.
#endif
 
BluetoothSerial SerialBT; 
#define BUTTON_PIN 4




bool activeAlarm=false;             
long previousMillis = 0;        
long intervalOn = 3000;           
long intervalOff = 500;        


 
void setup()
{

  
  // Entramos en modo comandos AT para configurar nuestro módulo bluetooth
  pinMode(BUTTON_PIN,INPUT);
  Serial.println("Stating serial");
  Serial.begin(115200);
  Serial.println("Configuring bluetooth");
  SerialBT.enableSSP();
  SerialBT.begin("steagall");
 
  
 

  Serial.println("Bluetooth configured");

 

}

void loop()
{

  int buttonstatus;
  boolean repeat;
  unsigned long currentMillis;
  
  buttonstatus=touchRead(BUTTON_PIN);
  Serial.println(buttonstatus);
  
  currentMillis = millis();
  
  if (buttonstatus<60) {
  
   Serial.println("IF");
  
    if(currentMillis - previousMillis > intervalOn) {
      previousMillis = currentMillis;   
      activeAlarm=true;
    }
    Serial.println("SALE IF");
    
  } else {


    Serial.println("ELSE");
  
    if(currentMillis - previousMillis > intervalOff) {
      previousMillis = currentMillis;   
      activeAlarm=false;
    }
    Serial.println("SALE ELSE");

    
  }

  if (activeAlarm==true) {
    activeAlarm=false;
    repeat=true;
    while(repeat==true) {



        SerialBT.println("ALERT\n");
        while(!SerialBT.available()) {

          delay(200);
            
        }

        if (SerialBT.readString().startsWith("OK")==true) {

          repeat=false;
        }
      
    }
  }

  
}
