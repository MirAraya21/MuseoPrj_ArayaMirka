/**
 * Clase que representa una persona que puede adquirir los boletos de museo
 * @autor Mirka Araya
 * @version 1.0
 */
public class Persona
{
    /** nombre de la persona */
    private String nombre;
    
    /** identificación de la persona */
    private String identificacion;
    
    /** boleto asignado a la persona */
    private BoletoMuseo miBoleto;
    
    /**
     * Método constructor de la clase Persona que recibe nombre e identificación
     * 
     * @param nombre el nombre de la persona
     * @param ident la identificación de la persona
     */
    public Persona(String nombre, String ident)
    {
        this(nombre);
        identificacion = ident;
    }
    
    /**
     * Método constructor de la clase Persona que solo recibe el nombre
     * 
     * @param nombre el nombre de la persona
     */
    public Persona(String nombre)
    {
        this.nombre = nombre;
    }
    
    /**
     * Establece la identificación de la persona
     * 
     * @param pIdentificación es la nueva identificación de la persona
     */
    public void setIdentificacion(String pIdentificacion)
    {
        identificacion = pIdentificacion;
    }
    
    /**
     * Asigna un boleto a la persona
     * 
     * @param pMiBoleto el boleto a asignar
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto)
    {
        miBoleto = pMiBoleto;
    }
    
    /**
     * Consulta el número de boleto asignado a la persona
     * 
     * @return número del boleto asignado o -1 si no hay boleto asignado 
     */
    public int consultarMiNumeroDeBoleto()
    {
        return miBoleto.getNumeroBoleto();
    }
    
    /**
     * Devuelve en String el estado completo de la persona
     * 
     * @return String con los detalles de la persona y su boleto asignado
     */
    public String toString()
    {
        String msg = "Persona\n";
        msg += "Nombre: " + nombre + "\n";
        msg += "Identificación: " + identificacion + "\n";
        if (miBoleto != null)
        {
            msg += "Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
        } else {
            msg += "Boleto asignado: (ninguno)\n";
        }
        return msg;
    }
}