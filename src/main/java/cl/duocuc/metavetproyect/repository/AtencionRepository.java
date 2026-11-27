package cl.duocuc.metavetproyect.repository;

import cl.duocuc.metavetproyect.conexion.ConexionBD;
import cl.duocuc.metavetproyect.modelo.AtencionExamen;
import cl.duocuc.metavetproyect.modelo.AtencionPeluqueria;
import cl.duocuc.metavetproyect.modelo.AtencionVeterinaria;
import cl.duocuc.metavetproyect.modelo.Tutor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AtencionRepository {

    public void guardar(AtencionVeterinaria atencion) throws SQLException {
        String sql = "INSERT INTO atencion (tipo, codigo, nombre_mascota, peso_mascota, " +
                "rut_tutor, nombre_tutor, telefono_tutor, tipo_examen, urgente, incluye_corte_unas, costo_final) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, atencion.getTipo());
            ps.setString(2, atencion.getCodigo());
            ps.setString(3, atencion.getNombreMascota());
            ps.setDouble(4, atencion.getPesoMascota());
            ps.setString(5, atencion.getTutor().getRut());
            ps.setString(6, atencion.getTutor().getNombreCompleto());
            ps.setString(7, atencion.getTutor().getTelefono());

            if (atencion instanceof AtencionExamen) {
                AtencionExamen examen = (AtencionExamen) atencion;
                ps.setString(8, examen.getTipoExamen());
                ps.setBoolean(9, examen.isUrgente());
                ps.setBoolean(10, false);
            } else if (atencion instanceof AtencionPeluqueria) {
                AtencionPeluqueria peluqueria = (AtencionPeluqueria) atencion;
                ps.setString(8, null);
                ps.setBoolean(9, false);
                ps.setBoolean(10, peluqueria.isIncluyeCorteUnas());
            }

            ps.setDouble(11, atencion.calcularCostoFinal());
            ps.executeUpdate();
        }
    }

    public List<AtencionVeterinaria> listar() throws SQLException {
        List<AtencionVeterinaria> lista = new ArrayList<>();
        String sql = "SELECT * FROM atencion ORDER BY id DESC";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String tipo = rs.getString("tipo");
                String codigo = rs.getString("codigo");
                String nombreMascota = rs.getString("nombre_mascota");
                double pesoMascota = rs.getDouble("peso_mascota");

                Tutor tutor = new Tutor(
                        rs.getString("rut_tutor"),
                        rs.getString("nombre_tutor"),
                        rs.getString("telefono_tutor")
                );

                if (AtencionExamen.TIPO.equals(tipo)) {
                    String tipoExamen = rs.getString("tipo_examen");
                    boolean urgente = rs.getBoolean("urgente");
                    lista.add(new AtencionExamen(id, codigo, nombreMascota, pesoMascota, tutor, tipoExamen, urgente));
                } else if (AtencionPeluqueria.TIPO.equals(tipo)) {
                    boolean incluyeCorteUnas = rs.getBoolean("incluye_corte_unas");
                    lista.add(new AtencionPeluqueria(id, codigo, nombreMascota, pesoMascota, tutor, incluyeCorteUnas));
                }
            }
        }
        return lista;
    }

    public boolean eliminarPorId(int id) throws SQLException {
        String sql = "DELETE FROM atencion WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}