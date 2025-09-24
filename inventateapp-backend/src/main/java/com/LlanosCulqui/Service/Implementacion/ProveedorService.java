package com.LlanosCulqui.Service.Implementacion;

import com.LlanosCulqui.Model.Proveedor;
import com.LlanosCulqui.Repository.IGenericRepository;
import com.LlanosCulqui.Repository.IProveedorRepository;
import com.LlanosCulqui.Service.IProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProveedorService extends GenericService<Proveedor, Integer> implements IProveedorService {
    private final IProveedorRepository repo;

    @Override
    protected IGenericRepository<Proveedor, Integer> getRepo(){
        return repo;
    }
}
