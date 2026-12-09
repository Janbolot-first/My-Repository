package code;

import storage.Product;

public class BronzeHonoraryCodeStrategy implements HonoraryCodeStrategy {
    @Override
    public String generateCode(Product product, CodeGenerator generator) {
        return generator.makeCode("Bronze-" + product.getId());
    }
}