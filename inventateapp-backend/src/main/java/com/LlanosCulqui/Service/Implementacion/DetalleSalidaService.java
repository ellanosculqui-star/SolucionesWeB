package com.LlanosCulqui.Service.Implementacion;

import com.LlanosCulqui.Model.Detalle_ingreso;
import com.LlanosCulqui.Model.Detalle_salida;
import com.LlanosCulqui.Repository.IDetalleIngresoRepository;
import com.LlanosCulqui.Repository.DetalleSalidaRepository;
import com.LlanosCulqui.Repository.IGenericRepository;
import com.LlanosCulqui.Service.IDetalleIngresoService;
import com.LlanosCulqui.Service.IdetalleSalidaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DetalleSalidaService extends GenericService<Detalle_salida, Integer> implements IdetalleSalidaService {
    private final DetalleSalidaRepository repo;

    @Override
    protected IGenericRepository<Detalle_salida, Integer> getRepo(){
        return repo;
    }
}
