
public class Main {

    public static void main(String[] args) {

        Conta cc = new Corrente();
        Conta poupanca = new Poupanca();

        cc.depositar(100);
        cc.transferir(50, poupanca);

        System.out.println("Saldo corrente: " + cc.getSaldo());
        System.out.println("Saldo poupança: " + poupanca.getSaldo());

        cc.imprimirInfoBancarios();
        poupanca.imprimirInfoBancarios();
    }
}
