
package ec.edu.espoch.cuentafinanciera.cuentas;


public class CuentaCreditoDigital extends CuentaFintech{
   
    private float cupoCredito;
    private float deuda;
    private float tasaAnualDeuda;

    public CuentaCreditoDigital(float saldo, float tasaAnual, float cupoCredito, float tasaAnualDeuda) {
        super(saldo, tasaAnual);
        this.cupoCredito = cupoCredito;
        this.deuda = 0;
        this.tasaAnualDeuda = tasaAnualDeuda;
    }

    @Override
    public void retirar(float monto) {
        float limite = saldo + (cupoCredito - deuda);

        if (monto <= saldo) {
            super.retirar(monto);
        } else if (monto <= limite) {
            float diferencia = monto - saldo;
            saldo = 0;
            deuda = deuda + diferencia;
            numRetiros++;
            System.out.println("Retiro con credito; Deuda generada: $" + diferencia);
        } else {
            System.out.println("Excede el cupo disponible.");
        }
    }

    @Override
    public void depositar(float monto) {
        if (monto <= 0) return;

        if (deuda > 0) {
            if (monto <= deuda) {
                deuda = deuda - monto;
            } else {
                float sobrante = monto - deuda;
                deuda = 0;
                super.depositar(sobrante);
            }
        } else {
            super.depositar(monto);
        }
    }

    @Override
    public void corteMensual() {
        super.corteMensual();

        if (deuda > 0) {
            float interes = deuda * (tasaAnualDeuda / 100) / 12;
            deuda = deuda+ interes;
        }
    }

    @Override
    public void imprimir() {
        System.out.println("\nCuenta Credito Digital");
        System.out.println("Saldo: $" + saldo);
        System.out.println("Deuda: $" + deuda);
        System.out.println("Cupo total: $" + cupoCredito);
        System.out.println("Cupo disponible: $" + (cupoCredito - deuda));
        System.out.println("Transacciones: " + (numDepositos + numRetiros));
    }
}
