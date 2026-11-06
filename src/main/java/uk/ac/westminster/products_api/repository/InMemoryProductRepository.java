package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.*;

@Repository
public class InMemoryProductRepository  implements ProductRepository {
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
    // TODO: create your seed products here and save() each one
        save(new DigitalProduct(null, "Clean Code (E-book)", 29.99, "/downloads/clean-code.pdf", 4.2));
        save(new PhysicalProduct(null, "27-inch Monito", 24999, 5.4, "61cm x 41cm x 18cm"));
    }

    @Override
    public Product save(Product product) {
    // TODO (a): if the product has no id, give it nextId and increment
    // TODO (b): put it in the map under its id
    // TODO (c): return the product
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll() {
    // TODO: return a copy of store.values()
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
    // TODO: one line, using Optional.ofNullable
        return Optional.ofNullable(store.get(id));
    }
    @Override
    public void delete(Long id) {
    // TODO: one line
        store.remove(id);
    }
}


