class userDTO {


    constructor(id=0,email = "", password = "", role = null, name = "", lastname = "") {

        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
        this.name = name
        this.lastname = lastname;


    }

    setId(id) {

        this.id = id;

    }
    getId() {

        return this.id;
    }



    setEmail(email) {

        this.email = email;

    }
    getEmail() {

        return this.email;

    }




    setPassword(password) {

        this.password = password;

    }
    getPassword() {

        return this.password;

    }


    setRole(role) {

        this.role = role;

    }
    getRole() {

        return this.role;

    }

    setName(name) {

        this.name = name;

    }
    getName() {

        return this.name;

    }

    setLastname(lastname) {

        this.lastname = lastname

    }
    getLastname() {

        return this.lastname;

    }


}