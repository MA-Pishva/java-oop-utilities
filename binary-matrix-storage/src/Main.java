import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        String fileName = "Numbers.dat";

        FileArray fileArray = new FileArray(fileName, 4, 4);
        System.out.println("Initial column 0: " + Arrays.toString(fileArray.getFullCol(0)));
        System.out.println("Initial row 0:    " + Arrays.toString(fileArray.getFullRow(0)));

        fileArray.setMember(0, 1, 1);
        fileArray.setMember(0, 2, 2);
        fileArray.setMember(0, 3, 3);

        fileArray.setMember(1, 0, 4);
        fileArray.setMember(2, 0, 5);
        fileArray.setMember(3, 0, 6);

        System.out.println("Updated column 0: " + Arrays.toString(fileArray.getFullCol(0)));
        System.out.println("Updated row 0:    " + Arrays.toString(fileArray.getFullRow(0)));
        System.out.println("Element (1, 0):   " + fileArray.getMember(1, 0));
    }
}
