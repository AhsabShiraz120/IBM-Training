class Student {

    public name: string;
    private age: number;
    protected course: string;

    constructor(name: string, age: number, course: string) {
        this.name = name;
        this.age = age;
        this.course = course;
    }
    
    //default constuctor
    // constructor() {
    //     this.name = "";
    //     this.age = 0;
    //     this.course = "";
    // }

    public displayDetails(): void {
        console.log("Name: " + this.name);
        console.log("Age: " + this.age);
        console.log("Course: " + this.course);
    }
}

let student = new Student("Ahsab", 22, "Java Full Stack");

console.log(student.name);     // Accessible
// console.log(student.age);   // Error (private)
// console.log(student.course);// Error (protected)

student.displayDetails();