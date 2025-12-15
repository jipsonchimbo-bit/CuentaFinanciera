
package ec.edu.espoch.cuentafinanciera.cuentas;

public class CuentaFintech {
    
    protected float saldo;
    protected int numDepositos;
    protected int numRetiros;
    protected float tasaAnual;
    protected float comisionMensual;

    
    public CuentaFintech(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
        this.numDepositos = 0;
        this.numRetiros = 0;
        this.comisionMensual = 0;
    }


    public void depositar(float monto) {
        if (monto > 0) {
            saldo = saldo+ monto;
            numDepositos++;
        }
    }

    public void retirar(float monto) {
        if (monto > 0 && monto <= saldo) {
            saldo = saldo- monto;
            numRetiros++;
        } else {
            System.out.println("Retiro no valido o saldo insuficiente.");
        }
    }

    public void calcularRendimientoMensual() {
        float rendimiento = saldo * (tasaAnual / 100) / 12;
        saldo = saldo+ rendimiento;
    }

    public void corteMensual() {
        saldo = saldo - comisionMensual;
        calcularRendimientoMensual();
    }

    public void imprimir() {
        System.out.println("Saldo: $" + saldo);
        System.out.println("Comision mensual: $" + comisionMensual);
        System.out.println("Transacciones: " + (numDepositos + numRetiros));
    }
}
