package com.as.gerenciamento_projetos.controllers;

import com.as.gerenciamento_projetos.models.ProjetoModel;
import com.as.gerenciamento_projetos.services.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(name = "/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoService projetoService;

    @PostMapping
    public ResponseEntity<ProjetoModel> criar(@RequestBody ProjetoModel projetoModel) {
        ProjetoModel projeto = projetoService.criar(projetoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(projetoModel.getId())
                .toUri();
        return ResponseEntity.created(uri).body(projeto);
    }

    @GetMapping
    public ResponseEntity<List<ProjetoModel>> listar() {
        List<ProjetoModel> projetos = projetoService.listar();
        return ResponseEntity.ok().body(projetos);
    }

    @GetMapping("/{id}")
    public Optional<ProjetoModel> buscarId(@PathVariable Long id) {
        return projetoService.buscarId(id);
    }

    @PutMapping("/{id}")
    public ProjetoModel atualizar(@PathVariable Long id, @RequestBody ProjetoModel projetoModel) {
        return projetoService.atualizar(id, projetoModel);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        projetoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
