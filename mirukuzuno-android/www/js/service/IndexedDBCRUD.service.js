class IndexedDBCRUDService {


    #database;
    #table;
    #keyType;

    
    constructor(database, table,autoIncrementKey=true) {

        if (database == null || database.trim() == "") {

            throw new Error("Database is not valid");

        }
        else if (table == null || table.trim() == "") {

            throw new Error("Table is not valid");


        }
        else {

            this.#database = database;
            this.#table = table;

            if (autoIncrementKey==true) {

                this.#keyType={
                    autoIncrement: true
                }

            }
            else {

                this.#keyType={ 
                    keyPath: 'id' 
                }


            }



        }




    }

    async findAll() {

        let database;
        let table;
        let keyType;
        let retval;

        retval = null;
        database = this.#database;
        table = this.#table;
        keyType=this.#keyType;

        retval = new Promise(function (resolve, reject) {



            let openrequest;

            openrequest = indexedDB.open(database, 1);

            openrequest.onupgradeneeded = function (event) {
                let db;

                db = openrequest.result;
                if (event.oldVersion == 0) {

                    db.createObjectStore(table, keyType);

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
                transaction = db.transaction(table, "readonly");

                transaction.oncomplete = function () {
                };
                transaction.onerror = function () {

                    reject(transaction.error)


                };

                store = transaction.objectStore(table);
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




        })

        return retval;


    }


    async findById(id) {

        let database;
        let table;
        let idKey;
        let keyType
        let retval;

        retval = null;
        database = this.#database;
        table = this.#table;
        idKey=id;
        keyType=this.#keyType;

        retval = new Promise(function (resolve, reject) {



            let openrequest;

            openrequest = indexedDB.open(database, 1);

            openrequest.onupgradeneeded = function (event) {
                let db;

                db = openrequest.result;
                if (event.oldVersion == 0) {

                    db.createObjectStore(table, keyType);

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
                transaction = db.transaction(table, "readonly");

                transaction.oncomplete = function () {
                };
                transaction.onerror = function () {

                    reject(transaction.error)


                };

                store = transaction.objectStore(table);
                request = store.get(idKey)
                request.onsuccess = function () {
                    if (request.result !== undefined) {
                        resolve(request.result);
                    } else {
                        resolve(null);
                    }
                };
                request.onerror = function () {

                    reject(request.error);


                };

            };




        })

        return retval;


    }

    async save(data) {

        let database;
        let table;
        let datainsert;
        let keyType;
        let retval;

        retval = null;
        database = this.#database;
        table = this.#table;
        datainsert=data;
        keyType=this.#keyType;


        retval = new Promise(function (resolve, reject) {

            let openrequest;
      
            openrequest = indexedDB.open(database, 1);
      
            openrequest.onupgradeneeded = function (event) {
              let db;
      
              db = openrequest.result;
              if (event.oldVersion == 0) {
      
                db.createObjectStore(table, keyType);
      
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
              transaction = db.transaction(table, "readwrite");
      
              transaction.oncomplete = function () {
                resolve();
              };
              transaction.onerror = function () {
      
                reject(transaction.error)
      
      
              };
      
              store = transaction.objectStore(table);
      
     
      
                store.put(data)
      
      
      
            };
      
          });
      
      
          return retval;



    }


    async deleteById(id) {

        let database;
        let table;
        let idKey;
        let keyType;
        let retval;

        retval = null;
        database = this.#database;
        table = this.#table;
        idKey=id;
        keyType=this.#keyType;


        retval = new Promise(function (resolve, reject) {

            let openrequest;
      
            openrequest = indexedDB.open(database, 1);
      
            openrequest.onupgradeneeded = function (event) {
              let db;
      
              db = openrequest.result;
              if (event.oldVersion == 0) {
      
                db.createObjectStore(table, keyType);
      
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
              transaction = db.transaction(table, "readwrite");
      
              transaction.oncomplete = function () {
                resolve();
              };
              transaction.onerror = function () {
      
                reject(transaction.error)
      
      
              };
      
              store = transaction.objectStore(table);
      
     
      
                store.delete(idKey)
      
      
      
            };
      
          });
      
      
          return retval;



    }


    async deleteAll() {

        let database;
        let table;
        let keyType;
        let retval;

        retval = null;
        database = this.#database;
        table = this.#table;
        keyType=this.#keyType;


        retval = new Promise(function (resolve, reject) {

            let openrequest;
      
            openrequest = indexedDB.open(database, 1);
      
            openrequest.onupgradeneeded = function (event) {
              let db;
      
              db = openrequest.result;
              if (event.oldVersion == 0) {
      
                db.createObjectStore(table, keyType);
      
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
              transaction = db.transaction(table, "readwrite");
      
              transaction.oncomplete = function () {
                resolve();
              };
              transaction.onerror = function () {
      
                reject(transaction.error)
      
      
              };
      
              store = transaction.objectStore(table);
      
     
      
                store.clear();
      
      
      
            };
      
          });
      
      
          return retval;



    }

}