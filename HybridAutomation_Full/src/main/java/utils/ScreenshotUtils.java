package utils;

import base.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {
    public static String takeScreenshot(String name) {
        try {
            byte[] bytes = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            String ts = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            String path = "target/screenshots/" + name + "_" + ts + ".png";
            File file = new File(path);
            file.getParentFile().mkdirs();
            Files.write(Paths.get(path), bytes);
            return path;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
