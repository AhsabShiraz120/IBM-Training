const express = require("express");
const Task = require("../models/task");
const auth = require("../middlleware/auth");

const router = express.Router();


// CREATE TASK
router.post("/", auth, async (req, res) => {

    try {

        const task = new Task({
            description: req.body.description,
            owner: req.user._id
        });

        await task.save();

        res.status(201).send(task);

    } catch (error) {

        console.log(error);

        res.status(400).send({
            error: error.message
        });

    }

});


// GET TASKS
router.get("/", auth, async (req, res) => {

    try {

        const tasks = await Task.find({
            owner: req.user._id
        });

        res.send(tasks);

    } catch (error) {

        res.status(500).send({
            error: error.message
        });

    }

});


module.exports = router;