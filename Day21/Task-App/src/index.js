require("dotenv").config();

const express = require("express");

const connectDB = require("./db/mongoose");

const userRouter = require("./routers/user");

const taskRouter = require("./routers/task");


const app = express();


// JSON middleware
app.use(express.json());


// Connect MongoDB
connectDB();


// Routes
app.use("/users", userRouter);

app.use("/tasks", taskRouter);


// Start server
const PORT = process.env.PORT || 3000;

app.listen(PORT, () => {

    console.log(`Server running on port ${PORT}`);

});


module.exports = app;