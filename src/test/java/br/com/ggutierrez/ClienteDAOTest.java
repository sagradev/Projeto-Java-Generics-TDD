package test.java.br.com.ggutierrez;

import main.java.br.com.ggutierrez.dao.ClienteDAO;
import main.java.br.com.ggutierrez.dao.IClienteDAO;
import main.java.br.com.ggutierrez.exception.TipoChaveNaoEncontradaException;
import main.java.domain.Cliente;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import test.java.br.com.ggutierrez.dao.ClienteDaoMock;

public class ClienteDAOTest {

    private IClienteDAO clienteDao ;

    private Cliente cliente ;

    public ClienteDAOTest() {
        clienteDao = new ClienteDaoMock();
    }

    @Before
    public void init() throws TipoChaveNaoEncontradaException{
        cliente = new Cliente();
        cliente.setCpf(1234567892L);
        cliente.setNome("Gustavo");
        cliente.setCidade("Campo Grande");
        cliente.setEnd("Rua 1");
        cliente.setEstado("Ms");
        cliente.setNumero(67);
        cliente.setTel(67999999999L);
        clienteDao.cadastrar(cliente);
    }

    @Test
    public void pesquisarCliente(){
        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());

        Assert.assertNotNull(clienteConsultado);
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException {
        Cliente novoCliente = new Cliente();
        novoCliente.setCpf(9999999999L);
        novoCliente.setNome("Outro Cliente");
        Boolean retorno = clienteDao.cadastrar(novoCliente);
        Assert.assertTrue(retorno);
    }


    @Test
    public void excluirCliente(){
        clienteDao.excluir(cliente.getCpf());
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException{
        cliente.setNome("Gustavo Guti");
        clienteDao.alterar(cliente);

        Assert.assertEquals("Gustavo Guti", cliente.getNome());
    }
}
