package db.repository;

import db.database.ConnectionManager;
import db.models.Alumno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlumnoRepository implements Repository<Alumno, Integer>{
    private ConnectionManager con;
    public AlumnoRepository() throws SQLException {
        con = new ConnectionManager(
                "jdbc:mysql://localhost:3307/alumnado",
                "root",
                "renaido");
    }


    @Override
    public Alumno create(Alumno entity) throws SQLException {
        con.execute("INSERT INTO alumnos(nombre) values (?)", entity.getNombre());
        System.out.println("Insertado alumno " + entity.toString());

        PreparedStatement ps = con.getConnection()
                .prepareStatement("SELECT * FROM alumnos WHERE nombre = '?'");

        ps.setString(1, entity.getNombre());
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Alumno a = new Alumno();
            a.setId(rs.getInt("id"));
            a.setNombre(entity.getNombre());
            return a;
        }
        return entity;
    }

    @Override
    public Integer createAndGetId(Alumno entity) throws SQLException {
        con.execute("INSERT INTO alumnos(nombre) values (?)", entity.getNombre());

        PreparedStatement ps = con.getConnection()
                .prepareStatement("SELECT * FROM alumnos WHERE nombre = ?");

        ps.setString(1, entity.getNombre());
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            return rs.getInt("id");
        }
        return 0;
    }

    @Override
    public List<Alumno> getAll() throws SQLException {
        List<Alumno> resultado = new ArrayList<>();

        PreparedStatement ps = con.getConnection().prepareStatement("SELECT * FROM alumnos");

        ResultSet rs = ps.executeQuery();

        while(rs.next()) {
            Alumno a = new Alumno();
            a.setId(rs.getInt("id"));
            a.setNombre(rs.getString("nombre"));
            resultado.add(a);
        }

        return resultado;
    }

    @Override
    public Alumno getById(Integer integer) throws SQLException {
        PreparedStatement ps = con.getConnection()
                .prepareStatement("SELECT * FROM alumnos WHERE id = ?");

        ps.setInt(1, integer);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Alumno a = new Alumno();
            a.setId(rs.getInt("id"));
            a.setNombre(rs.getString("nombre"));
            return a;
        }

        return null;
    }

    @Override
    public Alumno update(Integer integer, Alumno entity) throws SQLException {
        con.execute("UPDATE alumnos SET nombre = ? WHERE id = ?",
                entity.getNombre(),
                integer);
        entity.setId(integer);
        return entity;
    }

    @Override
    public Alumno delete(Integer integer) throws SQLException {
        Alumno a = getById(integer);
        con.execute("DELETE FROM alumnos WHERE id = ?", integer);
        return a;
    }
}
