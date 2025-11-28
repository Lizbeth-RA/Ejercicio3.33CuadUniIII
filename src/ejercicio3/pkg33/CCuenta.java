package ejercicio3.pkg33;

/**
 * Sub clase CCuentaAhorro de la super clase CCuenta
 * Lizbeth Rodriguez Avelar
 */
public class CCuenta 
{
    // campos
    private String nombre;
    private String cuenta;
    private double saldo; 

    // Constructor
    public CCuenta(String nombre, String cuenta, double saldoInicial) 
    {
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.saldo = saldoInicial;
    }

    // Getters y Setters
    public String getNombre() 
    { 
        return nombre;
    }
    public String getCuenta() 
    { 
        return cuenta;
    }
    public double getSaldo() { return saldo; } 
    
    public void setSaldo(double nuevoSaldo) 
    {
        this.saldo = nuevoSaldo;
    }

    // Método para Depositar (con validación)
    public boolean depositar(double cantidad) 
    {
        if (cantidad <= 0)
        {
            System.out.println("ERROR: La cantidad a depositar debe ser mayor que 0.");
            return false;
        }
        // Usamos el setter para modificar el saldo
        setSaldo(getSaldo() + cantidad);
        System.out.println("Deposito exitoso. Nuevo saldo: " + getSaldo());
        return true;
    }

    // Método para Retirar (con validación)
    public boolean retirar(double cantidad) 
    {
        if (cantidad <= 0) {
            System.out.println("ERROR: La cantidad a retirar debe ser mayor que 0.");
            return false;
        }
        if (cantidad > getSaldo()) { // Usamos el getter para consultar el saldo
            System.out.println("ERROR: No tiene saldo suficiente. Saldo actual: " + getSaldo());
            return false;
        }
        // Usamos el setter para modificar el saldo
        setSaldo(getSaldo() - cantidad);
        System.out.println("Retiro exitoso. Nuevo saldo: " + getSaldo());
        return true;
    }
    
    // Consultar Saldo
    public double consultarSaldo() 
    {
        return getSaldo(); // Llama al getter del saldo
    }

    // Sobrescribir toString()
    @Override
    public String toString() 
    {
        return "\n" + "=== Datos de la Cuenta ===\n" + "Propietario: " + nombre + "\n" + "Numero de Cuenta: " + cuenta + "\n" + "Saldo Actual: $" + String.format("%.2f", getSaldo());
    }
}
