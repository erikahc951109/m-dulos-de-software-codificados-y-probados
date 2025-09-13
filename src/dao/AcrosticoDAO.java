package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Acrostico;

public class AcrosticoDAO {
    private final String URL = "jdbc:mysql://localhost:3306/pluma_libre";
    private final String USER = "root";
    private final String PASSWORD = ""; // XAMPP default

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void insertar(Acrostico acr) {
        String sql = "INSERT INTO acrosticos(id_usuario, palabra_base, contenido) VALUES (?, ?, ?)";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, acr.getIdUsuario());
            ps.setString(2, acr.getPalabraBase());
            ps.setString(3, acr.getContenido());
            ps.executeUpdate();
            System.out.println("Acróstico insertado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Acrostico> listar() {
        List<Acrostico> lista = new ArrayList<>();
        String sql = "SELECT * FROM acrosticos";
        try (Connection conn = conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Acrostico(
                        rs.getInt("id"),
                        rs.getInt("id_usuario"),
                        rs.getString("palabra_base"),
                        rs.getString("contenido")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void actualizar(Acrostico acr) {
        String sql = "UPDATE acrosticos SET id_usuario=?, palabra_base=?, contenido=? WHERE id=?";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, acr.getIdUsuario());
            ps.setString(2, acr.getPalabraBase());
            ps.setString(3, acr.getContenido());
            ps.setInt(4, acr.getId());
            ps.executeUpdate();
            System.out.println("Acróstico actualizado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM acrosticos WHERE id=?";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Acróstico eliminado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
