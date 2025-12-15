
package ec.edu.espoch.cuentafinanciera.cuentas;

public class CuentaAhorroProgramado extends CuentaFintech{
   
    private boolean activa;

    public CuentaAhorroProgramado(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        verificarActividad();
    }

    private void verificarActividad() {
        activa = saldo >= 20000;
    }

    @Override
    public void depositar(float monto) {
        super.depositar(monto);
        verificarActividad();
    }

    @Override
    public void retirar(float monto) {
        if (activa) {
            super.retirar(monto);
            verificarActividad();
        } else {
            System.out.println("Cuenta inactiva, no se puede retirar");
        }
    }

    @Override
    public void corteMensual() {
        if (numRetiros > 2) {
            int retirosExtra = numRetiros - 2;
            comisionMensual = comisionMensual+ retirosExtra * 1500;
        }
        super.corteMensual();
        verificarActividad();
    }

    @Override
    public void imprimir() {
        System.out.println("\n Cuenta Ahorro Programado ");
        super.imprimir();
        System.out.println("Cuenta activa: " + activa);
    }
}
