package Testes;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import Controller.ControleOficina;
import Model.Carro;
import Model.Cliente;
import Model.Mecanico;
import Model.OrdemServico;


public class TestesController {

    public ControleOficina oficina;
    public Cliente c;
    public Mecanico m;
    public OrdemServico o;
    public Carro carro;



    @BeforeEach 
    public void config(){
        oficina = new ControleOficina();
        c = oficina.cadastrarCliente("11163767802", "Carlos", "carlos@gmail.com", "44332211");
        m = oficina.cadastrarMecanico("Jorge", "jorgemec@gmail.com", "11223344");
        carro = oficina.cadastrarCarro("11163767802", "1A2B3C", "Corolla", "Toyota", 2023, 15000);
        o = oficina.abrirOrdemServico("Conserto", m, 1500, "1A2B3C", false, LocalDate.parse("2026-11-28"));
    }

    //Testes Cliente
    @Test 
    public void cadastroEBusca(){
        // Verifica se o cliente foi cadastrado e se a busca pelo CPF retorna o mesmo cliente
        assertSame(c, oficina.buscarCliente("11163767802"));
        System.out.println(oficina.buscarCliente("11163767802").toString());
    }

    @Test
    public void excecaoClienteJaCadastrado(){
        // Vefica se a excecao é lançada apos tentar registrar um cliente com o mesmo CPF de um cliente ja cadastrado
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.cadastrarCliente("11163767802", "Roberto", "rob@gmail.com", "12512"));
        System.out.println(ex.getMessage());
    }

    @Test 
    public void buscaClienteNCadastrado(){
        // Vefica se a excecao é lançada apos tentar buscar um cliente não cadastrado
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarCliente("143141"));
        System.out.println(ex.getMessage());
    }

    //Teste Mecanico
    @Test 
    public void cadastreMecERegistraInfo(){
        assertEquals(m, oficina.buscarMecanico("Jorge"));
        System.out.println(oficina.buscarMecanico("Jorge"));
    }

    @Test 
    public void mecRepetido(){
        // Vefica se a excecao é lançada apos tentar registrar um mecanico com o mesmo nome de um ja cadastrado
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.cadastrarMecanico("Jorge", "jorgemec@gmail.com", "11223344"));
        System.out.println(ex.getMessage());
    }

    @Test 
    public void buscaMecNCadastrado(){
        // Vefica se a excecao é lançada apos tentar buscar um mecanico não cadastrado
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarMecanico("Matheus"));
        System.out.println(ex.getMessage());
    }

    //Testes Carro

    @Test
    public void carroCadastradoEBuscado(){
        // Verifica se carro pode ser cadastrado e se fica atrelado ao cliente assim podendo buscalo.
        assertSame(carro, oficina.buscarCarro("1A2B3C"));
        assertTrue(c.getCarros().contains(carro));
    }

    @Test
    public void placaRepetidaNoCadastro(){
        // Verifica se lanca escecao ao tentar cadastra um carro com a mesma placa de um ja cadastrado.
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.cadastrarCarro("11163767802", "1A2B3C", "Yaris", "Toyota", 2020, 15000));
        System.out.println(ex.getMessage());
    }

    @Test
    public void cadatroParaClienteInexistente(){
        // Verifica se lanca escecao ao tentar cadastra um carro a um cliente inexistente.
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.cadastrarCarro("1345", "4F3J7H", "Yaris", "Toyota", 2020, 15000));
        System.out.println(ex.getMessage());
        
    }

    @Test
    public void buscCarroInexistente(){
        // Verifica se lanca escecao ao tentar buscar um carro n cadastrado.
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarCarro("4F3J7H"));
        System.out.println(ex.getMessage());    
    }

    //Testes Ordem de Servico

    @Test
        
    public void registraEBuscaOrdem(){
        // Verifica se a ordem foi aberta e se a busca pelo numero da ordem retorna a mesma.
        assertTrue(o.isAberta());
        System.out.println(o.getNumeroOrdem()); 
        assertSame(o, oficina.buscarOrdem(o.getNumeroOrdem()));
    }

    @Test 
    public void ordemNEncontrada(){
        // Vefica se a excecao é lançada apos tentar buscar uma ordem inexistente.
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarOrdem(1000));
        System.out.println(ex.getMessage());
        
    }

    @Test
    public void placaNExisteOrdemNCadastra(){
        // Vefica se a excecao é lançada apos tentar abrir uma ordem com uma placa não cadastrada no sistema.
        // Tambem verifica se a ordem é registrada mesmo apos o lançamento da exceção
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.abrirOrdemServico("Test", m, 10, "999", false, LocalDate.now()));
        System.out.println(ex.getMessage());
        ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarOrdem(2));
        System.out.println(ex.getMessage());
        System.out.println(oficina.getOrdensServico().toString());
    }

    @Test 
    public void fechaOrdemEKm(){
        // Vefica se a ordem é fechada e se a quilometragem e a data de fechamento é cadastrada.
        oficina.fechaOrdem(o.getNumeroOrdem(), 17000, LocalDate.parse("2026-11-29"));
        assertFalse(o.isAberta());
        assertEquals(17000, oficina.buscarCarro("1A2B3C").getQuilometragem());
        assertEquals(LocalDate.parse("2026-11-29"), o.getDataFim());
    }

    @Test
    public void mantemOrdemSeKmErrado(){
        // Vefica se a ordem é inalterada caso o km de fechamento seja menor que o de abertura da ordem.
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.fechaOrdem(o.getNumeroOrdem(), 14000, LocalDate.parse("2026-11-29")));
        System.out.println(ex.getMessage());
        assertEquals(15000, oficina.buscarCarro("1A2B3C").getQuilometragem());
        assertTrue(o.isAberta());
        assertNull(o.getDataFim());
    }

    @Test
    public void fechaOrdemFechada(){
        // Vefica se é lançada a excecao caso tente fechar uma ordem ja fechada.
        oficina.fechaOrdem(o.getNumeroOrdem(), 17000, LocalDate.parse("2026-11-29"));
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.fechaOrdem(o.getNumeroOrdem(), 17000, LocalDate.parse("2026-11-29")));
        System.out.println(ex.getMessage());
    }

    @Test
    public void fechaOrdemVerificaProximaRevisaoEQuilometragemIgual(){
        // Verifica se a proxima revisao do carro atrelado a ordem de serviço é definida para daqui um ano
        // da data de finalizaçao da revisão. Tambem verifica se da pra encerrar a ordem de servico com a quilometragem
        // do carro igual a que ele entrou no servico, ou seja, não precisaram andar com o carro na hora do servico.
        OrdemServico revisao = oficina.abrirOrdemServico("Revisao", m, 500, "1A2B3C", true, LocalDate.parse("2026-12-03"));
        oficina.fechaOrdem(revisao.getNumeroOrdem(), 15000, LocalDate.parse("2026-12-03"));
        assertEquals(LocalDate.parse("2027-12-03"), carro.getProximaRevisao());
        assertFalse(revisao.isAberta());
        System.out.println("Proxima revisao: " + carro.getProximaRevisao());
    }

    @Test 
    public void ordemFicaNoHistoricoDoCarro(){
        // Verifica se quando a ordem é fechada o filtro mostra a ordem que foi fechada e retira do filtro de ordens abertas.
        oficina.fechaOrdem(o.getNumeroOrdem(), 15000, LocalDate.parse("2026-12-03"));
        assertTrue(carro.consultarHistorico().contains(o));
        System.out.println(carro.consultarHistorico());
        assertTrue(carro.consultarOrdensAbertas().isEmpty());
    }

    @Test 
    public void revisaoProximaOuVencidaVazia(){
        // Verifica se a lista de revisoes proximas ou vencidas esta vazia com um carro ja cadastrado.
        assertTrue(oficina.revisaoProximaOuVencida().isEmpty());
    }

    @Test 
    public void revisaoProximaAparece(){
        // Verifica se a revisao que esta proxima aparece.
        Carro teste = oficina.cadastrarCarro("11163767802", "9I8U7Y", "Yaris", "Toyota", 2023, 15000);
        teste.setProximaRevisao(LocalDate.now().plusDays(5));
        System.out.println(oficina.revisaoProximaOuVencida());
        assertTrue(oficina.revisaoProximaOuVencida().contains(teste));
    }

    @Test 
    public void revisaoVencidaAparece(){
        // Verifica se a revisao vencida aparece.
        Carro teste = oficina.cadastrarCarro("11163767802", "9I8U7Y", "Yaris", "Toyota", 2023, 15000);
        teste.setProximaRevisao(LocalDate.now().minusMonths(2));
        System.out.println(oficina.revisaoProximaOuVencida());
        assertTrue(oficina.revisaoProximaOuVencida().contains(teste));

    }


}
