package storage;

import com.google.gson.Gson;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ProductStorage {
    private final Path filePath;
    private final Product[] goods;

    public ProductStorage(String filePath) {
        this.filePath = Paths.get(filePath);
        Gson gson = new Gson();
        Product[] loaded;

        try {
            String json = Files.readString(this.filePath);
            loaded = gson.fromJson(json, Product[].class);
            if (loaded == null) {
                loaded = new Product[0];
            }
            for (Product product : loaded) {
                product.initState();
            }
        } catch (Exception e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            loaded = new Product[0];
        }

        this.goods = loaded;
    }

    public Product[] getGoods() {
        return goods;
    }

    public void saveToFile() {

    }
}