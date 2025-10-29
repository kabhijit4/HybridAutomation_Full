package managers;

import base.ConfigReader;

public class FileReaderManager {
    private static FileReaderManager instance = new FileReaderManager();
    private static ConfigReader configReader;
    private FileReaderManager() {}
    public static FileReaderManager getInstance() { return instance; }
    public ConfigReader getConfigReader() {
        return (configReader==null) ? configReader = new ConfigReader() : configReader;
    }
}
