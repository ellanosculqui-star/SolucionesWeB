package com.LlanosCulqui.Service.Implementacion;

import com.LlanosCulqui.Model.Categoria;
import com.LlanosCulqui.Model.Detalle_ingreso;
import com.LlanosCulqui.Repository.ICategoriaRepository;
import com.LlanosCulqui.Repository.IDetalleIngresoRepository;
import com.LlanosCulqui.Repository.IGenericRepository;
import com.LlanosCulqui.Service.ICategoriaService;
import com.LlanosCulqui.Service.IDetalleIngresoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DetalleIngresoService extends GenericService<Detalle_ingreso, Integer> implements IDetalleIngresoService {
    private final IDetalleIngresoRepository repo;

    @Override
    protected IGenericRepository<Detalle_ingreso, Integer> getRepo(){
        return repo;
    }
}
