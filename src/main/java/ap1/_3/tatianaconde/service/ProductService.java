package ap1._3.tatianaconde.service;

import ap1._3.tatianaconde.model.Product;
import ap1._3.tatianaconde.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    // ==============================
    // LISTAR TODOS LOS PRODUCTOS
    // ==============================
    public Flux<Product> findAll(){
        return repository.findAll();
    }

    // ==============================
    // LISTAR POR ESTADO (1 activo / 0 inactivo)
    // ==============================
    public Flux<Product> findByAvailable(Integer available){
        return repository.findByAvailable(available);
    }

    // ==============================
    // CREAR PRODUCTO
    // ==============================
    public Mono<Product> save(Product product){

        // estado automático según stock
        if(product.getStock() != null && product.getStock() > 0){
            product.setAvailable(1);
        } else {
            product.setAvailable(0);
        }

        return repository.save(product);
    }

    // ==============================
    // BUSCAR POR ID
    // ==============================
    public Mono<Product> findById(String id){
        return repository.findById(id);
    }

    // ==============================
    // ELIMINAR PRODUCTO
    // ==============================
    public Mono<Void> delete(String id){
        return repository.deleteById(id);
    }

    // ==============================
    // ACTUALIZAR PRODUCTO
    // ==============================
    public Mono<Product> update(String id, Product product){

        return repository.findById(id)
                .flatMap(existingProduct -> {

                    existingProduct.setName(product.getName());
                    existingProduct.setDescription(product.getDescription());
                    existingProduct.setPrice(product.getPrice());
                    existingProduct.setStock(product.getStock());
                    existingProduct.setCategory(product.getCategory());
                    existingProduct.setBrand(product.getBrand());

                    // estado automático según stock
                    if(product.getStock() != null && product.getStock() > 0){
                        existingProduct.setAvailable(1);
                    } else {
                        existingProduct.setAvailable(0);
                    }

                    return repository.save(existingProduct);
                });
    }
}