package com.LlanosCulqui.Service.Implementacion;

import com.LlanosCulqui.Model.Producto;
import com.LlanosCulqui.Repository.IGenericRepository;
import com.LlanosCulqui.Service.IProductoService;
import com.LlanosCulqui.Repository.IProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductoService extends GenericService<Producto, Integer> implements IProductoService {
    private final IProductoRepository repo;

    @Override
    protected IGenericRepository<Producto, Integer> getRepo(){
        return repo;
    }
}
