import java.io.IOException;
import java.io.RandomAccessFile;

public class FileArray {
    private RandomAccessFile raf;
    private int col;
    private int row;
    private final int DOUBLE_SIZE = 8;

    public FileArray(String fileName, int col, int row) throws IOException {
        this.col = col;
        this.row = row;
        this.raf = new RandomAccessFile(fileName, "rw");

        makeNewFile();
    }

    private void makeNewFile() throws IOException {
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                raf.writeDouble(-1);
            }
        }
    }

    public void setMember(int row, int col, double val) throws IOException {
        raf.seek(col * (this.row * DOUBLE_SIZE) + row * DOUBLE_SIZE);
        raf.writeDouble(val);
    }

    public double getMember(int row, int col) throws IOException {
        raf.seek(col * (this.row * DOUBLE_SIZE) + row * DOUBLE_SIZE);
        return raf.readDouble();
    }

    public double[] getFullRow(int row) throws IOException {
        double[] arr = new double[this.col];
        for (int i = 0; i < col; i++) {
            raf.seek(i * (this.row * DOUBLE_SIZE) + row * DOUBLE_SIZE);
            arr[i] = raf.readDouble();
        }
        return arr;
    }

    public double[] getFullCol(int col) throws IOException {
        double[] arr = new double[this.row];
        for (int i = 0; i < row; i++) {
            raf.seek(col * (this.row * DOUBLE_SIZE) + i * DOUBLE_SIZE);
            arr[i] = raf.readDouble();
        }
        return arr;
    }
}
