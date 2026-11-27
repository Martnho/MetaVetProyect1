package cl.duocuc.metavetproyect.modelo;

public abstract class AtencionVeterinaria {

    private int id;
    private String codigo;
    private String nombreMascota;
    private double pesoMascota;
    private Tutor tutor;

    protected AtencionVeterinaria(String codigo, String nombreMascota, double pesoMascota, Tutor tutor) {
        setCodigo(codigo);
        setNombreMascota(nombreMascota);
        setPesoMascota(pesoMascota);
        setTutor(tutor);
    }

    protected AtencionVeterinaria(int id, String codigo, String nombreMascota, double pesoMascota, Tutor tutor) {
        setId(id);
        setCodigo(codigo);
        setNombreMascota(nombreMascota);
        setPesoMascota(pesoMascota);
        setTutor(tutor);
    }

    public abstract String getTipo();

    public abstract double calcularCostoFinal();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de atención no puede estar vacío.");
        }
        this.codigo = codigo.trim();
    }

    public String getNombreMascota() {
        return nombreMascota;
    }

    public void setNombreMascota(String nombreMascota) {
        if (nombreMascota == null || nombreMascota.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la mascota no puede estar vacío.");
        }
        this.nombreMascota = nombreMascota.trim();
    }

    public double getPesoMascota() {
        return pesoMascota;
    }

    public void setPesoMascota(double pesoMascota) {
        if (pesoMascota <= 0) {
            throw new IllegalArgumentException("El peso de la mascota debe ser mayor a 0.");
        }
        this.pesoMascota = pesoMascota;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        if (tutor == null) {
            throw new IllegalArgumentException("Debe asignar un tutor válido.");
        }
        this.tutor = tutor;
    }
}