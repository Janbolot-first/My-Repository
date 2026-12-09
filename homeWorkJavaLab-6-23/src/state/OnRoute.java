package state;

import exception.TruckException;
import model.Truck;

public class OnRoute implements State{
    @Override
    public void startDriving(Truck truck) throws TruckException {
        System.out.println("Грузовик уже в пути m");
        throw new TruckException("Грузовик уже в пути");
    }

    @Override
    public void changeDriver(Truck truck) throws TruckException {
        System.out.println("Не возможно сменить водителя в пути");
        throw new TruckException("Не возможно сменить водителя в пути");
    }

    @Override
    public void startRepair(Truck truck) {
        truck.setStateObj(new OnRepair());
        truck.setState("on_repair");
        System.out.println("грузовик отправлен на ремонт");
    }
}
