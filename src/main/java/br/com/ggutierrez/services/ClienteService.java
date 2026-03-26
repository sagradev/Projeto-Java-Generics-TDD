package main.java.br.com.ggutierrez.services;

import main.java.br.com.ggutierrez.dao.ClienteDAO;
import main.java.br.com.ggutierrez.dao.IClienteDAO;
import main.java.br.com.ggutierrez.dao.generics.IGenericDAO;
import main.java.br.com.ggutierrez.exception.TipoChaveNaoEncontradaException;
import main.java.br.com.ggutierrez.services.generics.GenericService;
import main.java.domain.Cliente;

public class ClienteService extends GenericService<Cliente> implements IClienteService {

    private IClienteDAO clienteDAO ;

    public ClienteService(IClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }


    @Override
    protected IGenericDAO<Cliente> getDao() {
        return this.clienteDAO;
    }

    @Override
    public Boolean salvar(Cliente cliente) throws TipoChaveNaoEncontradaException {
       return clienteDAO.cadastrar(cliente);

    }

    @Override
    public Cliente buscarPorCpf(Long cpf) {

        return clienteDAO.consultar(cpf);
    }

    @Override
    public void excluir(Long cpf) {
     clienteDAO.excluir(cpf);
    }

    @Override
    public void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException{
        clienteDAO.alterar(cliente);
    }
}
