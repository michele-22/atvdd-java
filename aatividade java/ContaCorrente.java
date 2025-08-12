public class ContaCorrente extends Conta {

    @Override
    public void atualiza(double taxa) {
        this.saldo += this.saldo * taxa * 2;
    }

    @Override
    public void deposita(double valor) {
        if (valor > 0.10) {
            this.saldo += valor - 0.10;
        } else {
            System.out.println("Depósito deve ser maior que R$ 0,10 para cobrir a taxa.");
        }
    }
}
