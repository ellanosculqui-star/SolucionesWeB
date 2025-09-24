package com.LlanosCulqui.Service.Implementacion;

import com.LlanosCulqui.Model.Categoria;
import com.LlanosCulqui.Model.Ingreso;
import com.LlanosCulqui.Repository.ICategoriaRepository;
import com.LlanosCulqui.Repository.IGenericRepository;
import com.LlanosCulqui.Repository.IIngresoRepository;
import com.LlanosCulqui.Service.ICategoriaService;
import com.LlanosCulqui.Service.IIngresoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IngresoService extends GenericService<Ingreso, Integer> implements IIngresoService {
    private final IIngresoRepository repo;

    @Override
    protected IGenericRepository<Ingreso, Integer> getRepo(){
        return repo;
    }
}
