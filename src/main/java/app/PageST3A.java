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

public class PageST3A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Country Similarities</title>";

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
                <h1>FIND SIMILAR COUNTRIES BASED ON FOOD LOSS PERCENTAGE</h1>
                <h2>Identify locations with similar food loss/waste percentages.</h2>
            </div>
        """;

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Country> countryList = jdbc.getAllCountries();
        ArrayList<FoodLoss> years = jdbc.getAllYears();

        // Add Div for page Content
        html = html + """
                <div class="grid-container">
                    <div class="item1" style="width:550px">
                    <button onclick="location.reload()" class="filter-button-clear">Clear All</button>
                        <form action='/page3A.html' method='post'>
                            <p class="filter-menu"><span style="color: #D2042D">* </span>COUNTRY &#x25BC;</p>
                            <div class='form-group'>
                                <select id='country_drop' name='country_drop' class='filter-drop'>
                                <option> </option>""";

                                for (Country country: countryList) {
                                    html = html + "<option>" + country.getName() + "</option>";
                                }
                                
                                html = html + """

                                </select>
                            </div>
                            <p class="filter-menu"> YEAR &#x25BC;</p>
                                <div class='form-group'>
                                    <select id='year_drop' name='year_drop' class='filter-drop'>
                                    <option> </option>""";

                                    for (FoodLoss year: years) {
                                        html = html + "<option>" + year.getYear() + "</option>";
                                    }
                                    
                                    html = html + """
                                    </select>
                                </div>
                            <p class="filter-menu">LOSS MARGIN (%) &#x25BC;</p>
                            <div class='form-group'>
                                <select id='percent_drop' name='percent_drop' class='filter-drop'>
                                <option> </option>""";

                                for (int i = 0; i <= 100; ++i) {
                                    html = html + "<option>" + i + "</option>";
                                }
                                
                                html = html + """
                                </select>
                            </div>
                            <h3></h3>
                            <button class="filter-button" type="submit">Sort and Filter</button>
                        </form>
                    </div>
                    
                    <div class="item2">
                        <table style="width:100%"><tr><th>Rank</th><th>Country</th>
                        <th>Avg. Loss (%)</th><th>Similarity Score</th></tr>""";

                        String country = context.formParam("country_drop");
                        String year = context.formParam("year_drop");
                        String percent = context.formParam("percent_drop");

                        if (country == null && year == null && percent == null) {
                            html = html + "<h3>Please select filters from menu...</h3>";
                        } else {
                            html = html + "</tr>" + outputData(country, year, percent);
                        }
                    html = html + """
                    </div>
                </div>
                """;
        

        // Close Content div
        html = html + "</div>";

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

    public String outputData(String country, String year, String percent) {
        String html = "";
        int indexMax, rank = 0;
        double  percentMin = 0.0, percentMax = 100.0;
        FoodLoss temp;

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<FoodLoss> countryLoss = jdbc.getCountrySimilarity(country, year);

        if (!percent.isEmpty()) {
            percentMax = countryLoss.get(0).avg_loss + Double.parseDouble(percent);
            percentMin = countryLoss.get(0).avg_loss - Double.parseDouble(percent);
        }
        
        if (countryLoss.size() == 0 || countryLoss.get(0).avg_loss == 0 || countryLoss.get(0).country == null) {
            html = html + "<h3> No results match the chosen filters.</h3>";
            html = html + "<h3> Please try again... </h3>";
        } else {
            for (FoodLoss countryData : countryLoss) {
                if (countryData.avg_loss < countryLoss.get(0).avg_loss) {
                    countryData.setSimilarityScore(countryData.avg_loss / countryLoss.get(0).avg_loss);
                } else {
                    countryData.setSimilarityScore(countryLoss.get(0).avg_loss / countryData.avg_loss);
                } 
            }
            for (int i = 0; i < countryLoss.size() - 1; ++i) {
                indexMax = i;
                for (int j = i + 1; j < countryLoss.size(); ++j) {
                    if (countryLoss.get(j).getSimilarityScore() > countryLoss.get(indexMax).getSimilarityScore()) {
                      indexMax = j;
                    }
                }
                temp = countryLoss.get(i);
                countryLoss.set(i, countryLoss.get(indexMax));
                countryLoss.set(indexMax, temp);
            }
            
            for (FoodLoss countryData : countryLoss) {
                if (countryData.country != null && countryData.avg_loss <= percentMax && countryData.avg_loss >= percentMin) {
                    ++rank;
                    html = html + "<tr><td>" + rank + "</td><td>" + countryData.country + "</td><td>";
                    html = html + String.format("%.2f",countryData.avg_loss) + "</td><td>";
                    html = html + String.format("%.2f",countryData.similarityScore) + "</td></tr>";
                }
            }
        }
        
        html = html + "</ul>";

        return html;
    }

}