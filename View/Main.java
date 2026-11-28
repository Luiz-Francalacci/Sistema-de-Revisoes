package View;

import Controller.ControleOficina;
import Model.Carro;
import Model.Mecanico;
import Model.OrdemServico;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ControleOficina oficina = new ControleOficina();
        Scanner teclado = new Scanner(System.in);
        
        int opcao = 0;

        while(opcao != 11){
            System.out.println(
                "SISTEMA OFICINA" +
                "\n 1. Cadastrar Cliente\n" +
                "\n 2. Cadastrar Carro" + 
                "\n 3. Cadastrar Mecanico" +
                "\n 4. Abrir Ordem de Servico" +
                "\n 5. Fechar Ordem de Servico" +
                "\n 6. Ver Ordens Abertas" +
                "\n 7. Adicionar Peca a Ordem" +
                "\n 8. Lista de Revisoes Vencidas ou Proximas" +
                "\n 9. Ver Historico do Carro" +
                "\n 10. Consultar Carros por Cliente" +
                "\n 11. Sair "
            );

            opcao = Integer.parseInt(teclado.nextLine());

            switch (opcao) {
                case 1:
                    System.out.println("Insira os dados a seguir:");
                    System.out.print("CPF: ");
                    String cpf = teclado.nextLine();
                    System.out.print("Nome: ");
                    String nome = teclado.nextLine();
                    System.out.print("Email: ");
                    String email = teclado.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = teclado.nextLine();
                    try {
                        oficina.cadastrarCliente(cpf, nome, email, telefone);
                        System.out.println("Cliente cadastrado com sucesso.");
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("Insira os dados a seguir:");
                    oficina.mostrarClientes();
                    System.out.println("Insira o CPF do cliente o qual voce quer cadastrar o carro");
                    cpf = teclado.nextLine();
                    System.out.println("Insira o modelo do carro");
                    String modelo = teclado.nextLine();
                    System.out.println("Insira a fabricante do carro");
                    String fabricante = teclado.nextLine();
                    System.out.println("Insira o ano do carro");
                    int ano = Integer.parseInt(teclado.nextLine());
                    System.out.println("Insira a placa do carro");
                    String placa = teclado.nextLine();
                    System.out.println("Insira a Quilometragem do carro");
                    int quilometragem = Integer.parseInt(teclado.nextLine());
                    try {
                        oficina.cadastrarCarro(cpf, placa, modelo, fabricante, ano, quilometragem);
                        System.out.println("Carro cadastrado com sucesso.");
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Insira os dados a seguir:");
                    System.out.print("Nome: ");
                    nome = teclado.nextLine();
                    System.out.print("Email: ");
                    email = teclado.nextLine();
                    System.out.print("Telefone: ");
                    telefone = teclado.nextLine();
                    try {
                        oficina.cadastrarMecanico(nome, email, telefone);
                        System.out.println("Mecanico cadastrado com sucesso.");
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Insira os dados da ordem:");
                    System.out.print("Descricao: ");
                    String descricao = teclado.nextLine();
                    oficina.mostrarMecanicos();
                    System.out.print("Nome do mecanico: ");
                    String nomeMecanico = teclado.nextLine();
                    System.out.print("Preco do servico: ");
                    float precoServico = Float.parseFloat(teclado.nextLine());
                    System.out.print("Placa do carro: ");
                    placa = teclado.nextLine();
                    System.out.print("E revisao? (true/false): ");
                    boolean revisao = Boolean.parseBoolean(teclado.nextLine());
                    System.out.print("Data de inicio (AAAA-MM-DD) do servico: ");
                    LocalDate dataInicio = LocalDate.parse(teclado.nextLine());
                    try {
                        Mecanico mecanico = oficina.buscarMecanico(nomeMecanico);
                        OrdemServico ordem = oficina.abrirOrdemServico(
                            descricao, mecanico, precoServico, placa, revisao, dataInicio
                        );
                        System.out.println("Ordem aberta com sucesso. Numero: " + ordem.getNumeroOrdem());
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("Numero da ordem: ");
                    int numeroOrdem = Integer.parseInt(teclado.nextLine());
                    System.out.print("Nova quilometragem: ");
                    int kmNovo = Integer.parseInt(teclado.nextLine());
                    System.out.print("Data de encerramento do servico (AAAA-MM-DD): ");
                    LocalDate dataFim = LocalDate.parse(teclado.nextLine());
                    try {
                        OrdemServico ordemFechada = oficina.fechaOrdem(numeroOrdem, kmNovo, dataFim);
                        System.out.println("Ordem fechada. Total: R$ " + ordemFechada.getTotal());
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    boolean temAberta = false;
                    for(OrdemServico ordem : oficina.getOrdensServico()){
                        if(ordem.isAberta()){
                            System.out.println(ordem.toString());
                            temAberta = true;
                        }
                    }
                    if(temAberta == false){
                        System.out.println("Nao existem ordens abertas.");
                    }
                    break;

                case 7:


                case 8:
                    List<Carro> revisoes = oficina.revisaoProximaOuVencida();
                    if(revisoes.isEmpty()){
                        System.out.println("Nao existem revisoes proximas ou vencidas.");
                    }else{
                        for(Carro carro : revisoes){
                            System.out.println(
                                carro.toString() + "\nProxima revisao: " +
                                carro.getProximaRevisao()
                            );
                        }
                    }
                    break;

                case 9:
                    System.out.print("Placa do carro: ");
                    String placaHistorico = teclado.nextLine();
                    try {
                        Carro carroHistorico = oficina.buscarCarro(placaHistorico);
                        List<OrdemServico> historico = carroHistorico.consultarHistorico();
                        if(historico.isEmpty()){
                            System.out.println("O carro nao possui ordens fechadas.");
                        }else{
                            for(OrdemServico ordem : historico){
                                System.out.println(
                                    "Ordem " + ordem.getNumeroOrdem() +
                                    " | " + ordem.getDescricao() +
                                    " | Total: R$ " + ordem.getTotal()
                                );
                            }
                        }
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 10:
                    System.out.print("CPF do cliente: ");
                    String cpfConsulta = teclado.nextLine();
                    try {
                        List<Carro> carros = oficina.buscarCliente(cpfConsulta).getCarros();
                        if(carros.isEmpty()){
                            System.out.println("O cliente nao possui carros cadastrados.");
                        }else{
                            for(Carro carro : carros){
                                System.out.println(carro);
                            }
                        }
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 11:

                    break;
            
            }
        }

        teclado.close();

    }
}
