package modelo;

import java.util.Arrays;

/**
 *
 * @author marlon
 */
public class Estudiante extends Persona {
    private String cod;
    private double[] notas;
    
    public Estudiante(String cod, double[] notas, String id, String nom, String tel, String email, Fecha fNac) {
    super(id, nom, tel, email, fNac);
        this.cod = cod;
        this.notas = notas;
    }
    public Estudiante() {
    super();
        this.cod = "";
        this.notas = new double[3];
    }

    @Override
    public String toString() {
        return super.toString() + 
                "\nCodigo: " + cod + 
                "\nNotas: " + Arrays.toString(notas);
    }
    public double Promedio() {
        double suma = 0;
        for (double nota : notas) {
            suma += nota; 
        }
        return suma / notas.length; 
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }
    
}
