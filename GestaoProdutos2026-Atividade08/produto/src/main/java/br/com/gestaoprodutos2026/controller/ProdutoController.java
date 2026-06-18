package br.com.gestaoprodutos2026.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.gestaoprodutos2026.exceptions.RequisicaoInvalidaException;
import br.com.gestaoprodutos2026.model.Produto;
import br.com.gestaoprodutos2026.services.ProdutoService;
import br.com.gestaoprodutos2026.services.ValidaIdService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private ValidaIdService valida;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Produto buscarPorId(@PathVariable String id) {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID não é válido");
        }
        Long idBD = valida.converterParaLong(id);
        return produtoService.buscarPorId(idBD);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Produto> buscarTodos() {
        return produtoService.buscarTodos();
    }

    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Produto criar(@RequestBody Produto produto) {
        return produtoService.criar(produto);
    }

    @PutMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Produto atualizar(@RequestBody Produto produto) {
        return produtoService.atualizar(produto);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deletar(@PathVariable String id) {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID não é válido");
        }
        Long idBD = valida.converterParaLong(id);
        produtoService.deletar(idBD);
        return ResponseEntity.noContent().build();
    }
}
