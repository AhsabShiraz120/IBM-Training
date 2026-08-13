// Import Express framework
// Express helps us create a web server and define routes
const express = require('express');

// Import body-parser middleware
// Used to read data coming from HTML forms
const bodyParser = require('body-parser');


// Temporary storage for notes
// This is NOT a database
// Data will be lost when the server restarts
const notes = [
    {
        noteId: 1,
        noteContent: "Hey, Prasunamba you can add your important notes here."
    }
];


// Create Express application
const app = express();


// Configure EJS as the view engine
// Express will look for .ejs files inside the views folder
app.set('view engine', 'ejs');


// Middleware to parse JSON data
app.use(bodyParser.json());


// Middleware to parse HTML form data
// Makes submitted form values available in req.body
app.use(
    bodyParser.urlencoded({
        extended: true
    })
);


// ====================================================
// GET /
// Display all notes
// ====================================================

app.get("/", function (req, res) {

    // Render home.ejs
    // Pass notes array as "data"
    res.render("home", {
        data: notes
    });

});


// ====================================================
// POST /
// Add a new note
// ====================================================

app.post("/", (req, res) => {

    // Get note content from form
    const noteContent = req.body.noteContent;

    // Generate a new ID
    const noteId = notes.length + 1;

    // Add note into notes array
    notes.push({
        noteId: noteId,
        noteContent: noteContent
    });

    // Render page again with updated notes
    res.render("home", {
        data: notes
    });

});


// ====================================================
// POST /update
// Update an existing note
// ====================================================

app.post('/update', (req, res) => {

    console.log(notes.forEach((note)=>console.log(note.noteId,note.noteContent)));
    // Get note ID from form
    var noteId = req.body.noteId;

    // Get updated note text
    var noteContent = req.body.noteContent;

    // Search through all notes
    notes.forEach(note => {

        // Find matching note
        if (note.noteId == noteId) {

            // Update note content
            note.noteContent = noteContent;

        }

    });
    // Display updated notes
    res.render("home", {
        data: notes
    });

});


// ====================================================
// POST /delete
// Delete a note
// ====================================================

app.post('/delete', (req, res) => {

    // Get note ID from form
    var noteId = req.body.noteId;

    // Track current position
    var j = 0;

    notes.forEach(note => {

        j = j + 1;

        // Find note to delete
        if (note.noteId == noteId) {

            // Remove note from array
            notes.splice((j - 1), 1);

        }

    });

    // Render page again
    res.render("home", {
        data: notes
    });

});


// ====================================================
// Start Server
// ====================================================

app.listen(3000, () => {

    console.log("App is running on port 3000");

});