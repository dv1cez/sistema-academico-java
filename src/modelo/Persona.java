package modelo;

import java.util.Calendar;

public abstract class Persona {
    protected String id, nom, tel, email;
    protected Fecha fNac;

    public Persona(String id, String nom, String tel, String email, Fecha fNac) {
        this.id = id;
        this.nom = nom;
        this.tel = tel;
        this.email = email;
        this.fNac = fNac;
    }

    public Persona() {
        this.id = "";
        this.nom = "";
        this.tel = "";
        this.email = "";
        this.fNac = new Fecha();
    }

    public int edad() {
        Calendar fechaActual = Calendar.getInstance();
        int edad = fechaActual.get(Calendar.YEAR) - fNac.getAa();
        if (fechaActual.get(Calendar.MONTH) + 1 < fNac.getMm() ||
            (fechaActual.get(Calendar.MONTH) + 1 == fNac.getMm() && fechaActual.get(Calendar.DAY_OF_MONTH) < fNac.getDd())) {
            edad--;
        }
        return edad;
    }

    @Override
    public String toString() {
        return "Identificación: " + id + 
               "\nNombre: " + nom +
               "\nTeléfono: " + tel + 
               "\nEmail: " + email + 
               "\nFecha de Nacimiento: " + fNac;
    }

    // Getters y setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Fecha getfNac() {
        return fNac;
    }

    public void setfNac(Fecha fNac) {
        this.fNac = fNac;
    }
}
