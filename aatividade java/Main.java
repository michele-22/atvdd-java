public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente();
        ContaPoupanca cp = new ContaPoupanca();

        cc.deposita(1000.0);
        cp.deposita(1000.0);

        cc.atualiza(0.01); // taxa de 1%
        cp.atualiza(0.01); // taxa de 1%

        System.out.println("Conta Corrente - Saldo após atualização: R$ " + cc.getSaldo());
        System.out.println("Conta Poupança - Saldo após atualização: R$ " + cp.getSaldo());
    }
}
