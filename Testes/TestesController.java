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
        assertSame(c, oficina.buscarCliente("11163767802"));
        System.out.println(oficina.buscarCliente("11163767802").toString());
    }

    @Test
    public void excecaoClienteJaCadastrado(){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.cadastrarCliente("11163767802", "Roberto", "rob@gmail.com", "12512"));
        System.out.println(ex.getMessage());
    }

    @Test 
    public void buscaClienteNCadastrado(){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarCliente("143141"));
        System.out.println(ex.getMessage());
    }

    //Testes Ordem de Servico

    @Test
    public void registraEBuscaOrdem(){
        assertTrue(o.isAberta());
        System.out.println(o.getNumeroOrdem()); 
        assertSame(o, oficina.buscarOrdem(1));  
    }

    @Test 
    public void ordemNEncontrada(){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.buscarOrdem(1000));
        System.out.println(ex.getMessage());
        
    }

    @Test
    public void placaNExisteOrdemNCadastra(){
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
        oficina.fechaOrdem(o.getNumeroOrdem(), 17000, LocalDate.parse("2026-11-29"));
        assertFalse(o.isAberta());
        assertEquals(17000, oficina.buscarCarro("1A2B3C").getQuilometragem());
        assertEquals(LocalDate.parse("2026-11-29"), o.getDataFim());
    }

    @Test
    public void mantemOrdemSeKmErrado(){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.fechaOrdem(o.getNumeroOrdem(), 14000, LocalDate.parse("2026-11-29")));
        System.out.println(ex.getMessage());
        assertEquals(15000, oficina.buscarCarro("1A2B3C").getQuilometragem());
        assertTrue(o.isAberta());
        assertNull(o.getDataFim());
    }

    @Test
    public void fechaOrdemFechada(){
        oficina.fechaOrdem(o.getNumeroOrdem(), 17000, LocalDate.parse("2026-11-29"));
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
            () -> oficina.fechaOrdem(o.getNumeroOrdem(), 17000, LocalDate.parse("2026-11-29")));
        System.out.println(ex.getMessage());
    }





}
