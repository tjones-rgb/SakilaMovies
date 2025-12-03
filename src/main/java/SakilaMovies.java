import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SakilaMovies {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter MySql Username: ");
        String username = scanner.nextLine();

        System.out.println("Enter MySQL password:");
        String password = scanner.nextLine();

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        System.out.println("Enter na actor last name: ");
        String lastName = scanner.nextLine();

       searchActorByLastName(dataSource, lastName);

        System.out.println("\nEnter the FIRST name of the actor: ");
        String first = scanner.nextLine();

        System.out.println("Enter the LAST name of the actor: ");
        String last = scanner.nextLine();

        listMoviesByActorName(dataSource,first,last);

    }
        public static void searchActorByLastName(DataSource ds,String lastName) {
        String sql =
                "SELECT actor_id, first_name, last_name " +
                        "FROM actor " +
                        "WHERE last_name = ?";

        try(
                Connection comm = ds.getConnection();
                PreparedStatement stmt = comm.prepareStatement(sql))
        {
            stmt.setString(1, lastName);

            try (ResultSet results = stmt.executeQuery()) {
                if(!results.next()){

                    System.out.println("\nNo actors found with last name: ");
                    return;

                }
                System.out.println("\nActors found:\n");

                do {
                    System.out.printf("ID: %d | %s %s\n",
                            results.getInt("actor_id"),
                    results.getString("first_name"),
                    results.getString("last_name"));
                }while(results.next());

            }
        }catch(SQLException e) {
            e.printStackTrace();
        }
    }
    public static void listMoviesByActorName(DataSource ds,String first, String last){
        String sql =
                "SELECT film.title, film.release_year " +
                        "FROM film " +
                        "JOIN film_actor ON film.film_id = film_actor.film_id " +
                        "JOIN actor ON film_actor.actor_id = actor.actor_id " +
                        "WHERE actor.first_name = ? AND actor.last_name = ? " +
                        "ORDER BY file.release_year DESC";
        try (
                Connection conn = ds.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)

        ) {
            stmt.setString(1, first);
            stmt.setString(2, last);

            try(ResultSet results = stmt.executeQuery()) {
                if(!results.next()) {
                    System.out.println("\nNo movies found for that actor.");
                    return;

                }
                System.out.println("\nMovies for " + first + " " + last + ";\n");

                do{
                    System.out.printf("%s (%d)\n",
                    results.getString("title"),
                    results.getInt("release_year"));
                }while (results.next());
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }



}
