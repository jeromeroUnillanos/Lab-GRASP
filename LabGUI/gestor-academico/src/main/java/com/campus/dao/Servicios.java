package com.campus.dao;

import com.campus.model.Persona;
import com.campus.model.CursoProfesor;
import com.campus.model.Profesor;
import java.util.List;
import java.util.ArrayList;

public class Servicios {
    private final Database db;

    public Servicios(Database db) {
        this.db = db;
    }
    
    // Método para agregar un profesor a la base de datos
    public void agregarProfesor(String nombre, String apellido, String email) {
        // Validar la entrada de datos. El experto en información es esta clase.
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            System.err.println("Error: Todos los campos del profesor son obligatorios.");
            return;
        }
        
        // Llamar al método en Database para insertar el profesor
        db.agregarProfesor(nombre, apellido, email);
    }
    
    public String imprimirPosicion(int posicion) {
        // Implementación de ejemplo
        return "Posición " + posicion;
    }

    public int cantidadActual() {
        return this.db.getCursoProfesores().size();
    }

    public List<String> imprimirListado() {
        List<CursoProfesor> listado = this.db.getCursoProfesores();
        List<String> result = new ArrayList<>();
        for (CursoProfesor cp : listado) {
            result.add(cp.toString());
        }
        return result;
    }
}
