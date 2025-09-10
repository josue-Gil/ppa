
package com.mycompany.parcial3;

public class Parcial3 {

    public static void main(String[] args) {
        Grupo grupoA = new Grupo("A01", "Diurno", "08:00-10:00");
        Grupo grupoB = new Grupo("B01", "Nocturno", "18:00-20:00");

        Estudiante e1 = new Estudiante("101", "Juan", 20);
        Estudiante e2 = new Estudiante("102", "Maria", 19);
        Estudiante e3 = new Estudiante("103", "Pedro", 22);
        Estudiante e4 = new Estudiante("107", "Luis", 21);
        Estudiante e5 = new Estudiante("104", "Ana", 21);
        Estudiante e6 = new Estudiante("105", "Carlos", 23);

        grupoA.agregarEstudiante(e1);
        grupoA.agregarEstudiante(e2);
        grupoA.agregarEstudiante(e3);
        grupoA.agregarEstudiante(e4);

        grupoB.agregarEstudiante(e3);
        grupoB.agregarEstudiante(e4);
        grupoB.agregarEstudiante(e5);
        grupoB.agregarEstudiante(e6);

        System.out.println("Grupo A (" + grupoA.getNombre() + " - ID: " + grupoA.getId() + ")");
        for (Estudiante e : grupoA.getEstudiantes()) {
            System.out.println("  " + e);
        }

        System.out.println("\nGrupo B (" + grupoB.getNombre() + " - ID: " + grupoB.getId() + ")");
        for (Estudiante e : grupoB.getEstudiantes()) {
            System.out.println("  " + e);
        }

        System.out.println("\nResultados");
        System.out.println("Estudiantes en ambos grupos : " 
            + Validador.obtenerDuplicados(grupoA, grupoB));
        System.out.println("Total de estudiantes unicos en ambos grupos : " 
            + Validador.contarUnicos(grupoA, grupoB));

    }
}
