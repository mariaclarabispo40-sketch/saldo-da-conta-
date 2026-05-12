
public class conta {
    private  int numero;
    private String titular;
    private double saldo;

    public int getNumero() {
        return numero;
    }
    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Dinherio Depositado com susseso!");
    }
    public void sacar(double valor) {

        if(valor <= this.saldo) {
            this.saldo = valor;
            System.out.println("Dinheiro saquado com susseso!");
        }
        else {
            System.err.println("saque nao realizado");
        }
        
    }

        
    }