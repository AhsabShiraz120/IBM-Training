// console.log("Hello World1");

// setTimeout(() => {
//     console.log("Hello World2");
// }, 1000);

const promise = new Promise((resolve, reject) => {
    setTimeout(() => {
        resolve("Hello World4");
    }, 1000);
});

async function fun() {
    const result = await promise;
    console.log(result);
    console.log("After await");
}

// fun();


promise.then((result)=>console.log(result+"using .then"));
console.log("After await");


// function asyncFunction(callback) {

//     callback("Hello World5");

// }

// asyncFunction(
//     (result) => {
//         console.log(result);
//     });
