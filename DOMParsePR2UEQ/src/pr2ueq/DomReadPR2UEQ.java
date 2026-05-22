package pr2ueq;

import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class DomReadPR2UEQ {

    public static void printNode(Node node, int level) {
        String indent = "  ".repeat(level);

        if (node.getNodeType() == Node.ELEMENT_NODE) {
            System.out.println(indent + "<" + node.getNodeName() + ">");

            NamedNodeMap attributes = node.getAttributes();
            if (attributes != null && attributes.getLength() > 0) {
                for (int i = 0; i < attributes.getLength(); i++) {
                    Node attribute = attributes.item(i);
                    System.out.println(indent + "  @" + attribute.getNodeName()
                            + " = " + attribute.getNodeValue());
                }
            }

            NodeList children = node.getChildNodes();

            boolean hasElementChild = false;

            for (int i = 0; i < children.getLength(); i++) {
                Node child = children.item(i);

                if (child.getNodeType() == Node.ELEMENT_NODE) {
                    hasElementChild = true;
                    printNode(child, level + 1);
                }
            }

            if (!hasElementChild) {
                String textContent = node.getTextContent().trim();

                if (!textContent.isEmpty()) {
                    System.out.println(indent + "  " + textContent);
                }
            }

            System.out.println(indent + "</" + node.getNodeName() + ">");
        }
    }

    public static void saveDocument(Document document, String outputFileName) {
        try {
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.METHOD, "xml");

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(new File(outputFileName));

            transformer.transform(source, result);

        } catch (Exception e) {
            System.out.println("Hiba tortent a fajl mentese kozben!");
            e.printStackTrace();
        }
    }
}
