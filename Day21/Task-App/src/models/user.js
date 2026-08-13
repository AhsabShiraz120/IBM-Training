const mongoose = require("mongoose");
const bcrypt = require("bcryptjs");
const jwt = require("jsonwebtoken");

// ==========================================
// User Schema
// ==========================================

const userSchema = new mongoose.Schema({

    name: {
        type: String,
        required: true,
        trim: true
    },

    email: {
        type: String,
        required: true,
        unique: true,
        lowercase: true,
        trim: true
    },

    password: {
        type: String,
        required: true,
        minlength: 6
    }

});


// ==========================================
// Hash password before saving
// ==========================================

userSchema.pre("save", async function(next) {

    // If password was not changed,
    // don't hash it again
    if (!this.isModified("password")) {
        return next();
    }

    // Hash password
    this.password = await bcrypt.hash(
        this.password,
        10
    );

    // next();

});


// ==========================================
// Generate JWT Token
// ==========================================

userSchema.methods.generateAuthToken = function() {

    const token = jwt.sign(
        {
            userId: this._id
        },
        process.env.JWT_SECRET,
        {
            expiresIn: "1h"
        }
    );

    return token;
};

// ==========================================
// Compare Password
// ==========================================

userSchema.methods.comparePassword = async function(password) {

    return await bcrypt.compare(
        password,
        this.password
    );

};


// ==========================================
// Create User Model
// ==========================================

const User = mongoose.model(
    "User",
    userSchema
);

module.exports = User;