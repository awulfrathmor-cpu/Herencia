
class Persona {
    private String nombre;
    private String apellido;
    private int edad;
    private String genero;

    public Persona() {
        this.nombre = null;
        this.apellido = null;
        this.edad = 0;
        this.genero = null;
    }

    public Persona(String n, String a, int e, String g) {
        this.nombre = n;
        this.apellido = a;
        this.edad = e;
        this.genero = g;
    }

    public String getNombre() {
        return nombre;
    }
    void setNombre(String n) {
        this.nombre = n;
    }

    public String getApellido() {
        return apellido;
    }
    void setApellido(String a) {
        this.apellido = a;
    }

    public int getEdad() {
        return edad;
    }
    void setEdad(int e) {
        this.edad = e;
    }

    public String getGenero() {
        return genero;
    }
    void setGenero(String g) {
        this.genero = g;
    }

    @Override
    public String toString() {
        return "Persona \n[ " + nombre + " , " + apellido + " , " + edad + " , " + genero + " ]";
    }
}

class Paciente extends Persona {
    private double Altura;
    private double Peso;

    public Paciente() {}

    public Paciente(String n, String a, String g, int e, double A, double P) {
        super(n, a, e, g);
        this.Altura = A;
        this.Peso = P;
    }

    public double getAltura() {
        return Altura;
    }
    void SetAltura(double A) {
        this.Altura = A;
    }

    public double getPeso() {
        return Peso;
    }
    void SetPeso(double P) {
        this.Peso = P;
    }

    void Imc() {
        if (Altura > 0) {
            System.out.println(Peso / (Altura * Altura) + " es tu IMC");
        } else {
            System.out.println("Altura no válida para calcular IMC.");
        }
    }

    @Override
    public String toString() {
        return "Paciente \n[ " + Altura + " metros \n " + Peso + " kg pesa ]";
    }


    public void printPaciente() {
        System.out.println(super.toString());
        System.out.println(this.toString());
    }
}

class PacienteExterno extends Paciente {
    private int noconsultorio;
    private int horario;
    private String fecha;

    public PacienteExterno() {
        this.noconsultorio = 0;
        this.horario = 0;
        this.fecha = null;
    }

    public PacienteExterno(String n, String a, String g, int e, double A, double P, int N, int H, String F) {
        super(n, a, g, e, A, P);
        this.noconsultorio = N;
        this.horario = H;
        this.fecha = F;
    }

    public void examenFisico() {
        System.out.println("Examen fisico: consultorio " + noconsultorio + ", horario " + horario + ", fecha " + fecha);
    }
}

class PacienteHospitalizado extends Paciente {
    private int habitacion;
    private String tipoCirugia;

    public PacienteHospitalizado(String n, String a, String g, int e, double A, double P, int hab, String cirugia) {
        super(n, a, g, e, A, P);
        this.habitacion = hab;
        this.tipoCirugia = cirugia;
    }

    public void indicaciones() {
        System.out.println("indicaciones: " + tipoCirugia + " (habitación " + habitacion + ")");
    }
}

class Medico extends Persona {
    private String especialidad;
    private int cedulaProfesional;

    public Medico() {}

    public Medico(String n, String a, String g, int e, String especialidad, int cedula) {
        super(n, a, e, g);
        this.especialidad = especialidad;
        this.cedulaProfesional = cedula;
    }

    public void printMedico() {
        System.out.println(super.toString());
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Cédula Profesional: " + cedulaProfesional);
    }
}

