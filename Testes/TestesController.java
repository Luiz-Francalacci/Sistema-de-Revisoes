package Testes;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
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
        assertSame(c, oficina.buscarCliente("11163767802"));
        System.out.println(oficina.buscarCliente("11163767802").toString());
    }

    @Test
    public void excecaoClienteJaCadastrado(){
        assertThrows(IllegalArgumentException.class, 
            () -> oficina.cadastrarCliente("11163767802", "Roberto", "rob@gmail.com", "12512"));
    }

    @Test 
    public void buscaClienteNCadastrado(){
        assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarCliente("143141"));
    }

    //Testes Ordem de Servico

    @Test
    public void registraEBuscaOrdem(){
        assertTrue(o.isAberta());
        assertSame(o, oficina.buscarOrdem(1));   
    }

    @Test 
    public void ordemNEncontrada(){
        assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarOrdem(10));
    }

    @Test
    public void placaNExisteOrdemNCadastra(){
        assertThrows(IllegalArgumentException.class, 
            () -> oficina.abrirOrdemServico("Test", m, 10, "999", false, LocalDate.now()));
        assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarOrdem(2));
        System.out.println(oficina.getOrdensServico().toString());
    }




}
