package app;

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
            <img src="logo.png" align='left'>
                <h1>GET TO KNOW US</h1>
            </div>
        """;

        // Add HTML for the page content
        html = html + """
            <div class="row">
                <div class="column">
                <h3>Our Purpose</h3>
                <img src="Food-Waste.webp" alt="Donation Box" class="center" style="width:400px;height:300px;">
                <p>The purpose of this website is to address the social challenge of food waste and loss and empower individuals with knowledge and provide 
                access to reliable information such as statistics of food wastage from <b>1966-2022</b>. We give users the ability to filter through which 
                information they need within our database, which gives them the ability to make informed decisions that will contribute to reduced 
                levels of food loss and waste. They will know which sources best produce specific products that they may require for their 
                businesses, therefore ensuring that the amount of food wasted in the process will be decreased.</p>
                </div>
                <div class="column">
                <h3>Our Personas</h3>
                <img src="402913_48a67215742f44179ca2f87adf37a116~mv2.jpg" alt="Community" class="center" style="width:400px;height:300px;">
                <p>We have decided to focus on three main personas:
                <ul>
                    <li>Emma Roberts</li>
                    <li>Serina Mae Wyn</li>
                    <li>Muhammad Ganteng</li>
                    <br>
                    <a href="pagePersona.html"> Meet the Personas here!</a>
                    </ul>
                    </p>
                </div>
                <div class="column">
                <h3>Our Members</h3>
                <img src="Alex-Makes-Meal-Food-Charity-Donations-Melbourne-Victoria+10.jpg" alt="Charity People" 
                class="center" style="width:400px;height:300px;">
                <p>Members of our team:</p> 
                <ul>
                    <li>Khanh Nguyen (s4090097)</li>
                    <li>Nicole Tabije (s4084215)</li>
                    <br>
                    <a href="pageTeamMember.html"> Meet the Team here!</a>
                    </ul>
                    </p>
                    </div>
            """;



        // Finish the List HTML
        html = html + "</ul>";


        // Close Content div
        html = html + "</div>";

        // Footer
        html = html + """
            <div class='footer'>
                <p>Team_123_COSC2803_Apr24 | Nicole Anne Tabije (s4084214) & Khanh Nguyen (s4090097)</p>
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

}
