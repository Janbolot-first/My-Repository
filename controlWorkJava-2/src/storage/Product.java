package storage;

import exception.ProductException;
import state.ForSaleState;
import state.InStockState;
import state.SoldState;
import state.State;

public class Product {
    private String id;
    private String name;
    private double price;
    private String honoraryCode;
    private String state;
    private double initialPrice;
    private double priceStep = 100.0;
    private transient State stateObj;

    public void initState() {
        if (stateObj == null) {
            if ("for_sale".equals(state)) {
                stateObj = new ForSaleState();
                if (Double.compare(initialPrice, 0.0) == 0 && price > 0) {
                    initialPrice = price;
                }
            } else if ("sold".equals(state)) {
                stateObj = new SoldState();
            } else {
                state = "in_stock";
                stateObj = new InStockState();
            }
        }
    }

    public void startSale() {
        initState();
        try {
            stateObj.startSale(this);
        } catch (ProductException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void raisePrice() {
        initState();
        try {
            stateObj.raisePrice(this);
        } catch (ProductException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void withdraw() {
        initState();
        try {
            stateObj.withdraw(this);
        } catch (ProductException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void giveToTheWinner() {
        initState();
        try {
            stateObj.giveToTheWinner(this);
        } catch (ProductException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getHonoraryCode() {
        return honoraryCode;
    }

    public void setHonoraryCode(String honoraryCode) {
        this.honoraryCode = honoraryCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public double getInitialPrice() {
        return initialPrice;
    }

    public void setInitialPrice(double initialPrice) {
        this.initialPrice = initialPrice;
    }

    public double getPriceStep() {
        return priceStep;
    }

    public void setPriceStep(double priceStep) {
        this.priceStep = priceStep;
    }

    public State getStateObj() {
        return stateObj;
    }

    public void setStateObj(State stateObj) {
        this.stateObj = stateObj;
    }

    @Override
    public String toString() {
        String codeDisplay = (honoraryCode == null) ? "" : honoraryCode;
        return String.format("%-10s | %-20s | %-10s | %-10f | %s \n %n",
                id, name, state, price, codeDisplay);
    }
}