package state;

import exception.TruckException;
import model.Truck;

public class OnRepair implements State{
    @Override
    public void startDriving(Truck truck) {

    }

    @Override
    public void changeDriver(Truck truck) throws TruckException {
        System.out.println("Не возможно сменить водителя в пути");
        throw new TruckException("Не возможно сменить водителя в пути");
    }

    @Override
    public void startRepair(Truck truck) throws TruckException{
        System.out.println("Грузовик уже в ремонте");
        throw new TruckException("Грузовик уже в ремонте");
    }
}
