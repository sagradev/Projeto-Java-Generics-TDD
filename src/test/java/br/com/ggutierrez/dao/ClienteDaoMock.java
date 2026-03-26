package test.java.br.com.ggutierrez.dao;

import main.java.br.com.ggutierrez.dao.IClienteDAO;
import main.java.br.com.ggutierrez.exception.TipoChaveNaoEncontradaException;
import main.java.domain.Cliente;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClienteDaoMock implements IClienteDAO {

    private Map<Long, Cliente> mapaClientes = new HashMap<>();

    @Override
    public Boolean cadastrar(Cliente entity) throws TipoChaveNaoEncontradaException {
        if (mapaClientes.containsKey(entity.getCpf())) {
            return false;
        }
        mapaClientes.put(entity.getCpf(), entity);
        return true;
    }

    @Override
    public void excluir(Long valor) {
        mapaClientes.remove(valor);
    }

    @Override
    public void alterar(Cliente entity) throws TipoChaveNaoEncontradaException {
        mapaClientes.put(entity.getCpf(), entity);
    }

    @Override
    public Cliente consultar(Long valor) {
        return mapaClientes.get(valor);
    }

    @Override
    public Collection<Cliente> buscarTodos() {
        return mapaClientes.values();
    }
}