const express = require("express");
const User = require("../models/user");
const auth = require("../middlleware/auth");

const router = express.Router();


// ==========================================
// SIGNUP
// POST /users
// ==========================================

router.post("/", async (req, res) => {

    try {

        const user = new User({
            name: req.body.name,
            email: req.body.email,
            password: req.body.password
        });

        await user.save();

        // Generate JWT
        const token = user.generateAuthToken();

        res.status(201).send({
            user: {
                id: user._id,
                name: user.name,
                email: user.email
            },
            token: token
        });

    } catch (error) {

        console.log(error);

        res.status(400).send({
            error: error.message
        });

    }

});


// ==========================================
// LOGIN
// POST /users/login
// ==========================================

router.post("/login", async (req, res) => {

    try {

        const user = await User.findOne({
            email: req.body.email
        });

        if (!user) {

            return res.status(400).send({
                error: "Invalid email or password"
            });

        }

        const isMatch = await user.comparePassword(
            req.body.password
        );

        if (!isMatch) {

            return res.status(400).send({
                error: "Invalid email or password"
            });

        }

        // Generate JWT
        const token = user.generateAuthToken();

        res.send({
            user: {
                id: user._id,
                name: user.name,
                email: user.email
            },
            token: token
        });

    } catch (error) {

        console.log(error);

        res.status(500).send({
            error: error.message
        });

    }

});


// ==========================================
// GET PROFILE
// GET /users/me
// ==========================================

router.get("/me", auth, async (req, res) => {

    res.send({
        id: req.user._id,
        name: req.user.name,
        email: req.user.email
    });

});


module.exports = router;