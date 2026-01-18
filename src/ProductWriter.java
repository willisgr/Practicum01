import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductWriter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> products = new ArrayList<>();
        do {
            String product = SafeInput.getNonZeroLenString(in, "Enter ID number") +
                    ", " + SafeInput.getNonZeroLenString(in, "Enter product name") +
                    ", " + SafeInput.getNonZeroLenString(in, "Enter product description") +
                    ", " + SafeInput.getDouble(in, "Enter product price");
            products.add(product);
        } while(SafeInput.getYNConfirm(in, "Add another product?"));

        String fileName = SafeInput.getNonZeroLenString(in, "Enter the name of the data file");
        File workingDir = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDir.getPath() + "\\src\\" + fileName + ".txt");

        try {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for (String product : products) {
                writer.write(product, 0, product.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("File written successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
