import java.util.Scanner;
import java.io.File;
/**
 * Driver for SalesAnalysis class
 *
 * @author Justin Quach
 * @version v1.0
 * @since 11/22/2025
 */
public class SalesAnalysisDemo
{
    public static void main(String[] args) {
        File fileInput = null;
        String filePath;
        Scanner keyboard = new Scanner(System.in);
        boolean flag = false;
        do {
            System.out.print("Enter the path to the SalesData.txt file: ");
            filePath = keyboard.nextLine();
            fileInput = new File(filePath);
            if (!fileInput.exists()) {
                System.out.println("File not found. Try again.");
            } else {
                flag = true;
            }
        } while (!flag);
        SalesAnalysis saleAnalysis = new SalesAnalysis(filePath);
        saleAnalysis.processFile();
        saleAnalysis.writeOutput();
    }
}