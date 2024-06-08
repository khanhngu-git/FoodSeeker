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

public class PageIndex implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Header information
        html = html + "<head>" + 
               "<title>Landing Page</title>";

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
                <a href='page2A.html'>JOIN US</a>
                <a href='page2B.html'>FOOD LOSS</a>
                <a href='page3A.html'>SIMILARITIES</a>
                <a href='page3B.html'>FOOD LOSS RATIO</a>
                <a href=' '>NEED HELP?</a>
                <a><img src="search-icon.png" alt="logo" width="25" height="25"></a>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";
        
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<FoodLoss> food = jdbc.getHighestPercent();
        String country = "";
        String year = "";
        String lossPercentage = "";
        String commodity = "";


        for (FoodLoss foodData : food) {
            country = foodData.country;
            year = foodData.year;
            lossPercentage = foodData.loss_percentage;
            commodity = foodData.commodity;
        }
        // Add HTML for the page content
        
        html = html + """
            <p class="opening-text">  In """ + " " + year + ", " + country +
             " had the highest loss rate in " + commodity + " at " + lossPercentage + "%</p>";

        html = html + "<div class='search-container'>";

        html = html + """
            <form action="/search" method="GET">
                <input type="search" name="query" placeholder="Search (Country, Year, Commodity)...">
            </form>
                """;
        
        html = html + "</div>";
        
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
