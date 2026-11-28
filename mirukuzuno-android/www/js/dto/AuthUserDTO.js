class AuthUserDTO {

    #id;
    #email;
    #role;
    #mobileid;

    constructor(id,email,role,mobileid) {

        this.#id=id;
        this.#email=email;
        this.#role=role;
        this.#mobileid=mobileid;

    }


    
    getId() {

        return this.#id;


    }


    getEmail() {

        return this.#email;


    }


    getRole() {

        return this.#role;
    }

    getMobileid() {

        return this.#mobileid;
    }



}