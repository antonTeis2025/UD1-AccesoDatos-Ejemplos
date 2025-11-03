package db;

import db.database.ConnectionManager;
import db.models.Alumno;
import db.repository.AlumnoRepository;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        AlumnoRepository ar = new AlumnoRepository();

        Alumno a = new Alumno();
        a.setNombre("Lucho Calatraba");
        ar.update(24, a);
        System.out.println(ar.delete(22));
    }
}
