import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Scanner;




/**
 * The Document represents text as an array list of ropes
 */
public class Document {
    /**
     * The file is represented by an array list of ropes
     */
    private ArrayList<Rope> ropes;

    /**
     * Create a document represented by an array list of ropes
     */
    public Document() {
        // TODO - your code here
        ropes = new ArrayList<Rope>();
    }

    /*
     * Read a file into the document
     * @throws IOException 
     */
    public boolean read(InputStream is) throws IOException {
        // TODO - your code here
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        String line;

        while ((line = reader.readLine()) != null) {
            Rope r = makeWordRope(line);
            add(r);
        }
        reader.close();

        add(null);
        return true;
    }

    /**
     * Create a rope made up of words from a string by concatenating
     * words from the string. Return null on an empty string.
     * E.g a string "Fee fi" will result in a rope like this:
     *                    +
     *               ------------
     *               |           |
     *            -------       fi
     *            |     |
     *           Fee   (whitespace)
     *
     */
    public Rope makeWordRope(String line) {
        // TODO - your code here
        if (line.length() == 0) {
            return null;
        }
        ArrayList<String> arr = new ArrayList<String>();
        StringBuilder b = new StringBuilder();
        // "Fee fi"
        for (char c : line.toCharArray()) {

            if (Character.isWhitespace(c)) {
                if (b.length() > 0) {
                    arr.add(b.toString());
                    b.setLength(0);
                }
                arr.add(" ");
            } else {
                b.append(c);
            }
        }
        if (b.length() > 0) {
            arr.add(b.toString());
        }

        Rope r = new Rope(arr.get(0));

        for (int i = 1; i < arr.size(); i++) {
            r = r.add(arr.get(i));
        }
        return r;
    }

    /**
     * Helpful function to print a document
     */
    public void print() {
        for (int i = 0; i < ropes.size(); i++) {
            String line = "";
            Rope rope = ropes.get(i);
            if (rope != null) {
                line = rope.collect();
            }
            System.out.println((i + 1) + ":" + line);
        }
    }

    /**
     * Outputs the document to the specified output stream.
     *
     * @throws IOException If an I/O error occurs during writing.
     */
    public boolean write(OutputStream os) throws IOException {
        // TODO - your code here
        os.write(collect().getBytes());
        return true;
    }

    /**
     * Collect the document as one big string
     */
    public String collect() {
        // TODO - your code here
        String totalString = "";
        for (int i = 0; i < ropes.size(); i++) {
            if (ropes.get(i) != null) {
                totalString += ropes.get(i).collect();
            }
            if (i != ropes.size() - 1) {
                totalString += "\n";
            }
        }
        return totalString;
    }

    /**
     * Get the total number of lines
     */
    public int rows() {
        // TODO - your code here
        return ropes.size();
    }

    /**
     * Get the rope at line i
     */
    public Rope get(int i) {
        // TODO - your code here
        return ropes.get(i);
    }

    /**
     * Set the rope at line i
     */
    public void set(int i, Rope rope) {
        // TODO - your code here
        ropes.set(i, rope);
    }

    /**
     * Grow the ropes by 1
     */
    public void add(Rope rope) {
        // TODO - your code here
        ropes.add(rope);
    }

    /**
     * Insert a rope at line i
     */
    public void add(int i, Rope rope) {
        // TODO - your code here
        ropes.add(i, rope);
    }

    /**
     * Delete row i in the document
     */
    public void delete(int i) {
        // TODO - your code here
        ropes.remove(i);
    }

    public static void main(String[] args) {

    }
}
