package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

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
               "<title>Sort by Food</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
            <div class='topnav'>
                <a href='/' class='logo'>FOODSEEKER</a>
                <div class='nav-container'>
                    <div class='nav-items'>
                        <a href='mission.html'>ABOUT US</a>
                        <div class="dropdown">
                            <button class="dropbtn">SORT BY &#x25BC</button>
                            <div class="dropdown-content">
                                <a href="page2A.html">BY COUNTRY</a>
                                <a href="page2B.html">BY FOOD GROUPS</a>
                            </div>
                        </div>
                        <div class="dropdown">
                            <button class="dropbtn">FIND SIMILARITIES &#x25BC</button>
                            <div class="dropdown-content">
                                <a href="page3A.html">SIMILAR COUNTRIES</a>
                                <a href="page3B.html">SIMILAR FOOD GROUPS</a>
                            </div>
                        </div>
                        <a href=''>NEED HELP?</a>
                    </div>
                </div>
                <div class='search-icon'>
                    <img src="search-icon.png" alt="logo" width="25" height="25">
                </div>
            </div>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
                <h1>SORT THE DATA BY FOOD GROUP/COMMODITY</h1>
                <h2>Search the database by food groups and commodities. Sort through the food loss data by selecting 
                specific commodities within the filter provided on the side.</h2>
            </div>
        """;
        
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<FoodLoss> commodities = jdbc.getOrderedCommodities();
        ArrayList<FoodLoss> years = jdbc.getAllYears();

        // Add Div for page Content
        html = html + """
                <div class="grid-container">
                    <div class="item1" style="width:550px">
                    <button onclick="location.reload()" class="filter-button-clear">Clear All</button>
                        <form action='/page2B.html' method='post'>
                            <p class="filter-menu"><span style="color: #D2042D">* </span>COMMODITY &#x25BC;</p>
                                <div class='form-group'>
                                    <select id='commodities_drop' name='commodities_drop' class='filter-drop'>
                                    <option> </option>""";

                                    for (FoodLoss commodity: commodities) {
                                        html = html + "<option>" + commodity.getCommodity() + "</option>";
                                    }
                                    
                                    html = html + """
                                    </select>
                                </div>
                            <p class="filter-menu"> YEAR &#x25BC;</p>
                                <div class='form-group'>
                                    <label for='year_drop1' class='filter-menu'> Start: </label>
                                    <select id='year_drop1' name='year_drop1' class='filter-drop'>
                                    <option> </option>""";

                                    for (FoodLoss year: years) {
                                        html = html + "<option>" + year.getYear() + "</option>";
                                    }
                                    
                                    html = html + """
                                    </select>
                                </div>
                                <div class='form-group'>
                                    <label for='year_drop2' class='filter-menu'> End: </label>
                                    <select id='year_drop2' name='year_drop2' class='filter-drop'>
                                    <option> </option>""";

                                    for (FoodLoss year: years) {
                                        html = html + "<option>" + year.getYear() + "</option>";
                                    }
                                    
                                    html = html + """
                                    </select>
                                </div>
                            <p class="filter-menu"> LOSS RANGE (%) &#x25BC;</p>
                                <div class='form-group'>
                                    <label for='percent_drop1' class='filter-menu'> Start: </label>
                                    <select id='percent_drop1' name='percent_drop1' class='filter-drop'>
                                    <option> </option>""";

                                    for (int i = 0; i <= 100; ++i) {
                                        html = html + "<option>" + i + "</option>";
                                    }
                                    
                                    html = html + """
                                    </select>
                                </div>
                                <div class='form-group'>
                                    <label for='percent_drop2' class='filter-menu'> End: </label>
                                    <select id='percent_drop2' name='percent_drop2' class='filter-drop'>
                                    <option> </option>""";

                                    for (int i = 0; i <= 100; ++i) {
                                        html = html + "<option>" + i + "</option>";
                                    }
                                    
                                    html = html + """
                                    </select>
                                    <div class="check-box">
                                        <input type='radio' id='sort_asc' name='sort' value='asc'> &#x2191; Sort loss by ascending<br> 
                                        <input type='radio' id='sort_desc' name='sort' value='desc'> &#x2193; Sort loss by descending
                                    </div>
                                </div>
                            <p class="filter-menu"> SHOW ACTIVITY / SUPPLY / LOSS &#x25BC;</p>
                                <div class='form-group'>
                                    <div class="check-box">
                                        <input type='checkbox' id='activity' name='activity' value='1'> Activity <br> 
                                        <input type='checkbox' id='supply_stage' name='supply_stage' value='1'> Supply Stage <br>
                                        <input type='checkbox' id='loss_cause' name='loss_cause' value='1'> Cause of Loss <br>
                                    </div>
                                </div>
                                <button class="filter-button" type="submit">Sort and Filter</button>
                        </form>
                    </div>
                    
                    <div class="item2">
                        <table style="width:100%"><tr><th>Country Name</th><th>Commodity</th><th>Year</th><th>Loss (%)</th>""";

                        String commodities_drop = context.formParam("commodities_drop");
                        String year_drop1 = context.formParam("year_drop1");
                        String year_drop2 = context.formParam("year_drop2");
                        String percent_drop1 = context.formParam("percent_drop1");
                        String percent_drop2 = context.formParam("percent_drop2");
                        String percentSort = context.formParam("sort");
                        String activity = context.formParam("activity");
                        String supply_stage = context.formParam("supply_stage");
                        String loss_cause = context.formParam("loss_cause");
                        

                        if (activity != null && activity.equals("1")) {
                            html = html + "<th>Activity</th>";
                        }
                        if (supply_stage != null && supply_stage.equals("1")) {
                            html = html + "<th>Supply Stage</th>";
                        }
                        if (loss_cause != null && loss_cause.equals("1")) {
                            html = html + "<th>Cause of Loss</th>";
                        }

                        if (commodities_drop == null && year_drop1 == null && percent_drop1 == null && percentSort == null && activity == null && supply_stage == null && loss_cause == null) {
                            html = html + "<h3>Please select filters from menu...</h3>";
                        } else {
                            html = html + "</tr>" + outputData(commodities_drop, year_drop1, year_drop2, percent_drop1, percent_drop2, percentSort, activity, supply_stage, loss_cause);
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

    public String outputData(String commodity, String year1, String year2, String percent1, String percent2, String percentSort, String activity, String supply_stage, String loss_cause) {
        String html = "";

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<FoodLoss> foodLoss = jdbc.getLossByFilter(commodity, year1, year2, percent1, percent2, percentSort);
        
        if (foodLoss.size() == 0) {
            html = html + "<h3> No results match the chosen filters.</h3>";
            html = html + "<h3> Please try again... </h3>";
        }
        for (FoodLoss foodData : foodLoss) {
            String activityStr = foodData.activity;
            String lossCauseString = foodData.cause_of_loss;
            String foodSupplyStage = foodData.food_supply_stage;

            if (activityStr != null && activityStr.length() >= 2 && activityStr.startsWith("\"") && activityStr.endsWith("\"")) {
                // Remove the first and last character (quotes)
                activityStr = activityStr.substring(1, activityStr.length() - 1);
            }
            if (lossCauseString != null && lossCauseString.length() >= 2 && lossCauseString.startsWith("\"") && lossCauseString.endsWith("\"")) {
                // Remove the first and last character (quotes)
                lossCauseString = lossCauseString.substring(1, lossCauseString.length() - 1);
            }
            if (activityStr.isEmpty()) {
                activityStr = "N/A";
            }
            if (foodSupplyStage.isEmpty()) {
                foodSupplyStage = "N/A";
            }
            if (lossCauseString.isEmpty()) {
                lossCauseString = "N/A";
            }
            
            html = html + "<tr><td>" + foodData.country + "</td><td>" + foodData.commodity + "</td><td>" + 
            foodData.year + "</td><td>" + foodData.loss_percentage + "</td>";
            
            if (activity != null && activity.equals("1")) {
                html = html + "<td>" + activityStr + "</td>";
            }
            if (supply_stage != null && supply_stage.equals("1")) {
                html = html + "<td>" + foodData.food_supply_stage + "</td>";
            }
            if (loss_cause != null && loss_cause.equals("1")) {
                html = html + "<td>" + lossCauseString + "</td>";
            }
            html = html + "</tr>";
        }
        html = html + "</ul>";

        return html;
    }
}

