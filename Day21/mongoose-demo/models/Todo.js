const mongoose = require("mongoose");

// Define Todo structure
const todoSchema = new mongoose.Schema({

    // Todo text
    task: {
        type: String,
        required: true
    }

});

// Create Todo model
const Todo = mongoose.model("Todo", todoSchema);

// Export model
module.exports = Todo;