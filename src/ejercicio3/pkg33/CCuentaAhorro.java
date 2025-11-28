package ejercicio3.pkg33;

/**
 * Sub clase CCuentaAhorro de la super clase CCuenta
 * Lizbeth Rodriguez Avelar
 */
public class CCuentaAhorro extends CCuenta 
{
    private double cuotaMantenimiento; // Porcentaje de comisión

    // Constructor
    public CCuentaAhorro(String nombre, String cuenta, double saldoInicial, double porcentajeCuota) 
    {
        super(nombre, cuenta, saldoInicial);
        this.cuotaMantenimiento = porcentajeCuota;
        
        // Calcular y aplicar el descuento usando getSaldo() y setSaldo() de la superclase
        double saldoActual = getSaldo();
        double descuento = saldoActual * (this.cuotaMantenimiento / 100.0);
        
        setSaldo(saldoActual - descuento); // Modificar el saldo usando el Setter
        
        System.out.println(">>> Descuento por mantenimiento aplicado: $" + String.format("%.2f", descuento));
    }
    

    // Sobrescribir toString()
    @Override
    public String toString() 
    {
        return super.toString() + "\n" + "Tipo de Cuenta: Ahorro\n" + "Comision Mantenimiento: " + cuotaMantenimiento + "%\n" + "---------------------------";
    }
}

