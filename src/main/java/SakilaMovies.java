import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
        String lastName = scanner.nextLine():

     //  searchActorsByLastName(dataSource, lastName);

        System.out.println("\nEnter the FIRST name of the actor: ");
        String first = scanner.nextLine();

        System.out.println("Enter the LAST name of the actor: ");
        String last = scanner.nextLine();

     //   listMoviesByActorName(dataSource,first,last);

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
                    System.out.println("ID: %d | %s %s\n",
                            results.getInt("actor_id"));
                }

            }
        }


        }



}
