import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SakilaDataManager {


    private DataSource dataSource;

    public SakilaDataManager(DataSource dataSource) {
        this.dataSource = dataSource;

    }
    public List<Actor> searchActors(String name) {
        List<Actor> actors = new ArrayList<>();

        String sql =
                "SELECT actor_id, first_name, last_name " +
                        "FROM actor " +
                        "WHERE first_name LIKE ? OR last_name LIKE ?" +
                        "ORDER BY last_name, first_name";

        try(
                Connection conn = dataSource.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
                )
        } {
        stmt.setString(1,name + "%");
        stmt.setString(2, name + "%");

    try(ResultSet rs = stmt.executeQuery()) {

    }
    }



}
