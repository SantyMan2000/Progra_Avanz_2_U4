package ec.edu.uce.web.resource;

import java.util.List;

import ec.edu.uce.application.service.ProductoService;
import ec.edu.uce.domain.model.Producto;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/productos")
public class ProductoResource {

    @Inject
    private ProductoService productoService;

    @Path("/porId/{id1}")
    @GET
    public Producto buscarPorId(@PathParam("id1")Integer id){
        return this.productoService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public  List<Producto> buscarTodos(){
        return this.productoService.buscarTodos();
    }


    @Path("/guardar")
    @POST
    public void guardar(Producto producto){
        this.productoService.guardar(producto);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Producto producto, @PathParam("id")Integer id){
        this.productoService.actualizar(producto, id);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id")Integer id){
        this.productoService.eliminar(id);
    }
}
