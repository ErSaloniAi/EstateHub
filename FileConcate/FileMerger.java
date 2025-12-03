package FileConcate;
import realestate.*;
import java.io.*;
import java.nio.file.Files;
public class FileMerger {
    public static File mergeFiles(String cityName) {

        File loanFile = new File("transaction" + Customer.cityName + ".txt");
        File customerFile = new File("CustomerFile_" + Customer.cityName);
        File purchaseFile = new File(cityName + "_PurchaseFile.txt");

        // Always recreate the file
        File mergedFile = new File("property_" + cityName + ".txt");

        try (FileOutputStream fos = new FileOutputStream(mergedFile, false)) {

            // --- Loan Details ---
            if (loanFile.exists()) {
                fos.write("\n================ Loan Details ================\n".getBytes());
                Files.copy(loanFile.toPath(), fos);
            }

            // --- Customer Details ---
            if (customerFile.exists()) {
                fos.write("\n================ Customer Details ================\n".getBytes());
                Files.copy(customerFile.toPath(), fos);
            }

            // --- Purchase Details ---
            if (purchaseFile.exists()) {
                fos.write("\n================ Purchase Details ================\n".getBytes());
                Files.copy(purchaseFile.toPath(), fos);
            }

            fos.flush();
            System.out.println("✅ Merged file created: " + mergedFile.getName());

        } catch (IOException e) {
            e.printStackTrace();
        }

        return mergedFile;
    }
}