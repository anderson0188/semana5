public class Profesor {
    private String nombre;
    private String numeroIdentificacion;
    private double salarioMensual;
    private int horasSemanales;
    private boolean esTiempoCompleto;

    public Profesor(String nombre, String numeroIdentificacion, double salarioMensual, int horasSemanales, boolean esTiempoCompleto) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        setSalarioMensual(salarioMensual);
        setHorasSemanales(horasSemanales);
        this.esTiempoCompleto = esTiempoCompleto;
    }

    public Profesor(String nombre, String numeroIdentificacion, double salarioMensual) {
        this(nombre, numeroIdentificacion, salarioMensual, 20, false);
    }

    public Profesor() {
        this("Sin nombre", "Sin identificación", 0.0, 0, false);
    }

    public Profesor(String nombre, String numeroIdentificacion) {
        this(nombre, numeroIdentificacion, 0.0, 10, false);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public void setNumeroIdentificacion(String numeroIdentificacion) { this.numeroIdentificacion = numeroIdentificacion; }

    public double getSalarioMensual() { return salarioMensual; }
    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual < 0) {
            this.salarioMensual = 0;
        } else {
            this.salarioMensual = salarioMensual;
        }
    }

    public int getHorasSemanales() { return horasSemanales; }
    public void setHorasSemanales(int horasSemanales) {
        if (horasSemanales > 40) {
            this.horasSemanales = 40;
        } else if (horasSemanales < 0) {
            this.horasSemanales = 0;
        } else {
            this.horasSemanales = horasSemanales;
        }
    }

    public boolean isEsTiempoCompleto() { return esTiempoCompleto; }
    public void setEsTiempoCompleto(boolean esTiempoCompleto) { this.esTiempoCompleto = esTiempoCompleto; }

    public void mostrarInformacion() {
        System.out.println("=== Información del Profesor ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Identificación: " + numeroIdentificacion);
        System.out.println("Salario Mensual: $" + salarioMensual);
        System.out.println("Horas Semanales: " + horasSemanales);
        System.out.println("Tiempo Completo: " + (esTiempoCompleto ? "Sí" : "No"));
    }

    public double calcularSalarioAnual() {
        return salarioMensual * 12;
    }

    public double calcularSalarioAnual(double bonoAnual) {
        return (salarioMensual * 12) + bonoAnual;
    }

    public double calcularSalarioAnual(int meses) {
        return salarioMensual * meses;
    }

    public void asignarHorasSemanales(int horas) {
        setHorasSemanales(horas);
    }

    public String evaluarCargaHoraria() {
        return (horasSemanales <= 20) ? "Carga normal" : "Carga alta";
    }

    public String evaluarCargaHoraria(int limiteHoras) {
        return (horasSemanales <= limiteHoras) ? "Carga normal" : "Carga alta";
    }

    public void asignarCurso(Curso curso) {
        curso.asignarProfesor(this);
    }

    public int calcularHorasAnuales() {
        return horasSemanales * 40;
    }
}

class Curso {
    private String nombreCurso;
    private Profesor profesorAsignado;

    public Curso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public String getNombreCurso() { return nombreCurso; }
    public void setNombreCurso(String nombreCurso) { this.nombreCurso = nombreCurso; }

    public Profesor getProfesorAsignado() { return profesorAsignado; }
    public void setProfesorAsignado(Profesor profesorAsignado) { this.profesorAsignado = profesorAsignado; }

    public void asignarProfesor(Profesor profesor) {
        this.profesorAsignado = profesor;
        System.out.println("El profesor " + profesor.getNombre() + " ha sido asignado al curso " + nombreCurso + ".");
    }

    public void mostrarInformacionCurso() {
        System.out.println("=== Información del Curso ===");
        System.out.println("Nombre del curso: " + nombreCurso);
        if (profesorAsignado != null) {
            System.out.println("Profesor asignado: " + profesorAsignado.getNombre());
        } else {
            System.out.println("Profesor asignado: Ninguno");
        }
    }
}