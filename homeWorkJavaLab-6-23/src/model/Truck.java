package model;

import exception.TruckException;
import state.State;

public class Truck {

    private int id;
    private String name;
    private String driver;
    private String state;
    private transient State stateObj;

    public void startDriving() {
        try {
            stateObj.startDriving(this);
        } catch (TruckException e) {
            System.out.println("Грузовик уже в пути");
        }
    }

    public void changeDriver() {
        try {
            stateObj.startDriving(this);
        } catch (TruckException e) {
            e.printStackTrace();
        }
    }

    public void startRepair() {
        try {
            stateObj.startDriving(this);
        } catch (TruckException e) {
            e.printStackTrace();
        }
    }

    public void setStateObj(State stateObj) {
        this.stateObj = stateObj;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", driver='" + driver + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
