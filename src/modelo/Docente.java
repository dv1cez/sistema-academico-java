package modelo;

/**
 *
 * @author marlon
 */
public class Docente extends Persona {
    private String espec;

    public Docente(String espec, String id, String nom, String tel, String email, Fecha fNac) {
        super(id, nom, tel, email, fNac);
        this.espec = espec;
    }
    public Docente() {
        super();
        this.espec = "";
    }

    @Override
    public String toString() {
        return super.toString() 
                + "\nÁreas específicas: " + espec;
    }
    /** Porcentaje de respuestas positivas en la evaluación. */
    public double EvaluacionD(boolean[] respuestas) {
        int puntos = 0;
        for (boolean positiva : respuestas) {
            if (positiva) {
                puntos++;
            }
        }
        return (puntos / (double) respuestas.length) * 100;
    }

    public String getEspec() {
        return espec;
    }

    public void setEspec(String espec) {
        this.espec = espec;
    }
 
}