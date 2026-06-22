package utilities;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
public class JsonReader {
public static Config getConfig(){
try{return new ObjectMapper().readValue(new File("src/test/resources/config/config.json"),Config.class);}
catch(Exception e){throw new RuntimeException(e);}
}}