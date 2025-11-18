package ksiegozbior;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CRUD {

    public void addBook(String tytul, String autor, int rok) {
        String sql = "INSERT INTO ksiazki (tytul, autor, rok_wydania) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tytul);
            ps.setString(2, autor);
            ps.setInt(3, rok);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBook(int id) {
        String sql = "DELETE FROM ksiazki WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateBook(int id, String tytul, String autor, int rok) {
        String sql = "UPDATE ksiazki SET tytul = ?, autor = ?, rok_wydania = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tytul);
            ps.setString(2, autor);
            ps.setInt(3, rok);
            ps.setInt(4, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<String[]> getAllBooks() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT * FROM ksiazki";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new String[]{
                        rs.getString("id"),
                        rs.getString("tytul"),
                        rs.getString("autor"),
                        rs.getString("rok_wydania")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
