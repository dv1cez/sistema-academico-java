package modelo;

public class Administrativo extends Persona {
    // Valores legales en Colombia para 2026. Actualizar cada año.
    private static final double SALARIO_MINIMO = 1_750_905;
    private static final double AUXILIO_TRANSPORTE = 249_095;

    private String cargo;
    private double salario;

    public Administrativo(String cargo, double salario, String id, String nom, String tel, String email, Fecha fNac) {
        super(id, nom, tel, email, fNac);
        this.cargo = cargo;
        this.salario = salario;
    }

    public Administrativo() {
        super();
        this.cargo = "";
        this.salario = 0;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nCargo: " + cargo + 
               "\nSalario: " + salario;
    }

    public double salud() {
        return salario * 0.04;    
    }

    public double pension() {
        return salario * 0.04;
    }

    public double SubTrans() {
        // Aplica para quienes ganan hasta dos salarios mínimos
        return salario <= 2 * SALARIO_MINIMO ? AUXILIO_TRANSPORTE : 0;
    }

    public double sueldo() {
        return salario - salud() - pension() + SubTrans();    
    }

    // Getters y setters

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
