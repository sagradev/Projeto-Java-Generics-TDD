package main.java.br.com.ggutierrez.services.generics;

import main.java.br.com.ggutierrez.exception.TipoChaveNaoEncontradaException;
import main.java.domain.Persistente;

import java.util.Collection;

public interface IGenericService <T extends Persistente> {

     Boolean salvar (T entity) throws TipoChaveNaoEncontradaException;

     void excluir(Long valor);

     void alterar(T entity) throws TipoChaveNaoEncontradaException;

    T buscarPorValor(Long valor);

    Collection<T> buscarTodos();
}
