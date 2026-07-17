package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.application.service.interceptors.MedirTiempo;
import ec.edu.uce.domain.model.Producto;
import ec.edu.uce.infraestructure.repository.ProductoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional


public class ProductoService {

    @Inject
    ProductoRepositoryImpl productoRepositoryImpl;

    //buscar todos
    public List<Producto> buscarTodos(){
        return productoRepositoryImpl.findAll().list();
    }

    //buscar por id
    public Producto buscarPorId(Integer id){
        return productoRepositoryImpl.findById(id);
    }

    //guardar por id
    @MedirTiempo
    public void  guardar(Producto producto){
        productoRepositoryImpl.persist(producto);
    }

    //eliminar
    public void eliminar(Integer id){
        productoRepositoryImpl.delete(buscarPorId(id));
    }

    //actualizar
    public void actualizar(Producto productoActualizado, Integer id){
        Producto productoBase = buscarPorId(id);

        productoBase.setNombre(productoActualizado.getNombre());
        productoBase.setCategoria(productoActualizado.getCategoria());
        productoBase.setPrecio(productoActualizado.getPrecio());
        productoBase.setStock(productoActualizado.getStock());
        productoBase.setId(productoActualizado.getId());
        productoBase.setFechaIngreso(productoActualizado.getFechaIngreso());
        

    }
    
}
