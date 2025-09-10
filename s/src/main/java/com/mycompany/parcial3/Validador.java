
package com.mycompany.parcial3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validador {
    public static List<Estudiante> obtenerDuplicados(Grupo g1, Grupo g2) {
        List<Estudiante> duplicados = new ArrayList<>();
        for (Estudiante e : g1.getEstudiantes()) {
            if (g2.getEstudiantes().contains(e)) {
                duplicados.add(e);
            }
        }
        return duplicados;
    }

    public static int contarUnicos(Grupo g1, Grupo g2) {
        Set<Estudiante> conjunto = new HashSet<>();
        conjunto.addAll(g1.getEstudiantes());
        conjunto.addAll(g2.getEstudiantes());
        return conjunto.size();
    }
}