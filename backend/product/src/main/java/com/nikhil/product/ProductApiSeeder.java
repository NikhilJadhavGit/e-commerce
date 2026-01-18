package com.nikhil.product;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

public class ProductApiSeeder {

    private static final String BASE_URL = "http://localhost:8081/api/v1/products";
    private static final Random RANDOM = new Random();

    private static final List<String> NAMES = List.of(
            "Mouse", "Keyboard", "Headphones", "Chair", "Watch",
            "Shoes", "Lamp", "Speaker", "Monitor", "Backpack"
    );

    private static final List<String> CATEGORIES = List.of(
            "Electronics", "Home", "Sports", "Fashion"
    );

    public static void main(String[] args) {

        RestTemplate restTemplate = new RestTemplate();

        for (int i = 1; i <= 100; i++) {

            CreateProductRequest request = new CreateProductRequest(
                    randomName(i),
                    "Auto generated product",
                    randomPrice(),
                    "INR",
                    randomCategory(),
                    true
            );

            // ---- CREATE PRODUCT (READ ID FROM BODY) ----
            ProductResponse response =
                    restTemplate.postForObject(BASE_URL, request, ProductResponse.class);

            if (response == null) {
                System.out.println("❌ Failed to create product " + i);
                continue;
            }

            Long productId = response.id;

            // ---- ADD 1–3 IMAGES ----
            int imageCount = 1 + RANDOM.nextInt(3);
            for (int j = 1; j <= imageCount; j++) {
                String imageUrl = imageUrl(productId, j);
                restTemplate.postForObject(
                        BASE_URL + "/" + productId + "/images?imageUrl={url}",
                        null,
                        Void.class,
                        imageUrl
                );
            }

            System.out.println("✅ Created product " + productId);
        }

        System.out.println("🎉 Done seeding products");
    }

    // ---------------- helpers ----------------

    private static String randomName(int i) {
        return NAMES.get(RANDOM.nextInt(NAMES.size())) + " " + i;
    }

    private static BigDecimal randomPrice() {
        return BigDecimal.valueOf(100 + RANDOM.nextInt(50_000));
    }

    private static String randomCategory() {
        return CATEGORIES.get(RANDOM.nextInt(CATEGORIES.size()));
    }

    private static String imageUrl(Long productId, int index) {
        return "https://picsum.photos/seed/product-" +
                productId + "-" + index + "/600/600";
    }

    // ---------------- minimal DTOs ----------------

    static class CreateProductRequest {
        public String name;
        public String description;
        public BigDecimal price;
        public String currency;
        public String category;
        public boolean available;

        public CreateProductRequest(
                String name,
                String description,
                BigDecimal price,
                String currency,
                String category,
                boolean available
        ) {
            this.name = name;
            this.description = description;
            this.price = price;
            this.currency = currency;
            this.category = category;
            this.available = available;
        }

        public CreateProductRequest() {}
    }

    static class ProductResponse {
        public Long id;
    }
}

