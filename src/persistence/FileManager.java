package persistence;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import logic.RuleManager;
import model.Rule;

import java.awt.Color;
import java.io.*;
import java.lang.reflect.Type;
import java.util.Map;

public class FileManager {

    // COLOR ADAPTER LÉTREHOZÁSA
    // Ez a segédosztály gondoskodik arról, hogy a Color objektumok helyesen legyenek mentve és betöltve JSON formátumban
    private static class ColorAdapter implements JsonSerializer<Color>, JsonDeserializer<Color> {
        @Override
        public JsonElement serialize(Color src, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(src.getRGB());
        }
        @Override
        public Color deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            return new Color(json.getAsInt());
        }
    }

    // GSON BEÁLLÍTÁSA
    // Itt regisztráljuk a fenti ColorAdaptert
    private Gson createGson() {
        return new GsonBuilder().setPrettyPrinting().registerTypeAdapter(Color.class, new ColorAdapter()).create();
    }

    // MENTÉS JavaScript Object Notation (JSON) formátumba
    public void saveRulesToJson(RuleManager ruleManager, File file) throws IOException {
        Gson gson = createGson();

        try (Writer writer = new FileWriter(file)) {
            Type ruleMapType = new TypeToken<Map<String, Rule>>() {}.getType();
            gson.toJson(ruleManager.getAllRules(), ruleMapType, writer);
        }
    }

    // BETÖLTÉS JavaScript Object Notation (JSON) formátumból
    public void loadRulesFromJson(RuleManager ruleManager, File file) throws IOException {
        Gson gson = createGson();

        try (Reader reader = new FileReader(file)) {
            Type ruleMapType = new TypeToken<Map<String, Rule>>() {}.getType();

            Map<String, Rule> loadedMap = gson.fromJson(reader, ruleMapType);

            if (loadedMap != null) {
                ruleManager.getAllRules().clear();
                for (Rule rule : loadedMap.values()) {
                    ruleManager.addRule(rule);
                }
            }
        }
    }
}