import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

import static pr2ueq.DomReadPR2UEQ.printNode;
import static pr2ueq.DomReadPR2UEQ.saveDocument;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            File inputFile = new File("XMLPR2UEQ.xml");

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setIgnoringElementContentWhitespace(true);

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(inputFile);

            document.getDocumentElement().normalize();

            System.out.println("DOM feldolgozas eredmenye:");
            System.out.println("--------------------------------");
            printNode(document.getDocumentElement(), 0);

            saveDocument(document, "XMLPR2UEQ1.xml");

            System.out.println("--------------------------------");
            System.out.println("A dokumentum mentese sikeres: XMLPR2UEQ1.xml");

        } catch (Exception e) {
            System.out.println("Hiba tortent az XML feldolgozasa kozben!");
            e.printStackTrace();
        }
    }
}