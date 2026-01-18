import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import static java.nio.file.StandardOpenOption.CREATE;
public class PersonGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> people = new ArrayList<>();
        do {
            String person = SafeInput.getNonZeroLenString(in, "Enter ID number") +
                    ", " + SafeInput.getNonZeroLenString(in, "Enter first name") +
                    ", " + SafeInput.getNonZeroLenString(in, "Enter last name") +
                    ", " + SafeInput.getNonZeroLenString(in, "Enter title") +
                    ", " + SafeInput.getInt(in, "Enter year of birth");
            people.add(person);
        } while(SafeInput.getYNConfirm(in, "Add another person?"));

        String fileName = SafeInput.getNonZeroLenString(in, "Enter the name of the data file");
        File workingDir = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDir.getPath() + "\\src\\" + fileName + ".txt");

        try {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for (String person : people) {
                writer.write(person, 0, person.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("File written successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
