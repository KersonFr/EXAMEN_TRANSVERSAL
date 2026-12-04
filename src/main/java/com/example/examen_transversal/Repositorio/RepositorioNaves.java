package com.example.examen_transversal.Repositorio;

import com.example.examen_transversal.DataBase.ConexionDB;
import com.example.examen_transversal.Modelos.Aeronave;
import com.example.examen_transversal.Modelos.Avioneta;
import com.example.examen_transversal.Modelos.Dron;
import com.example.examen_transversal.Modelos.Helicoptero;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RepositorioNaves {

    public void agregarOperadorMASnave(String nombre, String rut, int fono, Aeronave navesita) throws SQLException {
        try (Connection conn = ConexionDB.conectar()) {
            conn.setAutoCommit(false);

            try {
                if (!existeOperador(conn, rut)) {
                    String sql = "insert into operador (rut, nombre, numero) values(?, ?, ?)";
                    try (PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setString(1, rut);
                        ps.setString(2, nombre);
                        ps.setInt(3, fono);
                        ps.executeUpdate();
                    }
                }

            if (navesita instanceof Avioneta) {
                Avioneta avions = (Avioneta) navesita;
                String sql2 = "insert into avioneta (matricula, fabricante, modelo, ano_fabricacion, horas_vuelo, estado, plazas, tipo_motor, rut_operador) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps2 = conn.prepareStatement(sql2)) {
                    ps2.setString(1, avions.getMatricula());
                    ps2.setString(2, avions.getFabricante());
                    ps2.setString(3, avions.getModelo());
                    ps2.setInt(4, avions.getAnoFabricacion());
                    ps2.setDouble(5, avions.getHorasVuelo());
                    ps2.setString(6, avions.getEstado());
                    ps2.setInt(7, avions.getPlazas());
                    ps2.setString(8, avions.getTipoMotor());
                    ps2.setString(9, rut);
                    ps2.executeUpdate();
                }

            } else if (navesita instanceof Helicoptero) {
                Helicoptero heli = (Helicoptero) navesita;
                String sql3 = "insert into helicoptero (matricula, fabricante, modelo, ano_fabricacion, horas_vuelo, estado, cantidad_aspas, tren_aterrizaje, rut_operador) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps3 = conn.prepareStatement(sql3)) {
                    ps3.setString(1, heli.getMatricula());
                    ps3.setString(2, heli.getFabricante());
                    ps3.setString(3, heli.getModelo());
                    ps3.setInt(4, heli.getAnoFabricacion());
                    ps3.setDouble(5, heli.getHorasVuelo());
                    ps3.setString(6, heli.getEstado());
                    ps3.setInt(7, heli.getCantidadAspas());
                    ps3.setString(8, heli.getTrenAterrizaje());
                    ps3.setString(9, rut);
                    ps3.executeUpdate();
                }

            } else if (navesita instanceof Dron) {
                Dron dron = (Dron) navesita;
                String sql4 = "insert into dron (matricula, fabricante, modelo, ano_fabricacion, horas_vuelo, estado, tiempo_vuelo, categoria, rut_operador) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps4 = conn.prepareStatement(sql4)) {
                    ps4.setString(1, dron.getMatricula());
                    ps4.setString(2, dron.getFabricante());
                    ps4.setString(3, dron.getModelo());
                    ps4.setInt(4, dron.getAnoFabricacion());
                    ps4.setDouble(5, dron.getHorasVuelo());
                    ps4.setString(6, dron.getEstado());
                    ps4.setInt(7, dron.getTiempoVuelo());
                    ps4.setString(8, dron.getCategoria());
                    ps4.setString(9, rut);
                    ps4.executeUpdate();
                }
            }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void editarNave(Aeronave navesita) throws SQLException {
        try (Connection conn = ConexionDB.conectar()) {
            if (navesita instanceof Avioneta) {
                Avioneta avions = (Avioneta) navesita;
                String sql = "update avioneta set fabricante=?, modelo=?, ano_fabricacion=?, horas_vuelo=?, estado=?, plazas=?, tipo_motor=? where matricula=?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, avions.getFabricante());
                    ps.setString(2, avions.getModelo());
                    ps.setInt(3, avions.getAnoFabricacion());
                    ps.setDouble(4, avions.getHorasVuelo());
                    ps.setString(5, avions.getEstado());
                    ps.setInt(6, avions.getPlazas());
                    ps.setString(7, avions.getTipoMotor());
                    ps.setString(8, avions.getMatricula());
                    ps.executeUpdate();
                }

            } else if (navesita instanceof Helicoptero) {
                Helicoptero heli = (Helicoptero) navesita;
                String sql = "update helicoptero set fabricante=?, modelo=?, ano_fabricacion=?, horas_vuelo=?, estado=?, cantidad_aspas=?, tren_aterrizaje=? where matricula=?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, heli.getFabricante());
                    ps.setString(2, heli.getModelo());
                    ps.setInt(3, heli.getAnoFabricacion());
                    ps.setDouble(4, heli.getHorasVuelo());
                    ps.setString(5, heli.getEstado());
                    ps.setInt(6, heli.getCantidadAspas());
                    ps.setString(7, heli.getTrenAterrizaje());
                    ps.setString(8, heli.getMatricula());
                    ps.executeUpdate();
                }
            } else if (navesita instanceof Dron) {
                Dron dron = (Dron) navesita;
                String sql = "update dron set fabricante=?, modelo=?, ano_fabricacion=?, horas_vuelo=?, estado=?, tiempo_vuelo=?, categoria=? where matricula=?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, dron.getFabricante());
                    ps.setString(2, dron.getModelo());
                    ps.setInt(3, dron.getAnoFabricacion());
                    ps.setDouble(4, dron.getHorasVuelo());
                    ps.setString(5, dron.getEstado());
                    ps.setInt(6, dron.getTiempoVuelo());
                    ps.setString(7, dron.getCategoria());
                    ps.setString(8, dron.getMatricula());
                    ps.executeUpdate();
                }
            }
        }
    }
    public void eliminarNave(Aeronave navesita) throws SQLException {
        try (Connection conn = ConexionDB.conectar()) {
            if (navesita instanceof Avioneta) {
                String sql = "delete from avioneta where matricula = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, navesita.getMatricula());
                    ps.executeUpdate();
                }

            } else if (navesita instanceof Helicoptero) {
                String sql = "delete from helicoptero where matricula = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, navesita.getMatricula());
                    ps.executeUpdate();
                }

            } else if (navesita instanceof Dron) {
                String sql = "delete from dron where matricula = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, navesita.getMatricula());
                    ps.executeUpdate();
                }
            }
        }
    }

    public List<Aeronave> listarNaves() throws SQLException {
        List<Aeronave> lista = new ArrayList<>();

        try (Connection conn = ConexionDB.conectar()) {
            String sql1 = "SELECT avioneta.*, operador.nombre FROM avioneta INNER JOIN operador ON avioneta.rut_operador = operador.rut";
            try (PreparedStatement ps = conn.prepareStatement(sql1);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Avioneta a = new Avioneta(
                            rs.getString("matricula"),
                            rs.getString("fabricante"),
                            rs.getString("modelo"),
                            rs.getInt("ano_fabricacion"),
                            rs.getDouble("horas_vuelo"),
                            rs.getString("estado"),
                            rs.getInt("plazas"),
                            rs.getString("tipo_motor")
                    );
                    a.setNombreDueno(rs.getString("nombre"));
                    lista.add(a);
                }
            }

            String sql2 = "SELECT helicoptero.*, operador.nombre FROM helicoptero INNER JOIN operador ON helicoptero.rut_operador = operador.rut";
            try (PreparedStatement ps = conn.prepareStatement(sql2);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Helicoptero h = new Helicoptero(
                            rs.getString("matricula"),
                            rs.getString("fabricante"),
                            rs.getString("modelo"),
                            rs.getInt("ano_fabricacion"),
                            rs.getDouble("horas_vuelo"),
                            rs.getString("estado"),
                            rs.getInt("cantidad_aspas"),
                            rs.getString("tren_aterrizaje")
                    );
                    h.setNombreDueno(rs.getString("nombre"));
                    lista.add(h);
                }
            }

            String sql3 = "SELECT dron.*, operador.nombre FROM dron INNER JOIN operador ON dron.rut_operador = operador.rut";
            try (PreparedStatement ps = conn.prepareStatement(sql3);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Dron d = new Dron(
                            rs.getString("matricula"),
                            rs.getString("fabricante"),
                            rs.getString("modelo"),
                            rs.getInt("ano_fabricacion"),
                            rs.getDouble("horas_vuelo"),
                            rs.getString("estado"),
                            rs.getInt("tiempo_vuelo"),
                            rs.getString("categoria")
                    );
                    d.setNombreDueno(rs.getString("nombre"));
                    lista.add(d);
                }
            }
        }
        return lista;
    }

    public boolean existeMatricula(String matricula) throws SQLException {
        String sql = "SELECT 1 FROM avioneta WHERE matricula = ? "
                     + "UNION SELECT 1 FROM helicoptero WHERE matricula = ? "
                     + "UNION SELECT 1 FROM dron WHERE matricula = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, matricula);
            ps.setString(2, matricula);
            ps.setString(3, matricula);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int contarEnHangar(String tabla) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + tabla + " WHERE estado <> 'Entregado'";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public int contarNavesActivas(String rut) throws SQLException {
        String sql = "SELECT (SELECT COUNT(*) FROM avioneta WHERE rut_operador = ? AND estado <> 'Entregado')"
                     + " + (SELECT COUNT(*) FROM helicoptero WHERE rut_operador = ? AND estado <> 'Entregado')"
                     + " + (SELECT COUNT(*) FROM dron WHERE rut_operador = ? AND estado <> 'Entregado')";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rut);
            ps.setString(2, rut);
            ps.setString(3, rut);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private boolean existeOperador(Connection conn, String rut) throws SQLException {
        String sql = "SELECT 1 FROM operador WHERE rut = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}