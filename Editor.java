import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


public class Editor {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("No file argument");
            return;
        }

        Document document = new Document();
        FileInputStream fis = new FileInputStream(args[0]);
        document.read(fis);

        Gui gui = new Gui();
        try {

            View view = new View(document, gui);
            gui.start();

            int screenHeight = gui.getScreenHeight();
            int screenWidth = gui.getScreenWidth();
            int currCursorX = 0;
            int currCursorY = 0;

            for (boolean quit = false; !quit;) {
                gui.clear();
                view.draw();
                gui.refresh();

                char c = 0;
                while ((c = gui.getKeypress()) == 0) {
                    gui.sleep(10);
                }
                switch (c) {
                case Gui.ESCAPE_KEY:
                    quit = true;
                    break;

                case Gui.RIGHT_ARROW_KEY:
                if (document.get(currCursorY) != null) {
                    // Ensure the cursor doesn't go beyond the current line's length
                    if (currCursorX + 1 <= document.get(currCursorY).collect().length()) {
                        currCursorX++;
                        gui.setCursorPosition(currCursorX, currCursorY);
                    }
                }
                break;

                case Gui.LEFT_ARROW_KEY:
                    if (!(currCursorX - 1 < 0)) {
                        currCursorX--;
                        gui.setCursorPosition(currCursorX, currCursorY);
                    }
                    break;

                case Gui.UP_ARROW_KEY:
                    if (!(currCursorY - 1 < 0)) {
                        if (document.get(currCursorY) == null || document.get(currCursorY - 1) == null) {
                            currCursorX = 0;
                        } else if (document.get(currCursorY - 1).collect().length() < 
                        currCursorX) {
                            currCursorX = document.get(currCursorY - 1).collect().length();
                        }
                        currCursorY--;
                        gui.setCursorPosition(currCursorX, currCursorY);
                    }
                    break;

                case Gui.DOWN_ARROW_KEY:
                    if (!(currCursorY + 1 == document.rows())) {
                        if (document.get(currCursorY) == null || document.get(currCursorY + 1) == null) {
                            currCursorX = 0;
                        } else if (document.get(currCursorY + 1).collect().length() < 
                        currCursorX) {
                            currCursorX = document.get(currCursorY + 1).collect().length();
                        }
                        currCursorY++;
                        gui.setCursorPosition(currCursorX, currCursorY);

                    }
                    break;
                
                case Gui.ENTER_KEY:
                    
                    if (document.rows() < gui.getScreenHeight()) {
                        gui.setCursorPosition(0, currCursorY+1);
                    }
                    
                    if (document.rows() + 1 < gui.getScreenHeight()) {
                        if (currCursorX == document.get(currCursorY).collect().length()) {
                            document.add(currCursorY + 1, null);
                            gui.setCursorPosition(0, currCursorY++);
                        } else if (currCursorX == 0) {
                            document.add(currCursorY, null);
                            gui.setCursorPosition(0, currCursorY++);
                        } else {
                            
                            Rope firstPart = document.get(currCursorY).head(currCursorX);
                            Rope secondPart = document.get(currCursorY).tail(currCursorX);
                
                            document.set(currCursorY, firstPart);

                
                            document.add(currCursorY + 1, secondPart);
                
                            gui.setCursorPosition(0, currCursorY++);
                        }
                    }
                    break;

                default:
                    if (gui.isPrintable(c)) {
                        view.insert(c, currCursorX, currCursorY);
                    }
                    if (!(currCursorX < 0)) {
                        currCursorX++;
                    }
                    gui.setCursorPosition(currCursorX, currCursorY);
                    break;
                }
            }
            
            try (FileOutputStream fos = new FileOutputStream(args[0])) {
                document.write(fos);  // This will write the document to the file
                System.out.println("Document saved to out.txt");
            } catch (IOException e) {
                System.out.println("Error writing file: " + e.getMessage());
                e.printStackTrace();
            }
            
        } catch (Exception e) {
            // An exception occured. Stope the GUI and print the message, then exit
            // with an error code. We need to stop the GUI first so that 
            // the error can be printed out correctly
            gui.stop();
            System.out.println("\n" + e);
            e.printStackTrace();
            System.exit(1);
        }

        // Clean exit -- stop the GUI
        gui.stop();
    }
}
