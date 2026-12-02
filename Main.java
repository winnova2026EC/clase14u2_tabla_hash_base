
public class Main {
    public static void main(String[] args) {

        TablaHashBasica directorio = new TablaHashBasica(7);

        System.out.println("=== SISTEMA DE TABLA HASH ===");

        // 1. Insertar tres estudiantes
        System.out.println("\n--- INSERTAR ESTUDIANTES ---");
        directorio.insertar("EST-201", "Alex Vazquez");
        directorio.insertar("EST-202", "Jessica Zambrano");
        directorio.insertar("EST-203", "Joaquin Mendoza");

        // 2. Mostrar tabla
        System.out.println("\n--- TABLA HASH ---");
        directorio.mostrarTabla();

        // 3. Buscar una clave existente
        System.out.println("\n--- BUSQUEDAS ---");
        System.out.println("EST-202: " + directorio.buscar("EST-202"));

        // 4. Buscar una clave inexistente
        System.out.println("EST-999: " + directorio.buscar("EST-999"));

        // 5. Eliminar un registro
        System.out.println("\n--- ELIMINAR REGISTRO ---");
        System.out.println("Eliminar EST-201: "
                + directorio.eliminar("EST-201"));

        // 6. Verificar eliminación
        System.out.println("Buscar EST-201: "
                + directorio.buscar("EST-201"));

        // 7. Mostrar tabla final
        System.out.println("\n--- TABLA FINAL ---");
        directorio.mostrarTabla();
    }
}
