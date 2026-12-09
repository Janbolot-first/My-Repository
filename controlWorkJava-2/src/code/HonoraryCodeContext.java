package code;

import storage.Product;

public class HonoraryCodeContext {
    private final CodeGenerator generator = new CodeGenerator();
    private HonoraryCodeStrategy strategy;

    public void setStrategy(HonoraryCodeStrategy strategy) {
        this.strategy = strategy;
    }

    public String generateFor(Product product) {
        double price = product.getPrice();
        if (price >= 1000) {
            setStrategy(new GoldHonoraryCodeStrategy());
        } else if (price >= 500) {
            setStrategy(new SilverHonoraryCodeStrategy());
        } else {
            setStrategy((HonoraryCodeStrategy) new BronzeHonoraryCodeStrategy());
        }
        return strategy.generateCode(product, generator);
    }
}