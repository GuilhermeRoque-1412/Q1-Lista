public class CaixaEletronico {
    private double saldoCliente;
    private int quantidadeNotasDe10;
    public CaixaEletronico(double saldoInicial, int notasDe10Iniciais) {
        this.saldoCliente = saldoInicial;
        this.quantidadeNotasDe10 = notasDe10Iniciais;
    }
    public void sacar(double valor) throws SaldoInsuficiente, FaltaDeCedulas{
        System.out.println(String.format("\n--- Iniciando tentativa de saque de: R$ %.2f ---", valor));

        if (valor > this.saldoCliente) {
            throw new SaldoInsuficiente("Erro: Saldo Insuficiente na conta do cliente."); //verifica o Saldo da conta
        }

        this.saldoCliente -= valor;
        System.out.println("Saldo debitado com sucesso. Processando cedulas...");  //saldo sendo debitado


        try {
            int notasNecessarias = (int) (valor / 10);
            if (notasNecessarias > this.quantidadeNotasDe10){
                throw new FaltaDeCedulas(" Falta de Cedulas no caixa eletronico para esta operacao.");            //verificacao das Cedulas no caixa eletronico
            }
            this.quantidadeNotasDe10 -= notasNecessarias;
            System.out.println("Saque efetuado com sucesso!, Retire seu dinheiro.");
        } catch (FaltaDeCedulas e){
            this.saldoCliente += valor;
            System.out.println("ALERTA DE ERRO: " + e.getMessage());
            System.out.println("Operacao cancelada, Valor estornado para a conta do cliente.");
            throw e;
        }
    }

    public double getSaldoCliente(){
        return saldoCliente;
    }

    public void setSaldoCliente(double saldoCliente){
        this.saldoCliente = saldoCliente;
    }

    public int getQuantidadeNotasDe10(){
        return quantidadeNotasDe10;
    }
    public void setQuantidadeNotasDe10(int quantidadeNotasDe10){
        this.quantidadeNotasDe10 = quantidadeNotasDe10;
    }
}
