package javaapplication4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Departamento sistemas = new Departamento("Sistemas");

        try {

            while (true) {

                System.out.println("\n--- MENU ---");
                System.out.println("1. Crear empleado permanente");
                System.out.println("2. Crear empleado temporal");
                System.out.println("3. Mostrar empleados");
                System.out.println("4. Generar reporte");
                System.out.println("5. Salir");

                int opcion = sc.nextInt();

                switch (opcion) {

                    case 1:
                        Empleado emp1 = new EmpleadoPermanente(1, "Carlos", 2000, 500);
                        sistemas.agregarEmpleado(emp1);
                        System.out.println("Empleado permanente agregado");
                        break;

                    case 2:
                        Empleado emp2 = new EmpleadoTemporal(2, "Ana", 1500, 6);
                        sistemas.agregarEmpleado(emp2);
                        System.out.println("Empleado temporal agregado");
                        break;

                    case 3:
                        sistemas.mostrarEmpleados();
                        break;

                    case 4:
                        if (sistemas.getEmpleados().isEmpty()) {
                            System.out.println("No hay empleados");
                        } else {
                            ReporteDesempeño reporte = new ReporteDesempeño(
                                    sistemas.getEmpleados().get(0), 90, 95);
                            reporte.generarReporte();
                        }
                        break;

                    case 5:
                        System.out.println("Saliendo...");
                        return;
                }
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

}