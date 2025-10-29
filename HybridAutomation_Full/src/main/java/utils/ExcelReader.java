package utils;

import java.util.HashMap;
import java.util.Map;

public class ExcelReader {
    public Map<String,String> getLoginData() {
        Map<String,String> map = new HashMap<>();
        map.put("validUser","standard_user");
        map.put("validPass","secret_sauce");
        map.put("lockedUser","locked_out_user");
        return map;
    }
}
