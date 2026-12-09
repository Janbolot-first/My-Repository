package code;

import storage.Product;

public interface HonoraryCodeStrategy {
    String generateCode(Product product, CodeGenerator generator);
}