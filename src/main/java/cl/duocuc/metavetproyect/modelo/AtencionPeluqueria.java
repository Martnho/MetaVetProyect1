package cl.duocuc.metavetproyect.modelo;

public class AtencionPeluqueria extends AtencionVeterinaria implements Facturable {

    public static final String TIPO = "Peluquería";
    private static final double COSTO_BASE = 18000;
    private static final double RECARGO_TAMANO = 0.25;

    private boolean incluyeCorteUnas;

    public AtencionPeluqueria(String codigo, String nombreMascota, double pesoMascota, Tutor tutor, boolean incluyeCorteUnas) {
        super(codigo, nombreMascota, pesoMascota, tutor);
        this.incluyeCorteUnas = incluyeCorteUnas;
    }

    public AtencionPeluqueria(int id, String codigo, String nombreMascota, double pesoMascota, Tutor tutor, boolean incluyeCorteUnas) {
        super(id, codigo, nombreMascota, pesoMascota, tutor);
        this.incluyeCorteUnas = incluyeCorteUnas;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoFinal() {
        if (getPesoMascota() > 20) {
            return COSTO_BASE + (COSTO_BASE * RECARGO_TAMANO);
        }
        return COSTO_BASE;
    }

    public boolean isIncluyeCorteUnas() {
        return incluyeCorteUnas;
    }

    public void setIncluyeCorteUnas(boolean incluyeCorteUnas) {
        this.incluyeCorteUnas = incluyeCorteUnas;
    }
}
