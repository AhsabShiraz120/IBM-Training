const jwt = require("jsonwebtoken");
const User = require("../models/user");

const auth = async (req, res, next) => {

    try {

        console.log("AUTH MIDDLEWARE");
        console.log("next type:", typeof next);

        const authHeader = req.headers.authorization;

        if (!authHeader) {
            return res.status(401).send({
                error: "No authorization header"
            });
        }

        const token = authHeader.replace("Bearer ", "");

        const decoded = jwt.verify(
            token,
            process.env.JWT_SECRET
        );

        const user = await User.findById(decoded.userId);

        if (!user) {
            return res.status(401).send({
                error: "User not found"
            });
        }

        req.user = user;

        next();

    } catch (error) {

        console.log("AUTH ERROR:", error);

        res.status(401).send({
            error: "Authentication failed"
        });

    }
};

module.exports = auth;