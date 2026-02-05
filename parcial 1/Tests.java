import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;


public class Tests {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // Tarea tests
        run("Tarea_validConstruction_getters", Tests::Tarea_validConstruction_getters);
        run("Tarea_trimsFields", Tests::Tarea_trimsFields);
        run("Tarea_invalidId_throws", Tests::Tarea_invalidId_throws);
        run("Tarea_invalidTitle_throws", Tests::Tarea_invalidTitle_throws);
        run("Tarea_invalidProgramador_throws", Tests::Tarea_invalidProgramador_throws);
        run("Tarea_invalidPrioridad_throws", Tests::Tarea_invalidPrioridad_throws);
        run("Tarea_prioridadTexto_values", Tests::Tarea_prioridadTexto_values);

        // ColaTareas tests
        run("Cola_encolar_and_verFrente_and_count", Tests::Cola_encolar_and_verFrente_and_count);
        run("Cola_circular_capacity_and_full_detection", Tests::Cola_circular_capacity_and_full_detection);
        run("Cola_buscarPorPrioridad_counts_and_output", Tests::Cola_buscarPorPrioridad_counts_and_output);
        run("Cola_encolar_null_throws", Tests::Cola_encolar_null_throws);

        System.out.println();
        System.out.printf("RESULT: %d passed, %d failed%n", passed, failed);
        if (failed > 0) System.exit(1);
    }

   
    private static void run(String name, Runnable test) {
        try {
            test.run();
            System.out.println("[PASS] " + name);
            passed++;
        } catch (Throwable t) {
            System.out.println("[FAIL] " + name + " -> " + t.getClass().getSimpleName() + ": " + t.getMessage());
            failed++;
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null && actual == null) return;
        if (expected != null && expected.equals(actual)) return;
        throw new AssertionError(message + " | expected=" + expected + ", actual=" + actual);
    }

    private static void assertEqualsInt(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + " | expected=" + expected + ", actual=" + actual);
        }
    }

    private static void assertNull(Object actual, String message) {
        if (actual != null) {
            throw new AssertionError(message + " | expected null, actual=" + actual);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expected, Runnable block, String message) {
        try {
            block.run();
        } catch (Throwable t) {
            if (expected.isInstance(t)) return; // oki
            throw new AssertionError(message + " | expected=" + expected.getName() + ", actual=" + t.getClass().getName());
        }
        throw new AssertionError(message + " | expected exception " + expected.getName() + " but nothing was thrown");
    }

    private static String repeat(String s, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(s);
        return sb.toString();
    }

    // ===== Tests for Tarea ======
    private static void Tarea_validConstruction_getters() {
        Tarea t = new Tarea(1, "Corregir bug", "Alice", 2);
        assertEqualsInt(1, t.getId(), "ID should be stored");
        assertEquals("Corregir bug", t.getTitulo(), "Title should be stored");
        assertEquals("Alice", t.getProgramador(), "Programmer should be stored");
        assertEqualsInt(2, t.getPrioridad(), "Priority should be stored");
    }

    private static void Tarea_trimsFields() {
        Tarea t = new Tarea(2, "  Actualizar doc  ", "  Bob  ", 1);
        assertEquals("Actualizar doc", t.getTitulo(), "Title should be trimmed");
        assertEquals("Bob", t.getProgramador(), "Programmer should be trimmed");
    }

    private static void Tarea_invalidId_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Tarea(0, "A", "B", 1), "ID 0 should throw");
        assertThrows(IllegalArgumentException.class, () -> new Tarea(-5, "A", "B", 1), "Negative ID should throw");
    }

    private static void Tarea_invalidTitle_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Tarea(1, null, "B", 1), "Null title should throw");
        assertThrows(IllegalArgumentException.class, () -> new Tarea(1, "   ", "B", 1), "Blank title should throw");
        String longTitle = repeat("x", 81);
        assertThrows(IllegalArgumentException.class, () -> new Tarea(1, longTitle, "B", 1), ">80 length title should throw");
    }

    private static void Tarea_invalidProgramador_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Tarea(1, "A", null, 1), "Null programmer should throw");
        assertThrows(IllegalArgumentException.class, () -> new Tarea(1, "A", "   ", 1), "Blank programmer should throw");
        String longProg = repeat("y", 51);
        assertThrows(IllegalArgumentException.class, () -> new Tarea(1, "A", longProg, 1), ">50 length programmer should throw");
    }

    private static void Tarea_invalidPrioridad_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Tarea(1, "A", "B", 0), "Priority 0 should throw");
        assertThrows(IllegalArgumentException.class, () -> new Tarea(1, "A", "B", 4), "Priority 4 should throw");
    }

    private static void Tarea_prioridadTexto_values() {
        assertEquals("Baja", new Tarea(1, "A", "B", 1).getPrioridadTexto(), "Priority text 1");
        assertEquals("Media", new Tarea(2, "A", "B", 2).getPrioridadTexto(), "Priority text 2");
        assertEquals("Alta", new Tarea(3, "A", "B", 3).getPrioridadTexto(), "Priority text 3");
    }

    // ===== Tests for ColaTareas =====
    private static void Cola_encolar_and_verFrente_and_count() {
        ColaTareas cola = new ColaTareas();
        assertTrue(cola.estaVacia(), "Queue should start empty");
        boolean ok1 = cola.encolar(new Tarea(1, "T1", "P1", 1));
        boolean ok2 = cola.encolar(new Tarea(2, "T2", "P2", 2));
        assertTrue(ok1 && ok2, "Enqueue should succeed when not full");
        assertEqualsInt(2, cola.contarTareas(), "Count should be 2 after 2 enqueues");
        Tarea front = cola.verFrente();
        assertEquals("T1", front.getTitulo(), "Front should be the first enqueued");
    }

    private static void Cola_circular_capacity_and_full_detection() {
        ColaTareas cola = new ColaTareas();
        // Fill to capacity
        for (int i = 1; i <= 20; i++) {
            boolean ok = cola.encolar(new Tarea(i, "T" + i, "P" + i, (i % 3) + 1));
            assertTrue(ok, "Enqueue within capacity should succeed (i=" + i + ")");
        }
        assertTrue(cola.estaLlena(), "Queue should be full at capacity");
        boolean shouldBeFalse = cola.encolar(new Tarea(999, "Overflow", "X", 1));
        assertTrue(!shouldBeFalse, "Enqueue when full should return false");

        // Dequeue some to create space
        for (int i = 1; i <= 5; i++) {
            Tarea t = cola.desencolar();
            assertEqualsInt(i, t.getId(), "Dequeue should return in FIFO order (id=" + i + ")");
        }
        assertEqualsInt(15, cola.contarTareas(), "Count after dequeuing 5 from 20 should be 15");

        for (int i = 21; i <= 25; i++) {
            boolean ok = cola.encolar(new Tarea(i, "T" + i, "P" + i, (i % 3) + 1));
            assertTrue(ok, "Enqueue after wrap should succeed (i=" + i + ")");
        }
        assertTrue(cola.estaLlena(), "Queue should be full again");
        assertEqualsInt(20, cola.contarTareas(), "Count should be back to 20");
        Tarea front = cola.verFrente();
        assertEqualsInt(6, front.getId(), "Front should be id=6 after 5 dequeues");

        // Dequeue all and validate sequence starts at 6 and ends at 25
        List<Integer> ids = new ArrayList<>();
        while (!cola.estaVacia()) {
            ids.add(cola.desencolar().getId());
        }
        assertEqualsInt(20, ids.size(), "Should have dequeued 20 items");
        assertEqualsInt(6, ids.get(0), "First dequeued after refill should be 6");
        assertEqualsInt(25, ids.get(ids.size() - 1), "Last dequeued should be 25");
    }

    private static void Cola_buscarPorPrioridad_counts_and_output() {
        ColaTareas cola = new ColaTareas();
        cola.encolar(new Tarea(1, "Alta1", "Ana", 3));
        cola.encolar(new Tarea(2, "Baja1", "Bob", 1));
        cola.encolar(new Tarea(3, "Alta2", "Carl", 3));
        cola.encolar(new Tarea(4, "Media1", "Dan", 2));
        cola.encolar(new Tarea(5, "Alta3", "Ema", 3));

        // Capture output for priority 3 (Alta)
        String outAlta = captureStdOut(() -> {
            int found = cola.buscarPorPrioridad(3);
            assertEqualsInt(3, found, "Should find 3 tasks with priority 3");
        });
        assertTrue(outAlta.contains("- Alta1 (Ana)") && outAlta.contains("- Alta2 (Carl)") && outAlta.contains("- Alta3 (Ema)"),
                "Output should list all matching tasks");

        // Capture output for priority that doesn't exist
        String outNone = captureStdOut(() -> {
            int found = cola.buscarPorPrioridad(2); // we do have one Media1, so ensure none case by emptying that first
        });
        // Because there is one priority=2 in the queue, searching for 2 should find it and not print the 'no found' message.
        // To also test the 'none' message, use an out-of-range check via an empty queue.
        ColaTareas vacia = new ColaTareas();
        String outNone2 = captureStdOut(() -> {
            int found = vacia.buscarPorPrioridad(1);
            assertEqualsInt(0, found, "Empty queue should find 0 matches");
        });
        assertTrue(outNone2.contains("No se encontraron tareas con la prioridad indicada."),
                "Output should mention none found when there are no matches");
    }

    private static void Cola_encolar_null_throws() {
        ColaTareas cola = new ColaTareas();
        assertThrows(IllegalArgumentException.class, () -> cola.encolar(null), "Enqueueing null should throw IAE");
    }

    // Utility to capture stdout of a runnable
    private static String captureStdOut(Runnable block) {
        PrintStream old = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        try {
            System.setOut(ps);
            block.run();
        } finally {
            System.setOut(old);
            ps.flush();
        }
        return baos.toString();
    }
}
