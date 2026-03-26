package main.java.br.com.ggutierrez.services;

import main.java.br.com.ggutierrez.exception.TipoChaveNaoEncontradaException;
import main.java.br.com.ggutierrez.services.generics.IGenericService;
import main.java.domain.Cliente;

public interface IClienteService extends IGenericService<Cliente> {

Boolean salvar(Cliente cliente) throws TipoChaveNaoEncontradaException;

Cliente buscarPorCpf(Long cpf);

void excluir(Long cpf);

void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException;

}
