import model.Truck;
import state.OnBase;
import util.FileUtil;
void main() throws Exception {

    Truck[] trucks = FileUtil.readFile();

    for(Truck t : trucks) {
        System.out.println(t);
        t.setStateObj(new OnBase());
    }
    trucks[0].startDriving();
    trucks[0].changeDriver();
    trucks[0].startRepair();
    trucks[0].startDriving();
    trucks[0].changeDriver();
    trucks[0].startDriving();
    trucks[0].startDriving();
    trucks[0].changeDriver();
    trucks[0].startRepair();

    FileUtil.writeFile(trucks);

}