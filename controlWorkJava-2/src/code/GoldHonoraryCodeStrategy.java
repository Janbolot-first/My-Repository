package code;

import storage.Product;

public class GoldHonoraryCodeStrategy implements HonoraryCodeStrategy {
    @Override
    public String generateCode(Product product, CodeGenerator generator) {
        return generator.makeCode("Gold-" + product.getId());
    }
}