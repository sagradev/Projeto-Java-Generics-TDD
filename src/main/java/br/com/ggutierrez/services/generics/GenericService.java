package main.java.br.com.ggutierrez.services.generics;

import main.java.br.com.ggutierrez.dao.generics.IGenericDAO;
import main.java.br.com.ggutierrez.exception.TipoChaveNaoEncontradaException;
import main.java.domain.Persistente;

import java.util.Collection;
import java.util.List;

public abstract class GenericService <T extends Persistente> implements IGenericService<T> {

    // Cada subclasse fornece seu próprio DAO
    protected abstract IGenericDAO<T> getDao();

    @Override
    public Boolean salvar(T entity) throws TipoChaveNaoEncontradaException {
        return getDao().cadastrar(entity);
    }

    @Override
    public void excluir(Long valor) {
        getDao().excluir(valor);
    }

    @Override
    public void alterar(T entity) throws TipoChaveNaoEncontradaException {
        getDao().alterar(entity);
    }

    @Override
    public T buscarPorValor(Long valor) {
        return getDao().consultar(valor);
    }

    @Override
    public Collection<T> buscarTodos() {
        return getDao().buscarTodos();
    }
}
