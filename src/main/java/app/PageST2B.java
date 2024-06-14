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

public class PageST2B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2B.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 2.2</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
            <div class='topnav'>
                <a href='/' class='logo'>RMIT UNIVERSITY</a>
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
                <h1>SEARCH THE DATA</h1>
                <h2><li>Search the database with the option filters</li></h2>
            </div>
        """;
        
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<FoodLoss> commodities = jdbc.getAllCommodities();

        // Add Div for page Content
        html = html + """
                <div class="grid-container">
                    <form action='/page2B.html' method='post'>
                        <div class="item1" style="width:100%">
                            <button class="filter-button" type="submit">Sort and Filter</button>
                            <p class="filter-menu"> COMMODITY </p>
                                <div class='form-group'>
                                    <select id='commodities_drop' name='commodities_drop'>
                                    <option> </option>""";

                                    for (FoodLoss commodity: commodities) {
                                        html = html + "<option>" + commodity.getcommodity() + "</option>";
                                    }
                                    
                            html = html + """
                                    </select>
                                </div>
                            <p class="filter-menu"> YEAR </p>
                            <p class="filter-menu"> LOSS (%) </p>
                            <p class="filter-menu"> ACTIVITY </p>
                            <button class="filter-button">Clear All</button>
                        </div>
                    </form>
                    <div class="item2">
                        <table style="width:100%"><tr><th>Country Name</th><th>Commodity</th><th>Year</th><th>Loss (%)</th><th>Activity</th></tr>""";

                        String commodities_drop = context.formParam("commodities_drop");
                        // String commodities_drop = context.queryParam("commodities_drop");
                        if (commodities_drop == null) {
                            // If NULL, nothing to show, therefore we make some "no results" HTML
                            html = html + "<h2><i>No Results to show for filters...</i></h2>";
                        } else {
                            // If NOT NULL, then lookup the movie by type!
                            html = html + outputCommodity(commodities_drop);
                        }
                        
                    html = html + """
                    </div>
                </div>
                """;
        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        
        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

    public String outputCommodity(String commodity) {
        String html = "";

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<FoodLoss> foodLoss = jdbc.getLossByCommodity(commodity);

        for (FoodLoss foodData : foodLoss) {
            String activity = foodData.activity;
            if (activity != null && activity.length() >= 2 && activity.startsWith("\"") && activity.endsWith("\"")) {
                // Remove the first and last character (quotes)
                activity = activity.substring(1, activity.length() - 1);
            }
            html = html + "</td><td>" + foodData.country + "</td><td>" + foodData.commodity + "</td><td>" + 
            foodData.year + "</td><td>" + foodData.loss_percentage + "</td><td>" + activity + "</td></tr>";
        }
        html = html + "</ul>";

        return html;
    }

}
