package state;

import exception.ProductException;
import storage.Product;

public interface State {
    void startSale(Product product) throws ProductException;
    void raisePrice(Product product) throws ProductException;
    void withdraw(Product product) throws ProductException;
    void giveToTheWinner(Product product) throws ProductException;
}