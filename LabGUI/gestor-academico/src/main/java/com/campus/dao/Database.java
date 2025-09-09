package com.campus.dao;

import com.campus.model.Curso;
import com.campus.model.CursoProfesor;
import com.campus.model.Estudiante;
import com.campus.model.Facultad;
import com.campus.model.Persona;
import com.campus.model.Profesor;
import com.campus.model.Programa;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Database {

    private static final String JDBC_URL = "jdbc:h2:./data/campus";
    
    // Método para agregar un nuevo profesor a la base de datos
    public void agregarProfesor(String nombre, String apellido, String email) {
        String sql = "INSERT INTO Profesor (nombre, apellido, email) VALUES ('" + nombre + "', '" + apellido + "', '" + email + "')";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Profesor agregado exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Método para agregar un profesor (con objeto Profesor)
    public void addProfesor(Profesor profesor) {
        String sql = "INSERT INTO Profesor (nombre, apellido, email) VALUES ('" + profesor.getNombres() + "', '" + profesor.getApellidos() + "', '" + profesor.getEmail() + "')";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Profesor agregado exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Método para agregar un curso (con objeto Curso)
    public void addCurso(Curso curso) {
        String sql = "INSERT INTO Curso (nombre) VALUES ('" + curso.getNombre() + "')";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Curso agregado exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Método para agregar un curso_profesor (con objeto CursoProfesor)
    public void addCursoProfesor(CursoProfesor cursoProfesor) {
        String sql = "INSERT INTO Curso_Profesor (curso_id, profesor_id) VALUES (" + cursoProfesor.getCursoId() + ", " + cursoProfesor.getProfesorId() + ")";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("CursoProfesor agregado exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Método para obtener todos los profesores
    public List<Profesor> getProfesores() {
        List<Profesor> profesores = new ArrayList<>();
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT * FROM Profesor");
            while (rs.next()) {
                Profesor p = new Profesor();
                p.setId(rs.getInt("id"));
                p.setNombres(rs.getString("nombre"));
                p.setApellidos(rs.getString("apellido"));
                p.setEmail(rs.getString("email"));
                profesores.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return profesores;
    }
    
    // Método para obtener todos los cursos
    public List<Curso> getCursos() {
        List<Curso> cursos = new ArrayList<>();
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT * FROM Curso");
            while (rs.next()) {
                Curso c = new Curso();
                c.setId(rs.getInt("id"));
                c.setNombre(rs.getString("nombre"));
                cursos.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cursos;
    }
    
    public static void initialize() {
        try (Connection conn = getConnection()) {
            Statement stmt = conn.createStatement();
            
            // Creación de las tablas
            stmt.execute("CREATE TABLE IF NOT EXISTS Persona (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(255), apellido VARCHAR(255))");
            stmt.execute("CREATE TABLE IF NOT EXISTS Profesor (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(255), apellido VARCHAR(255), email VARCHAR(255))");
            stmt.execute("CREATE TABLE IF NOT EXISTS Estudiante (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(255), apellido VARCHAR(255))");
            stmt.execute("CREATE TABLE IF NOT EXISTS Facultad (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(255))");
            stmt.execute("CREATE TABLE IF NOT EXISTS Programa (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(255), facultad_id INT, FOREIGN KEY (facultad_id) REFERENCES Facultad(id))");
            stmt.execute("CREATE TABLE IF NOT EXISTS Curso (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(255))");
            stmt.execute("CREATE TABLE IF NOT EXISTS Inscripcion (id INT PRIMARY KEY AUTO_INCREMENT, estudiante_id INT, curso_id INT, FOREIGN KEY (estudiante_id) REFERENCES Estudiante(id), FOREIGN KEY (curso_id) REFERENCES Curso(id))");
            stmt.execute("CREATE TABLE IF NOT EXISTS Curso_Profesor (id INT PRIMARY KEY AUTO_INCREMENT, curso_id INT, profesor_id INT, FOREIGN KEY (curso_id) REFERENCES Curso(id), FOREIGN KEY (profesor_id) REFERENCES Profesor(id))");

            // Insersión de datos de prueba
            ResultSet rs = stmt.executeQuery("SELECT count(*) FROM Curso_Profesor");
            rs.next();
            if (rs.getInt(1) == 0) {
                stmt.execute("INSERT INTO Persona (nombre, apellido) VALUES ('Andres', 'Gomez')");
                stmt.execute("INSERT INTO Profesor (nombre, apellido, email) VALUES ('Maria', 'Perez', 'maria@campus.com')");
                stmt.execute("INSERT INTO Estudiante (nombre, apellido) VALUES ('Carlos', 'Lopez')");
                stmt.execute("INSERT INTO Facultad (nombre) VALUES ('Ingenieria')");
                stmt.execute("INSERT INTO Programa (nombre, facultad_id) VALUES ('Sistemas', 1)");
                stmt.execute("INSERT INTO Curso (nombre) VALUES ('Base de datos')");
                stmt.execute("INSERT INTO Inscripcion (estudiante_id, curso_id) VALUES (1, 1)");
                stmt.execute("INSERT INTO Curso_Profesor (curso_id, profesor_id) VALUES (1, 1)");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, "sa", "");
    }
    
    public List<CursoProfesor> getCursoProfesores() {
        List<CursoProfesor> cursoProfesores = new ArrayList<>();
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT * FROM Curso_Profesor");
            while (rs.next()) {
                CursoProfesor cp = new CursoProfesor();
                cp.setId(rs.getInt("id"));
                cp.setCursoId(rs.getInt("curso_id"));
                cp.setProfesorId(rs.getInt("profesor_id"));
                cursoProfesores.add(cp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cursoProfesores;
    }
}
