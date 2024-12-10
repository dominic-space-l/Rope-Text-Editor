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
        // TODO - your code here
        this.document = document;
        this.gui = gui;
    }

    /**
     * Draw this view with the GUI
     */
    public void draw() {
        // TODO - your code here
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
        // TODO - your code here
    }

    // move cursor right
    public void moveRight() {
        // TODO - your code here
    }

    // move cursor up
    public void moveUp() {
        // TODO - your code here
    }

    // move cursor down
    public void moveDown() {
        // TODO - your code here
    }

    // insert a character at this screen position
    public void insert(char c, int xPos, int yPos) {
        // insert
        // makeWordRope
        // set that as the new rope
        Rope r = document.get(yPos).insert(new Rope(String.valueOf(c)), xPos);
        document.set(yPos, r);

    }

    // insert a line break
    public void linebreak(int xPos, int yPos) throws IOException {
        /*
        if (document.rows() < gui.getScreenHeight()) {
            gui.setCursorPosition(0, yPos+1);
        }
        */
            if (document.rows() + 1 < gui.getScreenHeight()) {
                if (xPos == document.get(yPos).collect().length()) {
                    document.add(yPos + 1, null);
                    gui.setCursorPosition(0, yPos + 1);
                } else if (xPos == 0) {
                    document.add(yPos, null);
                    gui.setCursorPosition(0, yPos + 1);
                } else {
                    
                    Rope firstPart = document.get(yPos).head(xPos);
                    Rope secondPart = document.get(yPos).tail(xPos);
        
                    document.set(yPos, document.get(yPos).head(xPos));

        
                    //document.add(yPos + 1, secondPart);
        
                    gui.setCursorPosition(xPos, yPos + 1);
                }
            }
        
    }

    // delete a character at directly before this screen position
    public void delete(int xPos, int yPos) {
        // TODO - your code here

    }

}
