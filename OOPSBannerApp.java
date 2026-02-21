/**
 * OOPS Banner App
 * UC5: Array initialization using String.join()
 *
 * @author Snehitha
 * @version 1.4
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        // Declare and initialize banner array in one step
        String[] banner = {
                String.join(" ", "*****", "*****", "*****", "*****"),
                String.join(" ", "*     *", "*     *", "*     *", "*     *"),
                String.join(" ", "*     *", "*     *", "*     *", "*     *"),
                String.join(" ", "*     *", "*     *", "*     *", "*     *"),
                String.join(" ", "*     *", "*     *", "*     *", "*     *"),
                String.join(" ", "*     *", "*     *", "*     *", "*     *"),
                String.join(" ", "*****", "*****", "*****", "*****")
        };

        // Print banner using enhanced for-loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}