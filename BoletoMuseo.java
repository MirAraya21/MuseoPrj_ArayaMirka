import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Clase que representa un boleto de museo
 * @autor Mirka Araya
 * @version 1.0
 */
public class BoletoMuseo
{
    /** precio del boleto*/
    private double precio;
    
    /** número único de cada boleto */
    private int numeroBoleto;
    
    /** fecha de emisión del boleto*/
    private String fechaEmision;
    
    /** contador estático para asignar los números de boletos */
    private static int contador = 0;
    
    /**
     * método constructor de la clase BoletoMuseo
     * 
     * @param precio el precio del boleto
     */
    public BoletoMuseo(double precio)
    {
        this.precio = precio;
        contador ++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }
    
    /**
     * establece la fecha de emisión del boleto con formato "yyyy-MM-dd"
     * 
     * @return fecha de emisión como String
     */
    private String establecerFechaEmisionBoleto()
    {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * obtiene el contador global de los boletos creados
     * 
     * @return valor del contador
     */
    public static int getContador()
    {
        return contador;
    }
    
    /**
     * obtiene el número del boleto
     * 
     * @return número del boleto
     */
    public int getNumeroBoleto()
    {
        return numeroBoleto;
    }
    
    /**
     * obtiene el precio del boleto
     * 
     * @return precio del boleto
     */
    public double getPrecio()
    {
        return precio;
    }
    
    /**
     * Devulve en String el estado completo del boleto
     * 
     * @return String con los detalles del boleto
     */
    public String toString()
    {
        String msg = "BoletoMuseo\n";
        msg += "Número: " + numeroBoleto + "\n";
        msg += "Precio: " + precio + "\n";
        msg += "Fecha emisión: " + fechaEmision;
        return msg;
    }
}