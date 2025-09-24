package com.LlanosCulqui.Controller;

import com.LlanosCulqui.Model.Categoria;
import com.LlanosCulqui.Model.Proveedor;
import com.LlanosCulqui.dto.ProductoDTO;
import com.LlanosCulqui.Model.Producto;
import com.LlanosCulqui.Service.IProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final IProductoService service;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> findAll() throws Exception {
        List<ProductoDTO> list = service.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> findById(@PathVariable("id") Integer id) throws Exception {
        Producto obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> save(@Valid @RequestBody ProductoDTO dto) throws Exception {
        Producto newProducto = convertToEntity(dto, new Producto()); // crear nuevo
        Producto saved = service.save(newProducto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId_producto())
                .toUri();
        return ResponseEntity.created(location).body(convertToDTO(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> update(@Valid @RequestBody ProductoDTO dto, @PathVariable("id") Integer id) throws Exception {
        Producto existing = service.findById(id); // traer el producto existente
        Producto updated = service.update(convertToEntity(dto, existing), id); // actualizar solo campos enviados
        return ResponseEntity.ok(convertToDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // --- Métodos auxiliares ---
    private ProductoDTO convertToDTO(Producto obj) {
        ProductoDTO dto = new ProductoDTO();

        dto.setIdProducto(obj.getId_producto());
        dto.setNombre(obj.getNombre());
        dto.setDescripcion(obj.getDescripcion());
        dto.setCodigoBarra(obj.getCodigo_barra());
        dto.setPrecioCompra(obj.getPrecio_compra());
        dto.setPrecioVenta(obj.getPrecio_venta());
        dto.setStockActual(obj.getStock_actual());
        dto.setStockMinimo(obj.getStock_minimo());
        dto.setEstado(obj.getEstado());

        if (obj.getProveedor() != null) {
            dto.setIdProveedor(obj.getProveedor().getId_proveedor());
        }
        if (obj.getCategoria() != null) {
            dto.setIdCategoria(obj.getCategoria().getId_categoria());
        }

        return dto;
    }

    private Producto convertToEntity(ProductoDTO dto, Producto producto) {
        // Actualiza solo campos no nulos
        if(dto.getNombre() != null) producto.setNombre(dto.getNombre());
        if(dto.getDescripcion() != null) producto.setDescripcion(dto.getDescripcion());
        if(dto.getCodigoBarra() != null) producto.setCodigo_barra(dto.getCodigoBarra());
        if(dto.getPrecioCompra() != null) producto.setPrecio_compra(dto.getPrecioCompra());
        if(dto.getPrecioVenta() != null) producto.setPrecio_venta(dto.getPrecioVenta());
        if(dto.getStockActual() != null) producto.setStock_actual(dto.getStockActual());
        if(dto.getStockMinimo() != null) producto.setStock_minimo(dto.getStockMinimo());
        if(dto.getEstado() != null) producto.setEstado(dto.getEstado());

        if(dto.getIdProveedor() != null) {
            Proveedor proveedor = new Proveedor();
            proveedor.setId_proveedor(dto.getIdProveedor());
            producto.setProveedor(proveedor);
        }

        if(dto.getIdCategoria() != null) {
            Categoria categoria = new Categoria();
            categoria.setId_categoria(dto.getIdCategoria());
            producto.setCategoria(categoria);
        }

        return producto;
    }
}
