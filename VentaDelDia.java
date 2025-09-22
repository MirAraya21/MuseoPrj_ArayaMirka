import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa las ventas del día de boletos de museo
 * @autor Mirka Araya
 * @version 1.0
 */
public class VentaDelDia
{
    /** Fecha del día en que se realizaron las ventas */
    private String fechaDeLaVenta;
    
    /** Lista de los boletos vendidos del día */
    private List<BoletoMuseo> boletosVendidos;
    
    /**
     * Método constructor de la clase VentaDelDia
     * Inicializa la fecha de la venta y la lista de los boletos vendidos
     */
    public VentaDelDia()
    {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }
    
    /**
     * Registra un boleto vendido en la lista del día 
     * 
     * @param boleto el boleto a registrar en la venta del día
     */
    public void registrarVentaBoleto(BoletoMuseo boleto)
    {
        boletosVendidos.add(boleto);
    }
    
    /**
     * Calcula el total de la venta del día sumando los precios de los boletos vendidos
     * 
     * @return total de las ventas del día como un double
     */
    public double calcularTotalVentaDelDia()
    {
        double total = 0.0;
        for (BoletoMuseo b: boletosVendidos) 
        {
            total += b.getPrecio();
        }
        return total;
    }
    
    /**
     * Establece la fecha actual como la fecha de la venta con formato "yyyy-MM-dd"
     * 
     * @return fecha actual como String
     */
    private String establecerFechaDeLaVenta()
    {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * Devuelve el estado completo de la venta del día en String
     * 
     * @return String con el resumen detallado de las ventas del día
     */
    public String toString() 
    {
        String msg = "VentaDelDia\n";
        msg += "Fecha: " + fechaDeLaVenta + "\n";
        msg += "Cantidad de boletos: " + boletosVendidos.size() + "\n";
        msg += "Detalle:\n";
        for (BoletoMuseo b: boletosVendidos)
        {
            msg += " - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n";
        }
        msg += " Total: " + calcularTotalVentaDelDia();
        return msg;
    }
}