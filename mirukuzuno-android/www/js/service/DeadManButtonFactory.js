class DeadManButtonFactory {


  static getInstance(connection) {

    let retval;

    retval=null;
    if (typeof(connection)=="string") {

      if (connection.trim().toUpperCase()=="BLUETOOTH") {

        //retval=new DeadManButtonImpl();
        retval=DeadManButtonFactory.prototype.SMSDEADMANBUTTON;
      }
   }

    return retval;


  }




}
DeadManButtonFactory.prototype.SMSDEADMANBUTTON=new DeadManButtonImpl();