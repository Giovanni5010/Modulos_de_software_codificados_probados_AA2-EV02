package com.seguridadtech.usuarios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class UsuarioDAO {
    private final Conexion conexion = new Conexion();

    public void insertar(Usuario usuario) {
        String sql = "INSERT INTO usuarios(usuario_login, numero_documento, nombre_completo, id_rol, correo) VALUES (?,?,?,?,?)";
        Connection con = null;
        try {
            con = conexion.conectar();
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, usuario.getUsuarioLogin());
                ps.setString(2, usuario.getNumeroDocumento());
                ps.setString(3, usuario.getNombreCompleto());
                ps.setInt(4, usuario.getIdRol());
                ps.setString(5, usuario.getCorreo());
                ps.executeUpdate();
                System.out.println("[" + new Date() + "] ✓ Usuario insertado.");
            }
        } catch (SQLException e) {
            System.err.println("[" + new Date() + "] ✗ Error insertar: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarConexion(con);
        }
    }

    public ArrayList<Usuario> listar() {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        Connection con = null;
        try {
            con = conexion.conectar();
            System.out.println("[" + new Date() + "] ✓ Conexión OK en listar()");
            
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                int count = 0;
                while (rs.next()) {
                    Usuario u = new Usuario();
                    u.setIdUsuario(rs.getInt("id_usuario"));
                    u.setUsuarioLogin(rs.getString("usuario_login"));
                    u.setNumeroDocumento(rs.getString("numero_documento"));
                    u.setNombreCompleto(rs.getString("nombre_completo"));
                    u.setCorreo(rs.getString("correo"));
                    u.setIdRol(rs.getInt("id_rol"));
                    lista.add(u);
                    count++;
                }
                System.out.println("[" + new Date() + "] ✓ Encontrados " + count + " usuarios");
            }
        } catch (SQLException e) {
            System.err.println("[" + new Date() + "] ✗ Error listar: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarConexion(con);
        }
        return lista;
    }

    public void actualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET usuario_login=?, numero_documento=?, nombre_completo=?, id_rol=?, correo=? WHERE id_usuario=?";
        Connection con = null;
        try {
            con = conexion.conectar();
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, usuario.getUsuarioLogin());
                ps.setString(2, usuario.getNumeroDocumento());
                ps.setString(3, usuario.getNombreCompleto());
                ps.setInt(4, usuario.getIdRol());
                ps.setString(5, usuario.getCorreo());
                ps.setInt(6, usuario.getIdUsuario());
                ps.executeUpdate();
                System.out.println("[" + new Date() + "] ✓ Usuario actualizado.");
            }
        } catch (SQLException e) {
            System.err.println("[" + new Date() + "] ✗ Error actualizar: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarConexion(con);
        }
    }

    public void eliminar(int idUsuario) {
        String sql = "DELETE FROM usuarios WHERE id_usuario=?";
        Connection con = null;
        try {
            con = conexion.conectar();
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idUsuario);
                ps.executeUpdate();
                System.out.println("[" + new Date() + "] ✓ Usuario eliminado.");
            }
        } catch (SQLException e) {
            System.err.println("[" + new Date() + "] ✗ Error eliminar: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarConexion(con);
        }
    }
    
    private void cerrarConexion(Connection con) {
        if (con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println("[" + new Date() + "] ! Error cierre: " + e.getMessage());
            }
        }
    }
}