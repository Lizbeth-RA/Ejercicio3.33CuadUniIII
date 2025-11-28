package ejercicio3.pkg33;

/**
 * Ejercicio 3.33
 * Main de pruebas
 * Lizbeth Rodriguez Avelar
 */
public class Ejercicio333 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        System.out.println("=== PRUEBA CUENTA AHORRO ===");
        
        CCuentaAhorro ahorro = new CCuentaAhorro("Lizbeth Rodriguez", "007A", 500.00, 5.0);
        
        System.out.println(ahorro);//mostramos la informacion de cuenta de ahorro 
        
        ahorro.retirar(75.00); //hacemos un retiro
        System.out.println("Despues de retiro: " + ahorro.consultarSaldo()); // consultmos el saldo
        
        System.out.println("\n=== PRUEBA CUENTA CORRIENTE ===");
        
        CCuentaCorriente corriente = new CCuentaCorriente("Emmanuel Ponce", "008C", 15000.00, 2.0);
        System.out.println(corriente); //mostramos la informacion de cuenta corriente
        
        corriente.depositar(12000.00);  // depositamos
        System.out.println("Despues de deposito: " + corriente.consultarSaldo());// mostramos saldo despues del deposito
    }
    
}

