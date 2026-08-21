package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class StorageService {

    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        products = new ConcurrentHashMap<>();
        articles = new ConcurrentHashMap<>();
        loadTestData();
    }

    public Collection<Product> getAllProducts() {
        return Collections.unmodifiableCollection(products.values());
    }

    public Collection<Article> getAllArticles() {
        return Collections.unmodifiableCollection(articles.values());
    }

    public Collection<Searchable> getAllSearchable() {
        Collection<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(articles.values());
        return Collections.unmodifiableCollection(all);
    }
    private void loadTestData() {
        Product product1 = new SimpleProduct(
                UUID.randomUUID(),
                "Ноутбук Pro",
                99990.0,
                true
        );
        Product product2 = new SimpleProduct(
                UUID.randomUUID(),
                "Мышь беспроводная",
                2490.0,
                false
        );
        Product product3 = new SimpleProduct(
                UUID.randomUUID(),
                "Клавиатура механическая",
                7990.0,
                true
        );

        products.put(product1.getId(), product1);
        products.put(product2.getId(), product2);
        products.put(product3.getId(), product3);

        Article article1 = new Article(
                UUID.randomUUID(),
                "Как выбрать ноутбук",
                "В этой статье разберём основные характеристики ноутбуков: процессор, оперативная память, тип матрицы и т.д."
        );
        Article article2 = new Article(
                UUID.randomUUID(),
                "Основы работы с Java Stream API",
                "Stream API — мощный инструмент для обработки коллекций. Рассмотрим основные операции: filter, map, reduce и другие."
        );

        articles.put(article1.getId(), article1);
        articles.put(article2.getId(), article2);
    }
}
