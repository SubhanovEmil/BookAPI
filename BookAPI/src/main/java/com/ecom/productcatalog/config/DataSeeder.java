package com.ecom.productcatalog.config;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Clear all existing data
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        // Create categories
        Category detective = new Category();
        detective.setName("Detective");

        Category fantasy = new Category();
        fantasy.setName("Fantasy");

        Category thriller = new Category();
        thriller.setName("thriller");

        Category philosophy = new Category();
        philosophy.setName("Philosophy");

        Category educational = new Category();
        educational.setName("Educational");

        categoryRepository.saveAll(Arrays.asList(detective, fantasy, thriller, philosophy, educational));
        // Create products
        Product sherlock_holmes_thob = new Product();
        sherlock_holmes_thob.setName("Sherlock Holmes and the hound of Baskervilles");
        sherlock_holmes_thob.setDescription("Arthur Conan Doyle");
        sherlock_holmes_thob.setImageUrl("https://placehold.co/120x280");
        sherlock_holmes_thob.setPrice(23.99);
        sherlock_holmes_thob.setCategory(detective);

        Product sherlock_holmes_atds = new Product();
        sherlock_holmes_atds.setName("Sherlock Holmes and the Duke's son");
        sherlock_holmes_atds.setDescription("Arthur Conan Doyle");
        sherlock_holmes_atds.setImageUrl("https://placehold.co/120x280");
        sherlock_holmes_atds.setPrice(17.99);
        sherlock_holmes_atds.setCategory(detective);

        Product death_on_the_nile = new Product();
        death_on_the_nile.setName("Death on the Nile");
        death_on_the_nile.setDescription("Agatha Christie");
        death_on_the_nile.setImageUrl("https://placehold.co/120x280");
        death_on_the_nile.setPrice(32.79);
        death_on_the_nile.setCategory(detective);

        Product the_witcher = new Product();
        the_witcher.setName("The Witcher");
        the_witcher.setDescription("Andrzej Sapkowski");
        the_witcher.setImageUrl("https://placehold.co/120x280");
        the_witcher.setPrice(12.99);
        the_witcher.setCategory(fantasy);

        Product the_dark_tower = new Product();
        the_dark_tower.setName("The Dark Tower");
        the_dark_tower.setDescription("Stephen King");
        the_dark_tower.setImageUrl("https://placehold.co/120x280");
        the_dark_tower.setPrice(43.00);
        the_dark_tower.setCategory(fantasy);

        Product the_caretaker = new Product();
        the_caretaker.setName("The Caretaker");
        the_caretaker.setDescription("Marcus Kliewer");
        the_caretaker.setImageUrl("https://placehold.co/120x280");
        the_caretaker.setPrice(11.69);
        the_caretaker.setCategory(thriller);

        Product why_we_remember = new Product();
        why_we_remember.setName("Why We Remember");
        why_we_remember.setDescription("Charan Ranganath");
        why_we_remember.setImageUrl("https://placehold.co/120x280");
        why_we_remember.setPrice(37.99);
        why_we_remember.setCategory(educational);

        productRepository.saveAll(Arrays.asList(sherlock_holmes_atds, sherlock_holmes_thob, death_on_the_nile, the_caretaker, the_dark_tower, the_witcher, why_we_remember));

    }
}
