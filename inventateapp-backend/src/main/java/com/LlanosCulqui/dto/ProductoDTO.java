package com.LlanosCulqui.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductoDTO {

    private Integer idProducto;

    @NotNull
    @Size(min = 3, max = 70)
    private String nombre;

    @NotNull
    @Size(min = 3, max = 100)
    private String descripcion;

    @NotNull
    @Size(min = 5, max = 70)
    private String codigoBarra;

    @NotNull
    @Positive
    private Double precioCompra;

    @NotNull
    @Positive
    private Double precioVenta;

    @NotNull
    @Min(0)
    private Integer stockActual;

    @NotNull
    @Min(0)
    private Integer stockMinimo;

    @NotNull
    @Size(min = 2, max = 40)
    private String estado;

    @NotNull
    private Integer idProveedor;

    @NotNull
    private Integer idCategoria;
}
