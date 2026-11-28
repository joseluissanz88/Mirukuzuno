"use strict";
class AvalaibleNetworksDTO {

  constructor(name="",mac="",type=1) {


    this._name=name;
    this._mac=mac;
    this._type=type;


  }

  setName(name) {

    this._name=name;

  }

  getName() {

    return this._name;

  }


  setMac(mac) {

    this._mac=mac;

  }

  getMac() {

    return this._mac;

  }


  setType(type) {

    this._type=type;

  }

  getType() {

    return this._type;

  }




}
AvalaibleNetworksDTO.prototype.BLUETOOTH=1;
AvalaibleNetworksDTO.prototype.WIFI=2;
