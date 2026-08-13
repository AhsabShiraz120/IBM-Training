const request = require("supertest");

const app = require("../index");

const User = require("../models/user");


describe("User API", () => {


    // ==========================================
    // Signup test
    // ==========================================

    test("Should create a new user", async () => {

        const user = {

            name: "Test User",

            email:
                `test${Date.now()}@example.com`,

            password: "MyPass777"

        };


        const response =
            await request(app)

                .post("/users")

                .send(user)

                .expect(201);


        expect(response.body.user.email)
            .toBe(user.email);

        expect(response.body.token)
            .toBeDefined();

    });


    // ==========================================
    // Login test
    // ==========================================

    test("Should login existing user", async () => {

        const email =
            `login${Date.now()}@example.com`;


        const user = new User({

            name: "Login User",

            email: email,

            password: "MyPass777"

        });


        await user.save();


        const response =
            await request(app)

                .post("/users/login")

                .send({

                    email: email,

                    password: "MyPass777"

                })

                .expect(200);


        expect(response.body.token)
            .toBeDefined();

    });

});