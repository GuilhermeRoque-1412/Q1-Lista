
public class MainCaixaEletronico{
    public static void main(String[] args){

        //inicializa o caixa com 5 notas de R$ 10
        //inicializa o Saldo da conta com 80.00
        CaixaEletronico caixa = new CaixaEletronico(80.00, 5);

        System.out.println("\n--------------------------------------------------");

        System.out.println("\n--- Fluxo 1 : tentando sacar 100 reais mas a conta so tem 80 reais, com isso o caixa gera um alerta de saldo insuficiente.");
        try{
            caixa.sacar(100.00);
        } catch (Exception e){
            System.out.println( e.getMessage());
        }
        System.out.println("Saldo atual do cliente: R$ " + caixa.getSaldoCliente());

        System.out.println("\n--------------------------------------------------");

        System.out.println("\n--- Fluxo 2 : tentando sacar 60 reais mas o caixa tem so 5 notas de 10 , o valor e estornado para a conta do cliente imediatamente por falta de cedulas. ");
        try{
            caixa.sacar(60.00);
        } catch (Exception e){
            System.out.println();
        }
        System.out.println("Saldo final do cliente apos o estorno automatico: R$ " + caixa.getSaldoCliente());

        System.out.println("\n--------------------------------------------------");
    }
}
