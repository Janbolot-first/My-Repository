package state;

import model.Truck;

public class OnBase implements State{
    @Override
    public void startDriving(Truck truck) {
        truck.setStateObj(new OnRoute());
        truck.setState("on_route");
        System.out.println("грузовик отправлен в рейс");
//        надо сделать проверку на наличие водителя
    }

    @Override
    public void changeDriver(Truck truck) {
//        to do
    }

    @Override
    public void startRepair(Truck truck) {
        truck.setStateObj(new OnRepair());
        truck.setState("on_repair");
        System.out.println("грузовик отправлен на ремонт");
    }
}
