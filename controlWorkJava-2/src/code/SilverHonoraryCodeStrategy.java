package code;

import storage.Product;

public class SilverHonoraryCodeStrategy implements HonoraryCodeStrategy {
    @Override
    public String generateCode(Product product, CodeGenerator generator) {
        return generator.makeCode("Silver-" + product.getId());
    }
}