package state;

import code.HonoraryCodeContext;
import exception.ProductException;
import storage.Product;

public class ForSaleState implements State {
    private final HonoraryCodeContext codeContext = new HonoraryCodeContext();

    @Override
    public void startSale(Product product) throws ProductException {
        throw new ProductException("Товар уже участвует в торгах.");
    }

    @Override
    public void raisePrice(Product product) {
        double updatedPrice = product.getPrice() + product.getPriceStep();
        product.setPrice(updatedPrice);
        System.out.println("Цена успешно повышена. Новая цена: " + product.getPrice());
    }

    @Override
    public void withdraw(Product product) throws ProductException {
        if (Double.compare(product.getPrice(), product.getInitialPrice()) != 0) {
            throw new ProductException("Товар уже в резерве, можно только выдать.");
        }
        product.setState("in_stock");
        product.setStateObj(new InStockState());
        System.out.println("Товар снят с торгов и возвращен на склад (состояние: in_stock).");
    }

    @Override
    public void giveToTheWinner(Product product) throws ProductException {
        if (product.getPrice() <= 0) {
            throw new ProductException("Нельзя отдать товар бесплатно.");
        }
        product.setState("sold");
        product.setStateObj(new SoldState());
        String code = codeContext.generateFor(product);
        product.setHonoraryCode(code);
        System.out.println("Товар выдан победителю по цене " + product.getPrice() + ". Почетный код: " + code);
    }
}