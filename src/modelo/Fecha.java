package modelo;

public class Fecha {
    private int dd, mm, aa;

    public Fecha(int dd, int mm, int aa) {
        this.dd = dd;
        this.mm = mm;
        this.aa = aa;
    }

    public Fecha() {
        this.dd = 1;
        this.mm = 1;
        this.aa = 1900;
    }

    @Override
    public String toString() {
        return "día: " + dd + 
               ", mes: " + mm + 
               ", año: " + aa;
    }

    // Getters y setters

    public int getDd() {
        return dd;
    }

    public void setDd(int dd) {
        this.dd = dd;
    }

    public int getMm() {
        return mm;
    }

    public void setMm(int mm) {
        this.mm = mm;
    }

    public int getAa() {
        return aa;
    }

    public void setAa(int aa) {
        this.aa = aa;
    }
}


