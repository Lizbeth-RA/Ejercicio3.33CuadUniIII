package ejercicio3.pkg33;

/**
 * Sub clase CCuentaCorriente de la super clase CCuenta
 * Lizbeth Rodriguez Avelar
 */
public class CCuentaCorriente extends CCuenta 
{
    private double abono;

    // Constructor
    public CCuentaCorriente(String nombre, String cuenta, double saldoInicial, double porcentajeAbono) 
    {
        super(nombre, cuenta, saldoInicial);
        this.abono = porcentajeAbono;
    }
    
    // Getter para el abono
    public double getAbono() 
    {
        return abono;
    }
    
    // Sobrescribir el método depositar para añadir el abono
    @Override
    public boolean depositar(double cantidad) 
    {
        // Validar la cantidad con la lógica de la superclase
        if (cantidad <= 0) 
        {
            System.out.println("ERROR: La cantidad a depositar debe ser mayor que 0.");
            return false;
        }
        
        // Aplicar el depósito base llamando al método de la superclase
        super.depositar(cantidad);
        
        // Lógica de la bonificación
        if (cantidad > 10000.00) 
        {
            double bonificacion = cantidad * (this.abono / 100.0);
            
            // Usamos el setter de la superclase para añadir la bonificación al saldo
            setSaldo(getSaldo() + bonificacion); 
            
            System.out.println("BONIFICACION aplicable! Abono del " + abono + "%: $" + String.format("%.2f", bonificacion));
            System.out.println("Nuevo saldo despues de bonificacion: " + getSaldo());
        }

        return true;
    }

    // Sobrescribir toString()
    @Override
    public String toString() 
    {
        return super.toString() + "\n" + "Tipo de Cuenta: Corriente\n" + "Abono por Deposito > $10000: " + abono + "%\n" + "---------------------------";
    }
}
