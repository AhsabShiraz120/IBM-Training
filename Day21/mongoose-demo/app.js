const express = require("express");
const mongoose = require("mongoose");
require("dotenv").config();


// Import Todo model
const Todo = require("./models/Todo");


// ==========================================
// Initialize Express
// ==========================================

const app = express();


// ==========================================
// Configure EJS
// ==========================================

app.set("view engine", "ejs");


// ==========================================
// Middleware
// ==========================================

// Read data submitted from HTML forms
app.use(express.urlencoded({ extended: true }));


// ==========================================
// Connect to MongoDB
// ==========================================

mongoose.connect(process.env.MONGO_URL)

    .then(() => {
        console.log("MongoDB connected");
    })

    .catch((error) => {
        console.log("MongoDB connection error:", error);
    });


// ==========================================
// GET /
// Display all todos
// ==========================================

app.get("/", async (req, res) => {

    try {

        // Get all todos from MongoDB
        const todos = await Todo.find();

        // Send todos to EJS
        res.render("index", {
            todos: todos
        });

    } catch (error) {

        console.log(error);

        res.send("Error loading todos");

    }

});


// ==========================================
// POST /add
// Add a new todo
// ==========================================

app.post("/add", async (req, res) => {

    try {

        // Get task from form
        const task = req.body.task;

        // Create new Todo
        const todo = new Todo({
            task: task
        });

        // Save Todo to MongoDB
        await todo.save();

        // Go back to home page
        res.redirect("/");

    } catch (error) {

        console.log(error);

        res.send("Error adding todo");

    }

});


// ==========================================
// POST /delete
// Delete a todo
// ==========================================

app.post("/delete", async (req, res) => {

    try {

        // Get Todo ID from form
        const id = req.body.id;

        // Delete Todo from MongoDB
        await Todo.findByIdAndDelete(id);

        // Go back to home page
        res.redirect("/");

    } catch (error) {

        console.log(error);

        res.send("Error deleting todo");

    }

});


// ==========================================
// Start server
// ==========================================

const PORT = 3000;

app.listen(PORT, () => {

    console.log(`Todo app running on http://localhost:${PORT}`);

});