
package ec.edu.espoch.cuentafinanciera;

import ec.edu.espoch.cuentafinanciera.cuentas.CuentaAhorroProgramado;
import ec.edu.espoch.cuentafinanciera.cuentas.CuentaCreditoDigital;


public class CuentaFinanciera {

    public static void main(String[] args) {
       System.out.println("PRUEBA CUENTA AHORRO PROGRAMADO ");

        CuentaAhorroProgramado ahorro = new CuentaAhorroProgramado(15000, 12);
        ahorro.imprimir();

        ahorro.retirar(1000); 

        ahorro.depositar(6000); 
        ahorro.imprimir();

        ahorro.retirar(1000);
        ahorro.retirar(1000);
        ahorro.retirar(1000);
        ahorro.retirar(1000);

        ahorro.corteMensual();
        ahorro.imprimir();

   
        System.out.println(" PRUEBA CUENTA CREDITO DIGITAL ");

        CuentaCreditoDigital credito = new CuentaCreditoDigital(5000, 10, 10000, 24);
        credito.imprimir();

        credito.retirar(8000); 
        credito.corteMensual();
        credito.depositar(2000);
        credito.imprimir();
    
    }
}
