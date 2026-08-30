package ua.zeros.softwind.changer.data_config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import ua.zeros.softwind.SoftWind;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DataBase {
    protected final Logger logger = Logger.getLogger("DataBase");
    protected final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private final File directory = new File("config/" + SoftWind.MODID + "/");

    public DataBase() {
        this.createRootFolders();
    }

    public void createRootFolders() {
        try {
            if (!this.directory.exists())  this.directory.mkdirs();
        } catch (Exception ex) {
            throw  new RuntimeException("Failed create folder for config" + ex);
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    protected void loadFlat(String fileName, Set<String> set) {
        File filePath = new File(this.directory.getAbsolutePath() + "\\" + fileName);

        try {
            if (filePath.exists()) {
                try (FileReader reader = new FileReader(filePath)) {
                    JsonArray jsonArray = this.gson.fromJson(reader, JsonArray.class);
                    set.clear();
                    if (jsonArray != null) {
                        jsonArray.forEach(element -> set.add(element.getAsString()));
                    }
                }
            } else {
                this.saveFlat(fileName, set);
            }
        } catch (Exception e) {
            this.logger.log(Level.SEVERE, "Failed to load config file " + fileName, e);
        }
    }

    protected void saveFlat(String fileName, Set<String> set) {
        File filePath = new File(this.directory.getAbsolutePath() + "\\" + fileName);

        try {
            JsonArray jsonArray = new JsonArray();
            for (String block : set) {
                jsonArray.add(block);
            }

            try (FileWriter writer = new FileWriter(filePath)) {
                this.gson.toJson(jsonArray, writer);
            }
        } catch (Exception e) {
            this.logger.log(Level.SEVERE, "Failed to save config file " + fileName, e);
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    protected void loadItemOverrides(String fileName, Map<String, DataLoader.ItemData> itemDataMap) {
        File filePath = new File(this.directory.getAbsolutePath() + "\\" + fileName);

        try {
            if (filePath.exists()) {
                try (FileReader reader = new FileReader(filePath)) {
                    DataLoader.ConfigData data = this.gson.fromJson(reader, DataLoader.ConfigData.class);
                    itemDataMap.clear();

                    if (data != null && data.items != null) {
                        for (DataLoader.ItemData item : data.items) {
                            if (item.id != null) {
                                itemDataMap.put(item.id, item);
                            }
                        }
                    }
                }
            } else {
                this.saveItemOverrides(fileName, itemDataMap);
            }
        } catch (Exception e) {
            this.logger.log(Level.SEVERE, "Failed to load config file " + fileName, e);
        }
    }

    protected void saveItemOverrides(String fileName, Map<String, DataLoader.ItemData> itemDataMap) {
        File filePath = new File(this.directory.getAbsolutePath() + "\\" + fileName);

        try {
            DataLoader.ConfigData configData = new DataLoader.ConfigData();
            configData.items = new ArrayList<>(itemDataMap.values());

            try (FileWriter writer = new FileWriter(filePath)) {
                this.gson.toJson(configData, writer);
            }
        } catch (Exception e) {
            this.logger.log(Level.SEVERE, "Failed to save config file " + fileName, e);
        }
    }
}
