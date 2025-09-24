package com.LlanosCulqui.Controller;

import com.LlanosCulqui.Model.Categoria;
import com.LlanosCulqui.Service.ICategoriaService;
import com.LlanosCulqui.dto.CategoriaDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/Categoria")
@RequiredArgsConstructor
public class CategoriaController {

    private final ICategoriaService service;
    private final ModelMapper modelMapper;

    // --- GET: listar todas las categorías ---
    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> findAll() throws Exception {
        List<CategoriaDTO> list = service.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
        return ResponseEntity.ok(list);
    }

    // --- GET: buscar por ID ---
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> findById(@PathVariable("id") Integer id) throws Exception {
        Categoria obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    // --- POST: crear nueva categoría ---
    @PostMapping
    public ResponseEntity<CategoriaDTO> save(@Valid @RequestBody CategoriaDTO dto) throws Exception {
        Categoria obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getId_categoria())
                .toUri();
        return ResponseEntity.created(location).body(convertToDTO(obj));
    }

    // --- PUT: actualizar categoría existente ---
    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> update(
            @Valid @RequestBody CategoriaDTO dto,
            @PathVariable("id") Integer id) throws Exception {

        Categoria obj = service.update(convertToEntity(dto, id), id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    // --- DELETE: eliminar categoría ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // --- Métodos auxiliares ---
    private CategoriaDTO convertToDTO(Categoria obj) {
        return modelMapper.map(obj, CategoriaDTO.class);
    }

    private Categoria convertToEntity(CategoriaDTO dto) {
        return modelMapper.map(dto, Categoria.class);
    }

    private Categoria convertToEntity(CategoriaDTO dto, Integer id) {
        Categoria categoria = new Categoria();
        categoria.setId_categoria(id);  // 👈 asigna el ID → evita duplicados en update
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());
        return categoria;
    }
}
