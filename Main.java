public class Main {
    public static void main(String[] args) {
        Profesor p1 = new Profesor("Ana Pérez", "1001", 4500000, 18, true);
        Profesor p2 = new Profesor("Luis Gómez", "1002", 3800000);
        Profesor p3 = new Profesor();
        Profesor p4 = new Profesor("Marta Díaz", "1004");

        p1.mostrarInformacion();
        p2.mostrarInformacion();
        p3.mostrarInformacion();
        p4.mostrarInformacion();

        System.out.println("Salario anual p1: " + p1.calcularSalarioAnual());
        System.out.println("Salario anual p1 con bono: " + p1.calcularSalarioAnual(2000000));
        System.out.println("Salario p1 por 6 meses: " + p1.calcularSalarioAnual(6));

        System.out.println("Carga p1: " + p1.evaluarCargaHoraria());
        System.out.println("Carga p1 con límite 15: " + p1.evaluarCargaHoraria(15));

        System.out.println("Horas anuales p1: " + p1.calcularHorasAnuales());

        Curso c1 = new Curso("Programación I");
        p1.asignarCurso(c1);
        c1.mostrarInformacionCurso();

        p4.asignarHorasSemanales(45);
        p4.mostrarInformacion();
        System.out.println("Nueva carga p4: " + p4.evaluarCargaHoraria());
    }
}


