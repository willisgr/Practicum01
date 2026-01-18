import java.util.ArrayList;
import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import static java.nio.file.StandardOpenOption.CREATE;
public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String currLine = "";
        ArrayList<String[]> lines = new ArrayList<>();

        try {
            File workingDir = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDir);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path filePath = selectedFile.toPath();
                InputStream in =
                        new BufferedInputStream(Files.newInputStream(filePath, CREATE));
                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(in));

                while (reader.ready()) {
                    currLine = reader.readLine();
                    String[] values = currLine.split(",");
                    lines.add(values);
                }
                reader.close();
                String format = "%-15s %-15s %-15s %-15s %-15s";
                System.out.format(format, "ID#", "First Name", "Last Name", "Title", "DOB");
                System.out.print("\n");
                for (int i = 0; i <= 70; i++) {
                    System.out.print("=");
                }
                System.out.print("\n");
                for (String[] line : lines) {
                    System.out.format(format, line[0], line[1], line[2], line[3], line[4]);
                    System.out.print("\n");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!!!");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
