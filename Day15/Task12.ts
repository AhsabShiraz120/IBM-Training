class Student{
    name:string;

    constructor(name:string){
        this.name=name;
    }

    display(){
        console.log("Stundent Name: "+this.name)
    }
}

const s1=new Student("Jhon");
s1.display();