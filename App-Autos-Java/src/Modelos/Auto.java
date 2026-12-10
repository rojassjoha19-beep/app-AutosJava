package Modelos;

public class Auto {
    private String patente;
    private int velocidad;
    private String creadoPor;

    public Auto(String patente, int velocidad, String creadoPor) {
        this.patente = patente;
        this.velocidad = velocidad;
        this.creadoPor = creadoPor;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public String getCreadoPor() {
        return creadoPor;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }
}