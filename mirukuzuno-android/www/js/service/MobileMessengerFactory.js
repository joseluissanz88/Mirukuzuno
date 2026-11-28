class MobileMessengerFactory {

  static getInstance(messenger){

    let retval;
    retval=null;
    //if (messenge.trim().toUpperCase()=="WHATSAPP") {

    //  retval=new WhatsAppMessenger(config,successcallback,errorcallback);

    //}

    //else if (messenge.trim().toUpperCase()=="SMS") {

    if (messenger.trim().toUpperCase()=="SMS") {

      retval=new SMSMessenger({replaceLineBreaks: true,android: {intent: ''}});

    }

    return retval;

  }



}
