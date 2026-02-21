/**
 * OOPS Banner App
 * UC3: Display OOPS banner using String.join()
 *
 * @author Snehitha
 * @version 1.2
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        String line1 = String.join(" ",
                "*****", "*****", "*****", "*****");

        String line2 = String.join(" ",
                "*     *", "*     *", "*     *", "*     *");

        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line2);
        System.out.println(line2);
        System.out.println(line2);
        System.out.println(line2);
        System.out.println(line1);
    }
}