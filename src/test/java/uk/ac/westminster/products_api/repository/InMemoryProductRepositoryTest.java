package uk.ac.westminster.products_api.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    private Product newNotes() {
        return new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product notes = newNotes();

        Product saved = repository.save(notes);

        assertNotNull(saved.getId());
        assertSame(notes, repository.findById(saved.getId()).get());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        assertTrue(repository.findById(9999L).isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        Product saved = repository.save(newNotes());

        repository.delete(saved.getId());

        assertTrue(repository.findById(saved.getId()).isEmpty());
    }

    @Test
    void shouldIncludeSavedProductInFindAll() {
        Product saved = repository.save(newNotes());

        assertTrue(repository.findAll().contains(saved));
    }
}