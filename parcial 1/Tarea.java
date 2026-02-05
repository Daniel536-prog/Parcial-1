
public class Tarea {
    // Atributos privados
    private final int id;
    private final String titulo;       // máx. 80 caracteres
    private final String programador;  // máx. 50 caracteres
    private final int prioridad;       // 1 = baja, 2 = media, 3 = alta

    /**
     * Constructor con validaciones de negocio.
     * Complejidad: O(1)
     * @param id identificador único (>0 recomendado)
     * @param titulo título de la tarea (no nulo, 1..80)
     * @param programador nombre del programador asignado (no nulo, 1..50)
     * @param prioridad prioridad 1 (Baja), 2 (Media), 3 (Alta)
     * @throws IllegalArgumentException si alguna validación falla
     */
    public Tarea(int id, String titulo, String programador, int prioridad) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser un entero positivo.");
        }
        if (titulo == null || titulo.trim().isEmpty() || titulo.length() > 80) {
            throw new IllegalArgumentException("El título es obligatorio y debe tener hasta 80 caracteres.");
        }
        if (programador == null || programador.trim().isEmpty() || programador.length() > 50) {
            throw new IllegalArgumentException("El programador es obligatorio y debe tener hasta 50 caracteres.");
        }
        if (prioridad < 1 || prioridad > 3) {
            throw new IllegalArgumentException("La prioridad debe ser 1 (Baja), 2 (Media) o 3 (Alta).");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.programador = programador.trim();
        this.prioridad = prioridad;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getProgramador() { return programador; }
    public int getPrioridad() { return prioridad; }

    /**
     * Devuelve el texto asociado a la prioridad numérica.
     * Complejidad: O(1)
     */
    public String getPrioridadTexto() {
        switch (prioridad) {
            case 1: return "Baja";
            case 2: return "Media";
            case 3: return "Alta";
            default: return "Desconocida"; // no debería ocurrir por validación del ctor
        }
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %d | Título: %s%nProgramador: %s | Prioridad: %s (%d)",
            id, titulo, programador, getPrioridadTexto(), prioridad
        );
    }
}
