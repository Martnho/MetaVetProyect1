package cl.duocuc.metavetproyect.modelo;

public class AtencionExamen extends AtencionVeterinaria implements Facturable {

    public static final String TIPO = "Examen Clínico";
    private static final double COSTO_BASE = 25000;
    private static final double RECARGO_URGENCIA = 0.20;

    private String tipoExamen;
    private boolean urgente;

    public AtencionExamen(String codigo, String nombreMascota, double pesoMascota, Tutor tutor, String tipoExamen, boolean urgente) {
        super(codigo, nombreMascota, pesoMascota, tutor);
        setTipoExamen(tipoExamen);
        this.urgente = urgente;
    }

    public AtencionExamen(int id, String codigo, String nombreMascota, double pesoMascota, Tutor tutor, String tipoExamen, boolean urgente) {
        super(id, codigo, nombreMascota, pesoMascota, tutor);
        setTipoExamen(tipoExamen);
        this.urgente = urgente;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoFinal() {
        if (urgente) {
            return COSTO_BASE + (COSTO_BASE * RECARGO_URGENCIA);
        }
        return COSTO_BASE;
    }

    public String getTipoExamen() {
        return tipoExamen;
    }

    public void setTipoExamen(String tipoExamen) {
        if (tipoExamen == null || tipoExamen.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar el tipo de examen.");
        }
        this.tipoExamen = tipoExamen.trim();
    }

    public boolean isUrgente() {
        return urgente;
    }

    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
    }
}