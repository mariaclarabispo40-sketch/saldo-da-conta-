public class progamaConta {

    public static void main(String[]args) {
        conta conta1 = new conta();
        conta1.setNumero(99999);
        conta1.setTitular("marialohany");
        conta1.depositar(2222);
        conta1.sacar(99);

        System.out.println("numero: " + conta1.getNumero());
        System.out.println("Titular: " + conta1.getTitular());
        System.out.println("Saldo: " + conta1.getSaldo());
    }
    
}

