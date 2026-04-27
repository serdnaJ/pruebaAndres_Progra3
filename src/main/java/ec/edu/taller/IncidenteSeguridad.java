package ec.edu.taller;

public class IncidenteSeguridad {

    private String codigo;
    private String tipo;
    private String descripcion;
    private String prioridad;
    private String estado;

    public IncidenteSeguridad(String codigo, String tipo, String descripcion, String prioridad) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = "";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return codigo + " | " + tipo + " | " + prioridad + " | " + estado;
    }
}
