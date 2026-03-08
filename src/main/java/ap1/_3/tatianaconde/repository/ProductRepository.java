package ap1._3.tatianaconde.repository;

import ap1._3.tatianaconde.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {

    // ==============================
    // LISTAR PRODUCTOS POR ESTADO
    // ==============================
    // 1 = activos
    // 0 = inactivos
    Flux<Product> findByAvailable(Integer available);

}