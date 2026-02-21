/**
 * OOPS Banner App
 * UC4: Display OOPS banner using String array and loop
 *
 * @author Snehitha
 * @version 1.3
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        String line1 = String.join(" ",
                "*****", "*****", "*****", "*****");

        String line2 = String.join(" ",
                "*     *", "*     *", "*     *", "*     *");

        // Store banner lines in an array
        String[] banner = {
                line1,
                line2,
                line2,
                line2,
                line2,
                line2,
                line1
        };

        // Print banner using loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}