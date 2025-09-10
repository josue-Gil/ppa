
package com.mycompany.parcial3;

import java.util.ArrayList;
import java.util.List;

public class Asignatura {
    private String id;
    private String nombre;
    private List<Grupo> grupos;

    public Asignatura(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.grupos = new ArrayList<>();
    }

    public void agregarGrupo(Grupo g) {
        this.grupos.add(g);
    }

    public List<Grupo> getGrupos() {
        return grupos;
    }
}