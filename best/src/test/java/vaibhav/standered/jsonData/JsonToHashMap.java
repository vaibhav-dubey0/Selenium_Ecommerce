package vaibhav.standered.jsonData;

import java.util.HashMap;
import java.util.List;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class JsonToHashMap {

    public static List<HashMap<String, Object>> convertJsonToListOfHashMap(String filePath) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(new File(filePath), new TypeReference<List<HashMap<String, Object>>>() {});
    }
}