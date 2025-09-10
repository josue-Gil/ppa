
package com.mycompany.parcial3;


import java.util.ArrayList;
import java.util.List;

public class Grupo {
    private String id;
    private String nombre;
    private String horario;
    private List<Estudiante> estudiantes;

    public Grupo(String id, String nombre, String horario) {
        this.id = id;
        this.nombre = nombre;
        this.horario = horario;
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante e) {
        this.estudiantes.add(e);
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public String getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getHorario() {
        return horario;
    }
}
