import java.io.IOException;

/**
 * A View of a Document
 */
public class View {
    /**
     * Create a view
     */
    Document document;
    Gui gui;
    public View(Document document, Gui gui) {
        this.document = document;
        this.gui = gui;
    }

    /**
     * Draw this view with the GUI
     */
    public void draw() {
        int rows = document.rows();
        for (int i=0; i<rows; i++) {
            Rope currentLine = document.get(i);
            if (currentLine != null) {
                String currLineString = currentLine.collect();
            
                for (int j=0; j<currLineString.length(); j++) {
                    char c = currLineString.charAt(j);
                    gui.drawCharacter(i, j, c, "WHITE", "BLACK");
                }
            }
        }
    }

    // move cursor left
    public void moveLeft() {
    }

    // move cursor right
    public void moveRight() {
    }

    // move cursor up
    public void moveUp() {
    }

    // move cursor down
    public void moveDown() {
    }

    // insert a character at this screen position
    public void insert(char c, int xPos, int yPos) {
        if (!(document.collect().length() == 0)) {
            Rope r = document.get(yPos).insert(new Rope(String.valueOf(c)), xPos);
            document.set(yPos, r);
        } else {
            document.add(new Rope(String.valueOf(c)));
        }

    }

    // insert a line break
    public void linebreak(int xPos, int yPos) throws IOException {

    }

    // delete a character at directly before this screen position
    public void delete(int xPos, int yPos) {
        if (xPos == 0) {
            if (document.get(yPos) == null) {

            } else {

            }
        } else {
            document.set(yPos, document.get(yPos).delete(xPos - 1));
            gui.setCursorPosition(xPos - 1, yPos);
        }
    }
}
