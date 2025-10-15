// src/main/java/DOARC/mvc/controller/DoadorController.java

package DOARC.mvc.controller;

import DOARC.mvc.dao.DoadorDAO;
import DOARC.mvc.model.Doador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/doadores")
public class DoadorController {

    @Autowired
    private DoadorDAO doadorDAO;

    @GetMapping
    public ResponseEntity<List<Doador>> listarTodos() {
        List<Doador> doadores = doadorDAO.findAll();
        return ResponseEntity.ok(doadores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doador> buscarPorId(@PathVariable Long id) {
        Doador doador = doadorDAO.findById(id).orElse(null);
        if (doador != null) {
            // Se o objeto não é nulo, retorna 200 OK com o Doador.
            return ResponseEntity.ok(doador);
        } else {
            // Se o objeto é nulo, retorna 404 NOT FOUND.
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Doador> criarDoador(@RequestBody Doador doador) {
        Doador novoDoador = doadorDAO.save(doador);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoDoador);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doador> atualizarDoador(@PathVariable Long id, @RequestBody Doador dadosDoDoador) {
        if (!doadorDAO.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        dadosDoDoador.setId(id);
        Doador doadorAtualizado = doadorDAO.save(dadosDoDoador);

        return ResponseEntity.ok(doadorAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirDoador(@PathVariable Long id) {
        if (!doadorDAO.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        doadorDAO.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}