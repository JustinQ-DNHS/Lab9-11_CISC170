import java.util.Scanner;
import java.io.File;
/**
 * Sales Analysis for a month using a csv file
 *
 * @author Justin Quach
 * @version v1.0
 * @since 11/22/2025
 */
public class SalesAnalysis
{
    public static final int WEEKS_IN_MONTH = 4;
    private double[] weeklyNumber;
    private int lineNumber = 0;
    private String inputFile;
    /**
     * Basic constructor for salesAnalysis class, requires file input
     * 
     * @param inputFile String input for file path to file to be evaluated for sales
     */
    public SalesAnalysis(String inputFile) {
        this.inputFile = inputFile;
        this.weeklyNumber = new double[WEEKS_IN_MONTH];
        
    }
    /**
     * Processes the file in order to find the total earned per week
     */
    public void processFile() {
        String[] temp;
        try {
            File fileInput = new File(inputFile);
            Scanner input = new Scanner(fileInput);
            while (input.hasNextLine()) {
                temp = input.nextLine().split(",");
                setArrayElement(temp);
            }
            input.close();
        } catch (Exception e) {
            System.out.println("Issue with file input");
        }
    }
    /**
     * Helper class for processFile method. Sets the array elements in weeklyNumber
     * 
     * @param inArray Array to be evaluated for the week.
     */
    private void setArrayElement(String[] inArray) {
        double temp = 0.0;
        for (String num : inArray) {
            temp += Double.parseDouble(num);
        }
        weeklyNumber[lineNumber] = temp;
        lineNumber++;
    }
    /**
     * Write output for the SalesAnalysis class
     */
    public void writeOutput() {
        double min = weeklyNumber[0], max = weeklyNumber[0];
        double dailySales, totalSales = 0;
        int minWeek = 0, maxWeek = 0;
        for (double num : weeklyNumber) {
            min = (num < min) ? num : min;
            max = (num > max) ? num : max;
            totalSales += num;
        }
        for (int i = 0; i < WEEKS_IN_MONTH; i++) {
            System.out.println("Week" + i + " Info");
            System.out.printf("Total Sales: $%.2f\nAvg Daily Sales for " + 
                "Week: $%.2f\n\n", weeklyNumber[i], weeklyNumber[i] / 7);
            minWeek = (weeklyNumber[i] < weeklyNumber[minWeek]) ? i : minWeek;
            maxWeek = (weeklyNumber[i] > weeklyNumber[maxWeek]) ? i : maxWeek;
        }
        System.out.printf("Total Sales for all Weeks: $%.2f\n" + 
                    "Avg Weekly Sales: $%.2f\nWeek%d had the highest amount " +
                    "of sales\nWeek%d had the lowest amount of sales",
                    totalSales, totalSales / WEEKS_IN_MONTH, maxWeek,
                    minWeek);
    }
}