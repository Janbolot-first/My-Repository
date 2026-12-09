package state;

import exception.ProductException;
import storage.Product;

public class SoldState implements State {

    @Override
    public void startSale(Product product) throws ProductException {
        throw new ProductException("Нельзя начать продажу, так как товар уже продан.");
    }

    @Override
    public void raisePrice(Product product) throws ProductException {
        throw new ProductException("Нельзя повысить стоимость, так как товар уже продан.");
    }

    @Override
    public void withdraw(Product product) throws ProductException {
        throw new ProductException("Нельзя снять с торгов, так как товар уже продан.");
    }

    @Override
    public void giveToTheWinner(Product product) throws ProductException {
        throw new ProductException("Нельзя выдать покупателю, так как товар уже выдан.");
    }
}