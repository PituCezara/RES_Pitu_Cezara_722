package util;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
/**
 * Helper class pentru citire/scriere JSON
 */
public final class JsonIO {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonIO() {}

    public static <T> T readOrCreate(Path path, String defaultJson, TypeReference<T> type) {
        try {

            if (Files.notExists(path)) {
                if (path.getParent() != null) {
                    Files.createDirectories(path.getParent());
                }
                Files.writeString(path, defaultJson);
            }

            String json = Files.readString(path);

            return MAPPER.readValue(json, type);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON file: " + path, e);
        }
    }


    public static void writePretty(Path path, Object value) {
        try {
            // Creăm directorul dacă nu există
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            // Serializăm obiectul în JSON cu pretty-print
            String json = MAPPER.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(value);

            // Scriem în fișier
            Files.writeString(path, json);

        } catch (IOException e) {
            throw new RuntimeException("Failed to write JSON file: " + path, e);
        }
    }
}