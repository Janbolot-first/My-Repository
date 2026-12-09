package state;

import exception.ProductException;
import storage.Product;

public class InStockState implements State {

    @Override
    public void startSale(Product product) {
        product.setInitialPrice(product.getPrice());
        product.setState("for_sale");
        product.setStateObj(new ForSaleState());
        System.out.println("Товар успешно выставлен на торги (состояние: for_sale).");
    }

    @Override
    public void raisePrice(Product product) throws ProductException {
        throw new ProductException("Товар еще не участвует в торгах.");
    }

    @Override
    public void withdraw(Product product) throws ProductException {
        throw new ProductException("Нельзя снять с торгов товар, который в них не участвует.");
    }

    @Override
    public void giveToTheWinner(Product product) throws ProductException {
        throw new ProductException("Нельзя отдать товар сразу со склада.");
    }
}