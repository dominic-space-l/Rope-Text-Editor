import java.io.FileInputStream;
import java.io.FileOutputStream;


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
        View view = new View(document, gui);
        gui.start();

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

            default:
                if (gui.isPrintable(c)) {
                    view.insert(c);
                }
                break;
            }
        }
        gui.stop();
    }
}
