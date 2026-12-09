package util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Truck;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUtil {

    public static final Path PATH = Paths.get("src/data/trucks.json");
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static Truck[] readFile() {


        try {
            String read = Files.readString(PATH);
            return GSON.fromJson(read, Truck[].class);

        } catch (IOException e) {
            return new Truck[3];
        }
    }
    public static void writeFile(Truck[] trucks) {
        String newJson = GSON.toJson(trucks);
        byte[] strToBytes = newJson.getBytes();
        try {
            Files.write(PATH, strToBytes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
