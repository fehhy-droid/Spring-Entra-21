package br.com.senac.projeto_spring_aula.Atividade;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtoatv")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoRepository repository;

    @PostMapping
    public ProdutoEntity criar(@Valid @RequestBody ProdutoDTO dto){

        ProdutoEntity produto = new ProdutoEntity();

        produto.setNome(dto.name());
        produto.setPreco(dto.preco());
        produto.setQuantidadeEstoque(dto.quantidadeEstoque());
        produto.setStatus(ProdutoStatus.DISPONIVEL);

        return repository.save(produto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoEntity> buscarPorId(@PathVariable("id") Long id) {

        Optional<ProdutoEntity> produto = repository.findById(id);

        if (produto.isPresent()) {
            return ResponseEntity.ok(produto.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<ProdutoEntity>> listar() {

        List<ProdutoEntity> produtos = repository.findAll();

        return ResponseEntity.ok(produtos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) {

        Optional<ProdutoEntity> produto = repository.findById(id);

        if (produto.isPresent()) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/reabastecer/{id}")
    public ResponseEntity<ProdutoEntity> reabastecer(
            @PathVariable Long id,
            @RequestParam Integer quantidade) {

        Optional<ProdutoEntity> produto = repository.findById(id);

        if (produto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        ProdutoEntity produtoEntity = produto.get();
        if ((quantidade + produtoEntity.getQuantidadeEstoque()) < 0){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        produtoEntity.setQuantidadeEstoque(
                produtoEntity.getQuantidadeEstoque() + quantidade
        );

        if (produtoEntity.getQuantidadeEstoque() > 0) {
            produtoEntity.setStatus(ProdutoStatus.DISPONIVEL);
        } else {
            produtoEntity.setStatus(ProdutoStatus.INDISPONIVEL);
        }

        repository.save(produtoEntity);

        return ResponseEntity.ok(produtoEntity);
    }
    @PatchMapping("/teste")
    public String teste() {
        return "PATCH OK";
    }
}
