import java.io.*;

public class Settings implements Serializable {
    private String theme, language;
    private int volume;
    private final String fileName;
    private final File file;

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume <= 100 ? Math.max(0, volume) : 100;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public Settings(String theme, String language, int volume, String fileName) {
        this.theme = theme;
        this.language = language;
        this.fileName = fileName.isEmpty() ? "settings.ser" : fileName;
        file = new File(fileName);
        setVolume(volume);
    }
    public void save() {
        try(ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(fileName))) {
            stream.writeObject(this);
        } catch (IOException e) {
            System.out.println("Error saving settings: " + e.getMessage());
        }
    }
    public static Settings load(String fileName) {
        try(ObjectInputStream input = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Settings) input.readObject();
        } catch (FileNotFoundException e) {
            // first time
            System.out.println("Welcome to settings! Generating default configuration");
        } catch (ClassNotFoundException e) {
            System.out.println("Class error! " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error loading settings: " + e.getMessage());
        }
        return new Settings("default", "EN", 100, fileName);
    }
}
