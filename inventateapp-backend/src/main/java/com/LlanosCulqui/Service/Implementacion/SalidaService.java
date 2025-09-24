package com.LlanosCulqui.Service.Implementacion;



import com.LlanosCulqui.Model.Ingreso;
import com.LlanosCulqui.Model.Salida;
import com.LlanosCulqui.Repository.IGenericRepository;
import com.LlanosCulqui.Repository.IIngresoRepository;
import com.LlanosCulqui.Repository.ISalidaRepository;
import com.LlanosCulqui.Service.ICategoriaService;
import com.LlanosCulqui.Service.IIngresoService;
import com.LlanosCulqui.Service.ISalidaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SalidaService extends GenericService<Salida, Integer> implements ISalidaService {
    private final ISalidaRepository repo;

    @Override
    protected IGenericRepository<Salida, Integer> getRepo(){
        return repo;
    }
}
