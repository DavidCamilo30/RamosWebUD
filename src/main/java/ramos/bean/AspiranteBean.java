/**
 * Autor: David Camilo García Ramos
 */
package ramos.bean;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import ramos.modelo.Aspirante;
import ramos.modelo.AspiranteDAO;
import ramos.modelo.ProgAcad;
import java.io.Serializable;
import java.util.List;

@Named("aspiranteBean")
@SessionScoped
public class AspiranteBean implements Serializable {
    private Aspirante aspirante = new Aspirante();
    private AspiranteDAO dao = new AspiranteDAO();
    private Integer idProgramaSeleccionado;

    public String registrar() {
        if (idProgramaSeleccionado == null) return null;
        // Buscar el programa seleccionado
        for (ProgAcad p : dao.getListaProgramas()) {
            if (p.getId() == idProgramaSeleccionado) {
                aspirante.setPrograma(p);
                break;
            }
        }
        dao.agregarAspirante(aspirante);
        aspirante = new Aspirante(); // Limpiar para el siguiente registro
        idProgramaSeleccionado = null;
        return "listado"; // Navegar a listado.xhtml
    }

    public Aspirante getAspirante() { return aspirante; }
    public void setAspirante(Aspirante aspirante) { this.aspirante = aspirante; }
    public List<Aspirante> getListaAspirantes() { return dao.getListaAspirantes(); }
    public List<ProgAcad> getListaProgramas() { return dao.getListaProgramas(); }
    public Integer getIdProgramaSeleccionado() { return idProgramaSeleccionado; }
    public void setIdProgramaSeleccionado(Integer idProgramaSeleccionado) { this.idProgramaSeleccionado = idProgramaSeleccionado; }
}
