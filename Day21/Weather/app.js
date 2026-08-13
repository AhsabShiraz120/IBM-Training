// Import Express
const express = require("express");

// Load .env variables
require("dotenv").config();

// Create Express application
const app = express();

// Tell Express to use EJS
app.set("view engine", "ejs");


// ==========================================
// Function to get weather
// ==========================================

async function getWeather(city) {

    try {

        // Create OpenWeatherMap API URL
        const url =
            `https://api.openweathermap.org/data/2.5/weather` +
            `?q=${city}` +
            `&appid=${process.env.WEATHER_KEY}` +
            `&units=metric`;

        // Call weather API
        const response = await fetch(url);

        // Check whether API request was successful
        if (!response.ok) {
            throw new Error("City not found");
        }

        // Convert response into JSON
        const data = await response.json();

        // Return only required information
        return {
            city: data.name,
            country: data.sys.country,
            temperature: data.main.temp,
            feelsLike: data.main.feels_like,
            humidity: data.main.humidity,
            forecast: data.weather[0].description
        };

    } catch (error) {

        // Pass error to the calling function
        throw error;
    }
}


// ==========================================
// Home page
// ==========================================

app.get("/", (req, res) => {

    // Show weather page initially
    // No weather and no error yet
    res.render("weather", {
        weather: null,
        error: null
    });

});


// ==========================================
// Weather route
// ==========================================

app.get("/weather", async (req, res) => {

    try {

        // Get city from URL
        // Example:
        // /weather?city=Bangalore

        const city = req.query.city;


        // Check whether city was entered
        if (!city) {

            return res.render("weather", {
                weather: null,
                error: "Please enter a city"
            });

        }


        // Call weather function
        const weather = await getWeather(city);


        // Send weather data to EJS
        res.render("weather", {
            weather: weather,
            error: null
        });


    } catch (error) {

        // If something goes wrong
        res.render("weather", {
            weather: null,
            error: "Unable to find weather for this city"
        });

    }

});


// ==========================================
// Start server
// ==========================================

const PORT = 3000;

app.listen(PORT, () => {

    console.log(`Weather app running on port ${PORT}`);

});