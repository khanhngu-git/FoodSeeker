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

public class PageTeamMembers implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/pageTeamMember.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Team Members</title>";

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
                <h1>Project Team 123 Members</h1>
            </div>
        """;

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Students> studentList = jdbc.getTeamMembers();

        html = html + """
                <div class="grid-container">
                    <div class="item1">
                    <table style="width:200%"><tr><th>Student Names</th><th>Student Numbers</th>
                    """;

                    for (Students studentData : studentList) {
                        html = html + "<tr><td>" + studentData.getStudentName() + "</td><td>" + studentData.getStudentNo() + "</td></tr>";
                    }
                    html = html + """
                        </table>
                    </div>
                </div>
            </div>
         """;  

       html = html + """
        <div class="team">
            <h2>Member One: Khanh Nguyen</h2>
            <h3>About:</h3>
                <ul> 
                <li>Student Number: s4090097 </li>
                <li>Studying Software Engineering at RMIT Univerity</li>
                </ul>
            
            <h2>Member Two: Nicole Tabije</h2>
            <h3>About:</h3>
                <ul> 
                <li>Student Number: s4084215 </li>
                <li>Studying Software Engineering at RMIT Univerity</li>
                </ul>
            
                </div>
            </div>
                """;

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