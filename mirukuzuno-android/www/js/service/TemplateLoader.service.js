class TemplateLoader {

    constructor() {


    }

    async loadAsText(url) {

        const response=await this.#loadTemplate(url)
        return await response.text();




    }
    
    async loadAsJSON(url) {

        const response=await this.#loadTemplate(url)
        return await response.text();




    }
    



    async #loadTemplate(url) {

        const retval=await fetch(url);
        if (retval.status!=200) {

          throw new Error("Connection error");

        }



        return retval;

    }


}