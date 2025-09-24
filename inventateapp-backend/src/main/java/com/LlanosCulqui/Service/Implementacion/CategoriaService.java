package com.LlanosCulqui.Service.Implementacion;
import com.LlanosCulqui.Model.Categoria;
import com.LlanosCulqui.Repository.ICategoriaRepository;
import com.LlanosCulqui.Repository.IGenericRepository;
import com.LlanosCulqui.Service.ICategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoriaService extends GenericService<Categoria, Integer> implements ICategoriaService {
    private final ICategoriaRepository repo;

    @Override
    protected IGenericRepository<Categoria, Integer> getRepo(){
        return repo;
    }
}
