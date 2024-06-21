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
        <div class = "background">
            <p class="opening-text">  In """ + " " + year + ", " + country +
            " had the highest loss rate in " + commodity + " at "  + lossPercentage + "%</p>" +
            "<p style='color: white; text-align: center; font-size: 22px; padding-bottom: 70px;'>" +
            "Search food waste/loss data from <b style='color:#50c878;'>1966</b> to <b style='color:#50c878;'>2022</b></p>";
            
            html = html + """
            <section class="info-section">
                <div class="info-grid">
                    <div><b style='color:#50c878;'><u>Countries</u></b><br>
                        <span style="color: black">Search and sort the database filtering by countries.</span></div>
                    <div><b style='color:#50c878;'><u>Food Groups</u></b><br>
                        <span style="color: black">Search and sort the database filtering by commodities.</span></div>
                    <div><b style='color:#50c878;'><u>Country Similarities</u></b><br>
                        <span style="color: black">Identify locations with similar food loss and waste.</span></div>  
                    <div><b style='color:#50c878;'><u>Food Similarities</u></b><br>
                    <span style="color: black">Identify foods that have similar rates of food loss/waste.</span></div>
                </div>
            </section>
        </div>""";

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";


        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }
}
