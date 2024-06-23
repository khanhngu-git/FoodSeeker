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

public class PagePersona implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/pagePersona.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Personas</title>";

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
                <h1>Our Personas</h1>
            </div>
        """;

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Personas> personaList = jdbc.getPersonas();
        ArrayList<String> personaImages = jdbc.getPersonaImage();

        System.out.println(personaImages);

        html = html + """
                <h1 style="padding-left:60px;">Meet our Personas!</h1>
        """;

        html = html + """
                <div class="grid-container">
                    <div class="item1">
                    <div style="overflow-x:auto;">
                    <table style="width:100%; text-align: center; table-layout: fixed;">
                        <tr><th>Persona Unique IDs</th><th>Persona Names</th><th>Persona Age</th><th>Persona Occupation</th></tr>
                    """;

                    for (Personas personaData : personaList) {
                        html = html + "<tr><td>" + personaData.getPersonaID() + "</td><td>" + personaData.getPersonaName() + "</td><td>" + personaData.getAge() + "</td><td>" + personaData.getOccupation() + "</td></tr>";
                    }
         html = html + """
                                </table>
                            </div>
                        </div>
                    </div>
                 """;         

        html = html + """
        <div class="persona">
            <div>
            <h2>Persona One: Emma Roberts</h2>""";

            html = html + "<img src='" + personaImages.get(0) + "'>";
            
            html = html + """
            <h3>Background:</h3>
                <ul> 
                <li>Raised in Rural Canada.</li>
                <li>Worked with her father in a family-owned cattle farm.</li>
                <li>Recently moved to Australia to extend her connections with food businesses.</li>
                </ul>
            <h3>Attributes:</h3>
                <ul>
                <li>27 years old.</li>
                <li>Single living in a 1-bedroom apartment complex.</li>
                <li>Currently working as an environmental sustainability analyst.</li>
                </ul>
            <h3>Needs:</h3>
                <ul>
                <li>A web-application that displays statistics world-wide regarding food loss/waste.</li>
                <li>Filtering functions for different years and countries.</li>
                <li>Ability to add her own food loss and waste data.</li>
                </ul>
            <h3>Goals:</h3>
                <ul>
                <li>Minimise green-house gas emissions through reaching out to food businesses regarding food loss and waste.</li>
                <li>Increase network with big brand food companies.</li>
                <li>Collect information from different food suppliers to add to an online database.</li>
                </ul>
            <h3>Skills:</h3>
                <ul>
                <li>Excellent communication and networking.</li>
                <li>Proficient knowledge in technology-based applications.</li>
                <li>Very determined and focus oriented.</li>
                </ul>
            </div>
            <div>
            <h2>Persona Two: Serina Mae Wyn</h2>""";

            html = html + "<img src='" + personaImages.get(1) + "'>";
            
            html = html + """
            <h3>Background:</h3>
                <ul> 
                <li>Born in Manila, Philippines</li>
                <li>Moved to Australia when she was 10 years old.</li>
                <li>Middle child of 5</li>
                </ul>
            <h3>Attributes:</h3>
                <ul>
                <li>22 years old</li>
                <li>Second year student at University of Melbourne</li>
                <li>Studying in Bachelor of Psychology</li>
                <li>Works part-time as a newly promoted manager in a restaurant</li>
                <li>Lives in an apartment complex</li>
                </ul>
            <h3>Needs:</h3>
                <ul>
                <li>To be able to access a list of information of different kinds of foods and their sources and their food waste levels.</li>
                <li>Minimise the amount of food that is being wasted due to being unsold and take into consideration which food is in more demand.</li>
                </ul>
            <h3>Goals:</h3>
                <ul>
                <li>To reduce the amount of food wasted due to not being used in the restaurant and prioritise in ordering 
                    the right foods from better sources.</li>
                </ul>
            <h3>Skills:</h3>
                <ul>
                <li>Quite adept at technology and can navigate through websites and apps.</li>
                <li>Physically active and likes to go on a run every day.</li>
                <li>Likes to socialise and go out to eat with friends weekly.</li>
                <li>Doesn't have much knowledge about how certain foods should be stored to reduce spoilage.</li>
                </ul>
            <div>
            <div>
            <h2>Persona Three: Muhammad Ganteng</h2>""";
            
            html = html + "<img src='" + personaImages.get(2) + "'>";
            
            html = html + """
            <h3>Background:</h3>
                <ul> 
                <li>Born in Jakarta, Indonesia</li>
                <li>Recently moved to Australia</li>
                <li>Only child of his family, no siblings</li>
                </ul>
            <h3>Attributes:</h3>
                <ul>
                <li>28 years old</li>
                <li>On a worker's visa</li>
                <li>Lives alone in an apartment in the city close to his workplace</li>
                <li>Works as a full-time policy manager in an international food trading company.</li>
                </ul>
            <h3>Needs:</h3>
                <ul>
                <li>Requires an online platform that provides unbiased statistics regarding food loss/waste to ensure that his decision/policy making is well informed.</li>
                <li>A web application that displays food loss/waste data from countries world-wide.</li>
                </ul>
            <h3>Goals:</h3>
                <ul>
                <li>To increase his company's profits by filtering through which countries provide the best traded goods.</li>
                </ul>
            <h3>Skills:</h3>
                <ul>
                <li>Proficient in English and knows how to navigate technology and websites.</li>
                <li>Enjoys having a night out at the end of a work week.</li>
                <li>Socially plays soccer with some work mates on the weekends.</li>
                </ul>
            <div>
        </div>
            """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

}