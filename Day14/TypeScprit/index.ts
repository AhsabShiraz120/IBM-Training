let message: string = "Hello, World!";
console.log(message);
function sum(a: number, b: number): number {
    return a + b;
}
console.log(sum(4, 4));

interface User {
    id: number;
    name: string;
    email?: string;
    print?: (id: number, name: string) =>void;// for just printing
}

let user: User = {
    id: 1,
    name: "mohan",
    print(id, name) {
        console.log(`id: ${id}, name: ${name}`);
    }
}

user.print?.(user.id, user.name);