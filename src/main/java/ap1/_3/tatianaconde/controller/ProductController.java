package ap1._3.tatianaconde.controller;

import ap1._3.tatianaconde.model.Product;
import ap1._3.tatianaconde.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    // ==============================
    // LISTAR TODOS LOS PRODUCTOS
    // ==============================
    @Operation(
        summary = "Listar todos los productos",
        description = "Obtiene la lista completa de productos almacenados en la base de datos"
    )
    @GetMapping
    public Flux<Product> getAll(){
        return service.findAll();
    }

    // ==============================
    // LISTAR PRODUCTOS ACTIVOS
    // ==============================
    @Operation(
        summary = "Listar productos activos",
        description = "Obtiene los productos que están activos (available = 1)"
    )
    @GetMapping("/active")
    public Flux<Product> getActive(){
        return service.findByAvailable(1);
    }

    // ==============================
    // LISTAR PRODUCTOS INACTIVOS
    // ==============================
    @Operation(
        summary = "Listar productos inactivos",
        description = "Obtiene los productos que están inactivos (available = 0)"
    )
    @GetMapping("/inactive")
    public Flux<Product> getInactive(){
        return service.findByAvailable(0);
    }

    // ==============================
    // CREAR UN PRODUCTO
    // ==============================
    @Operation(
        summary = "Crear producto",
        description = "Crea un nuevo producto en la base de datos"
    )
    @PostMapping
    public Mono<Product> create(@RequestBody Product product){
        return service.save(product);
    }

    // ==============================
    // BUSCAR PRODUCTO POR ID
    // ==============================
    @Operation(
        summary = "Buscar producto por ID",
        description = "Obtiene un producto específico usando su identificador"
    )
    @GetMapping("/{id}")
    public Mono<Product> getById(
            @Parameter(description = "ID del producto")
            @PathVariable String id){
        return service.findById(id);
    }

    // ==============================
    // ACTUALIZAR PRODUCTO
    // ==============================
    @Operation(
        summary = "Actualizar producto",
        description = "Actualiza la información de un producto existente"
    )
    @PutMapping("/{id}")
    public Mono<Product> update(
            @Parameter(description = "ID del producto a actualizar")
            @PathVariable String id,
            @RequestBody Product product){

        return service.update(id, product);
    }

    // ==============================
    // ELIMINAR PRODUCTO
    // ==============================
    @Operation(
        summary = "Eliminar producto",
        description = "Elimina un producto de la base de datos usando su ID"
    )
    @DeleteMapping("/{id}")
    public Mono<Void> delete(
            @Parameter(description = "ID del producto a eliminar")
            @PathVariable String id){

        return service.delete(id);
    }
}