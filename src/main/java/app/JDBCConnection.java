package app;

import java.util.ArrayList;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Class for Managing the JDBC Connection to a SQLLite Database.
 * Allows SQL queries to be used with the SQLLite Databse in Java.
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 */

public class JDBCConnection {

    // Name of database file (contained in database folder)
    public static final String DATABASE = "jdbc:sqlite:database/foodloss.db";

    /**
     * This creates a JDBC Object so we can keep talking to the database
     */
    public JDBCConnection() {
        System.out.println("Created JDBC Connection Object");
    }

    /**
     * Get all of the Countries in the database.
     * @return
     *    Returns an ArrayList of Country objects
     */
    public ArrayList<Country> getAllCountries() {
        // Create the ArrayList of Country objects to return
        ArrayList<Country> countries = new ArrayList<Country>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM Country ORDER BY countryName ASC";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String m49Code     = results.getString("m49code");
                String name  = results.getString("countryName");

                // Create a Country Object
                Country country = new Country(m49Code, name);

                // Add the Country object to the array
                countries.add(country);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the countries
        return countries;
    }

    public ArrayList<FoodLoss> getHighestPercent() {
        ArrayList<FoodLoss> foodLoss = new ArrayList<FoodLoss>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query =  "SELECT countryName, year, loss_percentage, commodity FROM FoodLoss ORDER BY loss_percentage DESC;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);
            
            FoodLoss food = new FoodLoss();
            food.country = results.getString("countryName");
            food.year = results.getString("year");
            food.loss_percentage = results.getString("loss_percentage");
            food.commodity = results.getString("commodity");
            foodLoss.add(food);

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return foodLoss;
    }

    public ArrayList<FoodLoss> getFullDatabase() {
        ArrayList<FoodLoss> foodLoss = new ArrayList<FoodLoss>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query =  "SELECT * FROM FoodLoss;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);
            
            while (results.next()) {
                FoodLoss food = new FoodLoss();
                food.m49Code = results.getString("m49Code");
                food.country = results.getString("countryName");
                food.cpc_code = results.getString("cpc_code");
                food.commodity = results.getString("commodity");
                food.year = results.getString("year");
                food.loss_percentage = results.getString("loss_percentage");
                food.activity = results.getString("activity");
                foodLoss.add(food);
            }
            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return foodLoss;
    }

    public ArrayList<FoodLoss> getOrderedCommodities() {
        ArrayList<FoodLoss> allCommodities = new ArrayList<FoodLoss>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query =  "SELECT DISTINCT commodity FROM FoodLoss ORDER BY commodity ASC;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);
            
            while (results.next()) {
                FoodLoss food = new FoodLoss();
                food.commodity = results.getString("commodity");
                allCommodities.add(food);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return allCommodities;
    }

    public ArrayList<FoodLoss> getAllYears() {
        ArrayList<FoodLoss> allYears = new ArrayList<FoodLoss>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query =  "SELECT * FROM Date WHERE year <= 2022;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);
            
            while (results.next()) {
                FoodLoss food = new FoodLoss();
                food.year = results.getString("year");
                allYears.add(food);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return allYears;
    }

    public ArrayList<FoodLoss> getAllActivities() {
        ArrayList<FoodLoss> allActivities = new ArrayList<FoodLoss>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query =  "SELECT DISTINCT activity FROM FoodLoss ORDER BY activity ASC;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);
            
            while (results.next()) {
                FoodLoss food = new FoodLoss();
                food.activity = results.getString("activity");
                allActivities.add(food);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return allActivities;
    }

    public ArrayList<Students> getTeamMembers() {
        // Create the ArrayList of Country objects to return
        ArrayList<Students> teamList = new ArrayList<Students>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM Students";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String studentName     = results.getString("studentName");
                String studentNo  = results.getString("studentNo");

                // Create a Country Object
                Students teamMember = new Students(studentName, studentNo);

                // Add the Country object to the array
                teamList.add(teamMember);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the countries
        return teamList;
    }

    public ArrayList<Personas> getPersonas() {
        // Create the ArrayList of Country objects to return
        ArrayList<Personas> personaList = new ArrayList<Personas>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM Personas NATURAL JOIN PersonaAttributes;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                int personaID     = results.getInt("personaID");
                String name  = results.getString("Name");
                int age     = results.getInt("Age");
                String occupation  = results.getString("Occupation");

                // Create a Country Object
                Personas persona = new Personas(personaID, name, age, occupation);

                // Add the Country object to the array
                personaList.add(persona);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the countries
        return personaList;
    }

    public ArrayList<String> getPersonaImage() {
        // Create the ArrayList of personaImage objects to return
        ArrayList<String> personaImage = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT Image FROM PersonaAttributes;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String imageURL = results.getString("Image");
                personaImage.add(imageURL);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the images
        return personaImage;
    }

    public ArrayList<FoodLoss> getLossByFilter(String commodity, String year1, String year2, String percent1, String percent2, String percentSort) {
        ArrayList<FoodLoss> foodLoss = new ArrayList<FoodLoss>();
        ArrayList<String> queries = new ArrayList<String>();
        
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "";
            if (!commodity.equals("")) {
                query = "SELECT * FROM FoodLoss WHERE commodity = '" + commodity + "'";
                queries.add(query);
            }
            if (!year1.equals("") && !year2.equals("")) {
                query = "SELECT * FROM FoodLoss WHERE year >= " + year1 + " AND year <= " + year2;
                queries.add(query);
            }
            if (!percent1.equals("") && !percent2.equals("")) {
                query = "SELECT * FROM FoodLoss WHERE loss_percentage >= " + percent1 + " AND loss_percentage <= " + percent2;
                queries.add(query);
            }
            if(commodity.equals("") && year1.equals("") && year2.equals("") && percent1.equals("") && percent2.equals("")) {
                query = "SELECT * FROM FoodLoss";
                queries.add(query);
            }

            String intersectQuery = "";
            for (int i = 0; i < queries.size(); ++i) {
                if (i == queries.size() - 1) {
                    intersectQuery += queries.get(i);
                    if (percentSort != null) {
                        if (percentSort.equals("asc")) {
                            intersectQuery += " ORDER BY loss_percentage ASC";
                        }
                        if (percentSort.equals("desc")) {
                            intersectQuery += " ORDER BY loss_percentage DESC";
                        }
                    }
                    intersectQuery += ";";
                }
                intersectQuery += queries.get(i) + " INTERSECT ";
            }

            // Get Result
            ResultSet results = statement.executeQuery(intersectQuery);
            
            while (results.next()) {
                FoodLoss food = new FoodLoss();
                food.country = results.getString("countryName");
                food.commodity = results.getString("commodity");
                food.year = results.getString("year");
                food.loss_percentage = results.getString("loss_percentage");
                food.activity = results.getString("activity");
                food.food_supply_stage = results.getString("food_supply_stage");
                food.cause_of_loss = results.getString("cause_of_loss");
                foodLoss.add(food);
            }
            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return foodLoss;
    }

    public ArrayList<FoodLoss> getLossByCountryFilter(String country, String year1, String year2, String percent1, String percent2, String percentSort) {
        ArrayList<FoodLoss> foodLoss = new ArrayList<FoodLoss>();
        ArrayList<String> queries = new ArrayList<String>();
        
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "";
            if (!country.equals("")) {
                query = "SELECT * FROM FoodLoss WHERE countryName = '" + country + "'";
                queries.add(query);
            }
            if (!year1.equals("") && !year2.equals("")) {
                query = "SELECT * FROM FoodLoss WHERE year >= " + year1 + " AND year <= " + year2;
                queries.add(query);
            }
            if (!percent1.equals("") && !percent2.equals("")) {
                query = "SELECT * FROM FoodLoss WHERE loss_percentage >= " + percent1 + " AND loss_percentage <= " + percent2;
                queries.add(query);
            }
            if(country.equals("") && year1.equals("") && year2.equals("") && percent1.equals("") && percent2.equals("")) {
                query = "SELECT * FROM FoodLoss";
                queries.add(query);
            }

            String intersectQuery = "";
            for (int i = 0; i < queries.size(); ++i) {
                if (i == queries.size() - 1) {
                    intersectQuery += queries.get(i);
                    if (percentSort != null) {
                        if (percentSort.equals("asc")) {
                            intersectQuery += " ORDER BY loss_percentage ASC";
                        }
                        if (percentSort.equals("desc")) {
                            intersectQuery += " ORDER BY loss_percentage DESC";
                        }
                    }
                    intersectQuery += ";";
                }
                intersectQuery += queries.get(i) + " INTERSECT ";
            }

            // Get Result
            ResultSet results = statement.executeQuery(intersectQuery);
            
            while (results.next()) {
                FoodLoss food = new FoodLoss();
                food.country = results.getString("countryName");
                food.commodity = results.getString("commodity");
                food.year = results.getString("year");
                food.loss_percentage = results.getString("loss_percentage");
                food.activity = results.getString("activity");
                food.food_supply_stage = results.getString("food_supply_stage");
                food.cause_of_loss = results.getString("cause_of_loss");
                foodLoss.add(food);
            }
            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return foodLoss;
    }

    public ArrayList<FoodLoss> getFoodSimilarity(String commodity, String year) {
        ArrayList<FoodLoss> foodLoss = new ArrayList<FoodLoss>();
        ArrayList<FoodLoss> commodities = getOrderedCommodities();
        ArrayList<String> queries = new ArrayList<String>();
        
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "";
            if (!commodity.equals("") && year.equals("")) {
                query = "SELECT commodity, AVG(loss_percentage) FROM FoodLoss WHERE commodity = '" + commodity + "'";
                queries.add(query);
            }
            else if (!commodity.equals("") && !year.equals("")) {
                query = "SELECT commodity, year, AVG(loss_percentage) FROM FoodLoss WHERE commodity = '" + commodity + "' AND year = " + year;
                queries.add(query);
            }
            
            for (FoodLoss allCommodities : commodities) {
                if (!commodity.equals("") && year.equals("") && !allCommodities.getCommodity().equals(commodity)) {
                    query = "SELECT commodity, AVG(loss_percentage) FROM FoodLoss WHERE commodity = '" + allCommodities.getCommodity() + "'";
                    queries.add(query);
                }
                else if (!commodity.equals("") && !year.equals("") && !allCommodities.getCommodity().equals(commodity)) {
                        query = "SELECT commodity, year, AVG(loss_percentage) FROM FoodLoss WHERE commodity = '" + allCommodities.getCommodity() + "' AND year = " + year;
                    queries.add(query);
                }
            }

            String unionQuery = "";

            for (int i = 0; i < queries.size(); ++i) {
                if (i == queries.size() - 1) {
                    unionQuery += queries.get(i) + ";";
                } else {
                    unionQuery += queries.get(i) + " UNION ALL ";
                }
            }
            
            // Get Result
            ResultSet results = statement.executeQuery(unionQuery);
            
            while (results.next()) {
                FoodLoss food = new FoodLoss();
                food.commodity = results.getString("commodity");
                if (!year.equals("")) {
                    food.year = results.getString("year");
                }
                food.avg_loss = results.getDouble("AVG(loss_percentage)");
                foodLoss.add(food);
            }
            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return foodLoss;
    }

    public ArrayList<FoodLoss> getCountrySimilarity(String country, String year) {
        ArrayList<FoodLoss> foodLoss = new ArrayList<FoodLoss>();
        ArrayList<Country> countries = getAllCountries();
        ArrayList<String> queries = new ArrayList<String>();
        
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "";
            if (!country.equals("") && year.equals("")) {
                query = "SELECT countryname, AVG(loss_percentage) FROM FoodLoss WHERE countryname = \"" + country + "\"";
                queries.add(query);
            }
            else if (!country.equals("") && !year.equals("")) {
                query = "SELECT countryname, year, AVG(loss_percentage) FROM FoodLoss WHERE countryname = '" + country + "' AND year = " + year;
                queries.add(query);
            }
            
            for (Country allCountries : countries) {
                if (!country.equals("") && year.equals("") && !allCountries.getName().equals(country)) {
                    query = "SELECT countryname, AVG(loss_percentage) FROM FoodLoss WHERE countryname = \"" + allCountries.getName() + "\"";
                    queries.add(query);
                }
                else if (!country.equals("") && !year.equals("") && !allCountries.getName().equals(country)) {
                    query = "SELECT countryname, year, AVG(loss_percentage) FROM FoodLoss WHERE countryname = \"" + allCountries.getName() + "\" AND year = " + year;
                    queries.add(query);
                }
            }

            String unionQuery = "";

            for (int i = 0; i < queries.size(); ++i) {
                if (i == queries.size() - 1) {
                    unionQuery += queries.get(i) + ";";
                } else {
                    unionQuery += queries.get(i) + " UNION ALL ";
                }
            }

            // Get Result
            ResultSet results = statement.executeQuery(unionQuery);
            
            while (results.next()) {
                FoodLoss food = new FoodLoss();
                food.country = results.getString("countryname");
                if (!year.equals("")) {
                    food.year = results.getString("year");
                }
                food.avg_loss = results.getDouble("AVG(loss_percentage)");
                foodLoss.add(food);
            }
            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return foodLoss;
    }

}
