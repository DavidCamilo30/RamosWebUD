package ramos.bean;

import java.io.Serializable;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named("cdt")
@ViewScoped
public class CDT implements Serializable {

    private static final long serialVersionUID = 1L;
    private Double inversion;
    private Double interes;
    private Double plazo;
    private double ganancia;
    private double valorFuturo;
    private double impuesto;
    private double valorFinal;
    private double gananciaNeta;
    private static final double ANIO = 360;

    public CDT() {
        super();
    }

    public void calcular() {
        if (inversion == null || interes == null || plazo == null) {
            return;
        }
        // Cálculo de ganancia bruta
        ganancia = inversion * (interes / 100.0 * (plazo / ANIO));
        
        // Cálculo de impuesto (4% sobre la ganancia)
        impuesto = ganancia * 0.04;
        
        // Valor futuro antes de impuestos
        valorFuturo = inversion + ganancia;
        
        // Valor final al vencimiento (después de impuestos)
        valorFinal = valorFuturo - impuesto;
        
        // Ganancia neta (después de impuestos)
        gananciaNeta = ganancia - impuesto;
    }

    // Getters y Setters
    public Double getInversion() { return inversion; }
    public void setInversion(Double inversion) { this.inversion = inversion; }

    public Double getInteres() { return interes; }
    public void setInteres(Double interes) { this.interes = interes; }

    public Double getPlazo() { return plazo; }
    public void setPlazo(Double plazo) { this.plazo = plazo; }

    public double getGanancia() { return ganancia; }
    public void setGanancia(double ganancia) { this.ganancia = ganancia; }

    public double getValorFuturo() { return valorFuturo; }
    public void setValorFuturo(double valorFuturo) { this.valorFuturo = valorFuturo; }

    public double getImpuesto() { return impuesto; }
    public void setImpuesto(double impuesto) { this.impuesto = impuesto; }

    public double getValorFinal() { return valorFinal; }
    public void setValorFinal(double valorFinal) { this.valorFinal = valorFinal; }

    public double getGananciaNeta() { return gananciaNeta; }
    public void setGananciaNeta(double gananciaNeta) { this.gananciaNeta = gananciaNeta; }
}
