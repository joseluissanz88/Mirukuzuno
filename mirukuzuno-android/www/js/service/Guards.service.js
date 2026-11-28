class GuardsService {

  #loginservice


  constructor() {

    this.#loginservice = new LoginService();

  }

  async getGuardsFromServer() {

    let url;
    let headers;
    let token;
    let retval;

    retval = new Array();

    token = await this.#loginservice.getToken();

    url = (new AppConst()).BACKENDURL + "/Guard/Guard";
    headers = new Headers();
    headers.append("Authorization", "Bearer " + token);
    retval = await fetch(url, {
      method: 'GET', // *GET, POST, PUT, DELETE, etc.
      mode: 'cors', // no-cors, *cors, same-origin
      cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
      credentials: 'include', // include, *same-origin, omit
      headers: headers,
      //redirect: 'follow', // manual, *follow, error
      referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
    })


    if (retval.status != 200) {

      throw new Error("Error to get guard")


    }
    retval = await retval.json()


    return retval;

  }

/*
  async downloadsGuards() {


    let guards;
    let retval;

    retval = null;


    guards = await this.getGuardsFromServer();

    retval = new Promise(function (resolve, reject) {

      let openrequest;

      openrequest = indexedDB.open("mirukuzuno", 1);

      openrequest.onupgradeneeded = function (event) {
        let db;

        db = openrequest.result;
        if (event.oldVersion == 0) {

          db.createObjectStore('guards', { keyPath: 'id' });

        }
      };
      openrequest.onerror = function () {
        reject(openrequest.error);
      };

      openrequest.onsuccess = function () {
        let transaction;
        let store;
        let db;
        db = openrequest.result;
        transaction = db.transaction("guards", "readwrite");

        transaction.oncomplete = function () {
          resolve();
        };
        transaction.onerror = function () {

          reject(transaction.error)


        };

        store = transaction.objectStore("guards");


        store.clear();
        for (let i = 0; i < guards.length; i++) {



          store.add(guards[i])


        }


      };

    });


    return retval;

  }


  async getDownloadedGuards() {


    let retval;

    retval = null;

    retval = new Promise(function (resolve, reject) {

      let openrequest;

      openrequest = indexedDB.open("mirukuzuno", 1);

      openrequest.onupgradeneeded = function (event) {
        let db;

        db = openrequest.result;
        if (event.oldVersion == 0) {

          db.createObjectStore('guards', { keyPath: 'id' });

        }
      };
      openrequest.onerror = function () {
        reject(openrequest.error);
      };

      openrequest.onsuccess = function () {
        let transaction;
        let store;
        let request;
        let db;
        db = openrequest.result;
        transaction = db.transaction("guards", "readonly");

        transaction.oncomplete = function () {
        };
        transaction.onerror = function () {

          reject(transaction.error)


        };

        store = transaction.objectStore("guards");
        request = store.getAll()
        request.onsuccess = function () {
          if (request.result !== undefined) {
            resolve(request.result);
          } else {
            resolve(new Array());
          }
        };
        request.onerror = function () {

          reject(request.error);


        };

      };

    });


    return retval;

  }
*/


async downloadsGuards() {


  let guards;
  let db;

  db = null;
  guards = await this.getGuardsFromServer();

  db=new IndexedDBCRUDService("guards","guards",false);
  await db.deleteAll();
  for (let i=0;i<guards.length;i++) {

    await db.save(guards[i]);

  }

}


async getDownloadedGuards() {

  let db;
  let retval;

  retval =  new Array();
  db=new IndexedDBCRUDService("guards","guards",false)
  retval=await db.findAll();


  return retval;

}




  async hasgotGuards() {

    let retval;
    retval=false;

    retval=await this.getDownloadedGuards()
    retval=(retval.length>=1);

    return retval;


  }



  async addGuard(dto) {

    let url;
    let headers;
    let token;
    let retval;


    token = await this.#loginservice.getToken();

    url = (new AppConst()).BACKENDURL + "/Guard/Guard";
    headers = new Headers();
    headers.append("Authorization", "Bearer " + token);
    headers.append("Content-Type", "application/json")
    retval = await fetch(url, {
      method: 'POST', // *GET, POST, PUT, DELETE, etc.
      mode: 'cors', // no-cors, *cors, same-origin
      cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
      credentials: 'include', // include, *same-origin, omit
      headers: headers,
      //redirect: 'follow', // manual, *follow, error
      referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
      body: JSON.stringify(dto)// body data type must match "Content-Type" header
    })


    if (retval.status != 201) {



      throw new Error("Error to create guard");


    }

    retval = await retval.json();
    return retval;

  }


  async updateGuard(id_guard, dto) {

    let url;
    let headers;
    let token;
    let retval;

    token = await this.#loginservice.getToken();

    url = (new AppConst()).BACKENDURL + "/Guard/Guard/" + id_guard;
    headers = new Headers();
    headers.append("Authorization", "Bearer " + token);
    headers.append("Content-Type", "application/json")
    retval = await fetch(url, {
      method: 'PUT', // *GET, POST, PUT, DELETE, etc.
      mode: 'cors', // no-cors, *cors, same-origin
      cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
      credentials: 'include', // include, *same-origin, omit
      headers: headers,
      //redirect: 'follow', // manual, *follow, error
      referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
      body: JSON.stringify(dto)// body data type must match "Content-Type" header
    })


    if (retval.status != 201) {



      throw new Error("Error to update guard");


    }

    retval = await retval.json;
    return retval;

  }


  async deleteGuard(id_guard) {

    let url;
    let headers;
    let token;
    let retval;

    retval="";

    token = await this.#loginservice.getToken();

    url = (new AppConst()).BACKENDURL + "/Guard/Guard/" + id_guard;
    headers = new Headers();
    headers.append("Authorization", "Bearer " + token);
    headers.append("Content-Type", "application/json")
    retval = await fetch(url, {
      method: 'DELETE', // *GET, POST, PUT, DELETE, etc.
      mode: 'cors', // no-cors, *cors, same-origin
      cache: 'no-cache', // *default, no-cache, reload, force-cache, only-if-cached
      credentials: 'include', // include, *same-origin, omit
      headers: headers,
      //redirect: 'follow', // manual, *follow, error
      referrerPolicy: 'origin-when-cross-origin', // no-referrer, *no-referrer-when-downgrade, origin, origin-when-cross-origin, same-origin, strict-origin, strict-origin-when-cross-origin, unsafe-url
    })


    if (retval.status != 204) {



      throw new Error("Error to delete guard");


    }



  }

}