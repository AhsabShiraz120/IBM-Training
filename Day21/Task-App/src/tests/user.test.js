const request = require("supertest");

const app = require("../index");

const User = require("../models/user");


describe("Task API", () => {

    let token;


    // ==========================================
    // Create user before tests
    // ==========================================

    beforeAll(async () => {

        const user = new User({

            name: "Task User",

            email:
                `task${Date.now()}@example.com`,

            password: "MyPass777"

        });


        await user.save();


        token =
            user.generateAuthToken();

    });


    // ==========================================
    // Create task
    // ==========================================

    test("Should create a task", async () => {

        const response =
            await request(app)

                .post("/tasks")

                .set(
                    "Authorization",
                    `Bearer ${token}`
                )

                .send({

                    description:
                        "Finish Node.js project"

                })

                .expect(201);


        expect(
            response.body.description
        ).toBe("Finish Node.js project");


        expect(
            response.body.completed
        ).toBe(false);

    });


    // ==========================================
    // Get tasks
    // ==========================================

    test("Should get tasks", async () => {

        const response =
            await request(app)

                .get("/tasks")

                .set(
                    "Authorization",
                    `Bearer ${token}`
                )

                .expect(200);


        expect(
            Array.isArray(response.body)
        ).toBe(true);

    });

});