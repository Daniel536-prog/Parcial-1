public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Gestión de Tareas ===\n");

        ColaTareas cola = new ColaTareas();
        System.out.println("Agregando tareas a la cola...");

        // Crear y encolar al menos 5 tareas con distintas prioridades
        agregar(cola, new Tarea(1, "Corregir bug en login", "Carlos", 3));
        agregar(cola, new Tarea(2, "Actualizar documentación", "Ana", 1));
        agregar(cola, new Tarea(3, "Implementar API REST", "Luis", 3));
        agregar(cola, new Tarea(4, "Revisar código", "María", 2));
        agregar(cola, new Tarea(5, "Optimizar base de datos", "Pedro", 3));

        System.out.println();
        System.out.println("Próxima tarea a realizar:");
        Tarea frente = cola.verFrente();
        if (frente != null) {
            System.out.println(frente.toString());
        } else {
            System.out.println("(No hay tareas en cola)");
        }
        System.out.println();
        System.out.println("Atendiendo primera tarea...");
        cola.desencolar();
        System.out.println("Atendiendo segunda tarea...");
        cola.desencolar();

        System.out.println();
        System.out.println("Buscando tareas con prioridad ALTA (3):");
        int totalAltas = cola.buscarPorPrioridad(3);
        System.out.println(String.format("Total encontradas: %d tareas", totalAltas));

        System.out.println();
        System.out.println(String.format("Tareas pendientes: %d", cola.contarTareas()));
    }

    private static void agregar(ColaTareas cola, Tarea t) {
        boolean ok = cola.encolar(t);
        if (ok) {
            System.out.println("Tarea agregada: " + t.getTitulo());
        } else {
            System.out.println("\u2717 No se pudo agregar: cola llena");
        }
    }
}
