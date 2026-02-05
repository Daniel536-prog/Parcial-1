public class ColaTareas {

    private static final int CAPACIDAD_MAX = 20;

    private final Tarea[] datos;
    private int frente;
    private int fin;
    private int contador;

    public ColaTareas() {
        this.datos = new Tarea[CAPACIDAD_MAX];
        this.frente = 0;
        this.fin = -1;
        this.contador = 0;
    }

    public boolean estaVacia() {
        return contador == 0;
    }

    public boolean estaLlena() {
        return contador == CAPACIDAD_MAX;
    }

    /**
     * Agrega una tarea al final de la cola (encolar).
     * @param t Tarea a encolar
     * @return true si se encoló, false si la cola está llena
     */
    public boolean encolar(Tarea t) {
        if (t == null) {
            throw new IllegalArgumentException("No se puede encolar una tarea nula.");
        }
        if (estaLlena()) {
            return false;
        }
        fin = (fin + 1) % CAPACIDAD_MAX;
        datos[fin] = t;
        contador++;
        return true;
    }

    /**
     * Elimina y retorna la tarea del frente (desencolar).
     * @return la Tarea al frente, o null si la cola está vacía
     */
    public Tarea desencolar() {
        if (estaVacia()) {
            return null;
        }
        Tarea t = datos[frente];
        datos[frente] = null;
        frente = (frente + 1) % CAPACIDAD_MAX;
        contador--;
        if (contador == 0) {
            fin = -1;
        }
        return t;
    }

    /** Retorna la tarea al frente sin eliminarla. */
    public Tarea verFrente() {
        if (estaVacia()) {
            return null;
        }
        return datos[frente];
    }

    public int contarTareas() {
        return contador;
    }

    /**
     * Busca y muestra las tareas que tienen la prioridad indicada,
     * sin modificar la estructura de la cola.
     * @param prioridad 1 (Baja), 2 (Media) o 3 (Alta)
     * @return cantidad de tareas encontradas
     */
    public int buscarPorPrioridad(int prioridad) {
        if (prioridad < 1 || prioridad > 3) {
            throw new IllegalArgumentException("La prioridad a buscar debe ser 1, 2 o 3.");
        }
        int encontrados = 0;
        for (int i = 0; i < contador; i++) {
            int idx = (frente + i) % CAPACIDAD_MAX;
            Tarea actual = datos[idx];
            if (actual != null && actual.getPrioridad() == prioridad) {
                System.out.println(String.format("- %s (%s)", actual.getTitulo(), actual.getProgramador()));
                encontrados++;
            }
        }
        if (encontrados == 0) {
            System.out.println("No se encontraron tareas con la prioridad indicada.");
        }
        return encontrados;
    }
}
