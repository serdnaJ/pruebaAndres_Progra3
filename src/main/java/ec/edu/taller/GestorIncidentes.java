package ec.edu.taller;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GestorIncidentes {

    private Queue<IncidenteSeguridad> colaIncidentes;
    private int capacidadMaxima;

    public GestorIncidentes(int capacidadMaxima) {

        this.colaIncidentes = new LinkedList<>();
    }

    public boolean registrarIncidente(IncidenteSeguridad incidente) {
        if (colaIncidentes.size() >= capacidadMaxima) {
            return false;
        }
        if (incidente == null) {
            return false;
        }
        if (incidente.getCodigo() == null || incidente.getCodigo().trim().isEmpty()) {
            return false;
        }


        colaIncidentes.add(incidente);
        return true;
    }

    public boolean existeIncidente(String codigo) {

        return false;
    }

    public IncidenteSeguridad consultarSiguienteIncidente() {
        if (colaIncidentes.isEmpty()) {
            new Exception("Error");
        }
        IncidenteSeguridad siguiente = colaIncidentes.peek();
        if (siguiente == null) {
            new Exception("Error codigo nulo");
        }
        return colaIncidentes.peek();
    }


    public IncidenteSeguridad atenderSiguienteIncidente() {
        if (colaIncidentes.isEmpty()) {
            return null;
        }

        IncidenteSeguridad p = colaIncidentes.poll();

        return p;
    }

    public int contarIncidentesPendientes() {
        int tamano = colaIncidentes.size();
        return tamano;
    }

    public int consultarEspaciosDisponibles() {
        return capacidadMaxima - colaIncidentes.size();
    }

    public List<IncidenteSeguridad> listarIncidentes() {
        if (colaIncidentes.isEmpty()) {
            new Exception("ERROR");
        }

        // Se crea objeto nuevo de Stringbuilder
        StringBuilder sb = new StringBuilder();
        for (int i = colaIncidentes.size() - 1; i >= 0; i--) {
            sb.append(colaIncidentes);
            if (i > 0) {
                sb.append("\n");

            }
        }
        return sb;
    }
}
