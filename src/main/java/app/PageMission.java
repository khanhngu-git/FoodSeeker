package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 */

public class PageMission implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/mission.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>About Us</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
            <div class='topnav'>
                <a href='/'>WEBSITE LOGO NAME / BRAND</a>
                <a href='mission.html'>ABOUT US</a>
                <a href='page2A.html'>JOIN US </a>
                <a href='page2B.html'>FOOD LOSS </a>
                <a href='page3A.html'>SIMILARITIES </a>
                <a href='page3B.html'>FOOD LOSS RATIO </a>
                <a href=' '>NEED HELP?</a>
                <search-icon><img src="search-icon.png" alt="logo" width="25" height="25"></search-icon>
            </div>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
            <img src="logo.png" align='left'>
                <h1>GET TO KNOW US</h1>
                <h2>Website quote </h2>
            </div>
        """;

        // Add HTML for the page content
        html = html + """
            <div class="row">
                <div class="column">
                <h3>Our Purpose</h3>
                <img src="Food-Waste.webp" alt="Donation Box" class="center" style="width:400px;height:300px;">
                <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua.</p>
                </div>
                <div class="column">
                <h3>Our Personas</h3>
                <img src="402913_48a67215742f44179ca2f87adf37a116~mv2.jpg" alt="Community" class="center" style="width:400px;height:300px;">
                <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua. 
                    <a href="pagePersona.html"> Meet the Personas here!</a></p>
                </div>
                <div class="column">
                <h3>Our Members</h3>
                <img src="Alex-Makes-Meal-Food-Charity-Donations-Melbourne-Victoria+10.jpg" alt="Charity People" 
                class="center" style="width:400px;height:300px;">
                <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore 
                    et dolore magna aliqua.</p> 
                    
                    </div>
            """;

        // This example uses JDBC to lookup the countries
        JDBCConnection jdbc = new JDBCConnection();

        // Next we will ask this *class* for the Countries
        ArrayList<Country> countries = jdbc.getAllCountries();


        // Finish the List HTML
        html = html + "</ul>";


        // Close Content div
        html = html + "</div>";

        // Footer
        html = html + """
            <div class='footer'>
                <p>COSC2803 - Studio Project Starter Code (Apr24)</p>
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

}
