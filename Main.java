import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R;

        do {
            System.out.println("1. Registrar Paciente Externo");
            System.out.println("2. Registrar Paciente Hospitalizado");
            System.out.println("3. Registrar Médico");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            R = sc.nextInt();
            sc.nextLine(); // limpiar salto

            switch (R) {
                case 1:
                    System.out.println("\nDatos De Paciente Externo");
                    PacienteExterno pe = new PacienteExterno("Arturo", "Wulfrath", "M", 18, 1.73, 50.0, 6, 100, "11/03/2026");
                    pe.printPaciente();
                    pe.examenFisico();
                    pe.Imc();
                    break;
                case 2:
                    System.out.println("\nDatos Paciente Hospitalizado");
                    PacienteHospitalizado ph = new PacienteHospitalizado("Rocio", "Ceron", "H", 20, 1.60, 65.0, 39, "Estomacal");
                    ph.printPaciente();
                    ph.indicaciones();
                    ph.Imc();
                    break;
                case 3:
                    System.out.println("\nDatos del Médico");
                    Medico m = new Medico("Dra. Lizbeth", "Hernandez", "F", 38, "Gastrointestinal", 123456);
                    m.printMedico();
                    break;
                case 4:
                    System.out.println("Perfecto!");
                    break;
                default:
                    System.out.println("No se puede");
            }
        } while (R != 4);

        sc.close();
    }
}
