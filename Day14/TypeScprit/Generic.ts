function printValue<T>(value: T): T {
    return value;
}

console.log(printValue<number>(100));
console.log(printValue<string>("Hello"));
console.log(printValue<boolean>(true));