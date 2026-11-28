class ForensicEncryptationService {

    #encryptationKey;

    constructor(encryptationKey) {

        if (encryptationKey != null && encryptationKey.trim() != "") {

            this.#encryptationKey = encryptationKey;

        }
        else {

            throw new Error("Encryptation key is not valid");



        }




    }



    encryptData(data) {


        let iv;
        let retval;

        retval = new Object();
        iv = CryptoJS.lib.WordArray.random(16);
        retval.preCryptHash = CryptoJS.SHA256(data).toString();
        retval.ecryptData = CryptoJS.AES.encrypt(data, this.#encryptationKey, { iv }).toString();
        retval.postCryptHash = CryptoJS.SHA256(retval.ecryptData).toString();

        return retval;


    }

    deencryptData(data) {


        let retval;
        retval = "";




        if (CryptoJS.SHA256(data.ecryptData).toString() == data.postCryptHash) {

            try {
            retval = CryptoJS.AES.decrypt(data.ecryptData, this.#encryptationKey).toString(CryptoJS.enc.Utf8);
            }
            catch(e) {

                throw new Error("Error to decrypt")

            }    
            if (CryptoJS.SHA256(retval).toString() != data.preCryptHash) {

                throw new Error("Not is same hash")


            }

        }
        else {


            throw new Error("Not is same hash")

        }

        return retval;


    }



}