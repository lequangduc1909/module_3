package com.example.productmanager.service;

import com.example.productmanager.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements IProductService {

    private static final List<Product> productList = new ArrayList<>();

    static {
        productList.add(new Product(1, "IPhone 15", 25000000,
                "Điện thoại Apple", "Apple"));

        productList.add(new Product(2, "Galaxy S24", 22000000,
                "Điện thoại Samsung", "Samsung"));

        productList.add(new Product(3, "Xiaomi 14", 15000000,
                "Điện thoại Xiaomi", "Xiaomi"));

        productList.add(new Product(4, "OPPO Reno 12", 12000000,
                "Điện thoại OPPO", "OPPO"));

        productList.add(new Product(5, "Vivo V30", 10000000,
                "Điện thoại Vivo", "Vivo"));
    }

    @Override
    public List<Product> findAll() {
        return productList;
    }

    @Override
    public void save(Product product) {
        productList.add(product);
    }

    @Override
    public Product findById(int id) {
        for (Product product : productList) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    @Override
    public void update(int id, Product product) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                productList.set(i, product);
                return;
            }
        }
    }

    @Override
    public void remove(int id) {
        Product product = findById(id);
        if (product != null) {
            productList.remove(product);
        }
    }

    @Override
    public List<Product> search(String keyword) {
        List<Product> result = new ArrayList<>();

        for (Product product : productList) {
            if (product.getName().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                result.add(product);
            }
        }

        return result;
    }
}