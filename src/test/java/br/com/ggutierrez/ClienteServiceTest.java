package test.java.br.com.ggutierrez;

import main.java.br.com.ggutierrez.dao.IClienteDAO;
import main.java.br.com.ggutierrez.exception.TipoChaveNaoEncontradaException;
import main.java.br.com.ggutierrez.services.ClienteService;
import main.java.br.com.ggutierrez.services.IClienteService;
import main.java.domain.Cliente;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import test.java.br.com.ggutierrez.dao.ClienteDaoMock;

import java.util.Collection;

public class ClienteServiceTest {

    private IClienteService clienteService;

    private Cliente cliente ;

    public ClienteServiceTest() {
        IClienteDAO dao = new ClienteDaoMock();
        clienteService = new ClienteService(dao);

    }

    @Before
    public void init() throws TipoChaveNaoEncontradaException {
        cliente = new Cliente();
        cliente.setCpf(1234567892L);
        cliente.setNome("Gustavo");
        cliente.setCidade("Campo Grande");
        cliente.setEnd("Rua 1");
        cliente.setEstado("Ms");
        cliente.setNumero(67);
        cliente.setTel(67999999999L);
        clienteService.salvar(cliente);
    }

    @Test
    public void pesquisarCliente(){
        Cliente clienteConsultado = clienteService.buscarPorValor(cliente.getCpf());
        Assert.assertNotNull(clienteConsultado);

    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException {
        Cliente novoCliente = new Cliente();
        novoCliente.setCpf(9999999999L);
        novoCliente.setNome("Outro Cliente");
        Boolean retorno = clienteService.salvar(novoCliente);
        Assert.assertTrue(retorno);
    }


    @Test
    public void excluirCliente() {
        clienteService.excluir(cliente.getCpf());
        Cliente clienteConsultado = clienteService.buscarPorValor(cliente.getCpf());
        Assert.assertNull(clienteConsultado);
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException {
        cliente.setNome("Gustavo Guti");
        clienteService.alterar(cliente);

        Assert.assertEquals("Gustavo Guti", cliente.getNome());
    }

    @Test
    public void buscarTodos() {
        Collection<Cliente> clientes = clienteService.buscarTodos();
        Assert.assertNotNull(clientes);
        Assert.assertFalse(clientes.isEmpty()); // ← garante que tem ao menos o cliente do @Before
    }

}
