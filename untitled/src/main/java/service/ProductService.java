package service;


import mode1.Product;
import repopsitoy.ProductRepository;

import java.util.Comparator;
import java.util.List;

public class ProductService {
    private ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public void addProduct(Product product) {
        repo.add(product);
    }

    public void showProducts() {
        repo.getAll().forEach(p -> System.out.println(p.getName()));
    }

    public void sortByPrice() {
        repo.getAll().sort(Comparator.comparing(Product::getPrice));
    }
    public List<Product> getAll() {
        return repo.getAll();
    }
}

