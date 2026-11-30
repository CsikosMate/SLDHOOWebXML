package sldhoo.domparse.hu;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class SldhooDOMModify {

    public static void main(String[] args) {

        try {
            File xmlFile = new File("SLDHOO_XML.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = factory.newDocumentBuilder();

            Document doc = dBuilder.parse(xmlFile);

            doc.getDocumentElement().normalize();

            // Módosítsa a sofor elem példányban (s1) a nev és kor elemek tartalmát!
            NodeList nList = doc.getElementsByTagName("sofor");

            for (int i = 0; i < nList.getLength(); i++) {
                Node sofor = doc.getElementsByTagName("sofor").item(i);

                NodeList list = sofor.getChildNodes();

                for (int temp = 0; temp < list.getLength(); temp++) {
                    Node node = list.item(temp);
                    if (node.getNodeType() == Node.ELEMENT_NODE) {
                        Element eElement = (Element) node;
                        if ("kor".equals(eElement.getNodeName())) {
                            if ("38".equals(eElement.getTextContent())) {
                                eElement.setTextContent("39");
                            }
                        }
                        if ("nev".equals(eElement.getNodeName())) {
                            if ("Szabó Gábor".equals(eElement.getTextContent())) {
                                eElement.setTextContent("Szabó Balázs");
                            }
                        }
                    }
                }
            }

            // Módosítsa a (d2) diszpécser t_d attribútum értékét t1 értékre!
            Node gyakornok = doc.getElementsByTagName("diszpecser").item(1);

            NamedNodeMap attr = gyakornok.getAttributes();
            Node nodeAttr = attr.getNamedItem("t_d");
            nodeAttr.setTextContent("t1");

            //  Törölje az összes fuvar elemet az xml fájlból!
            Node taxitarsasag = doc.getFirstChild();
            NodeList childNodes = taxitarsasag.getChildNodes();

            for (int count = 0; count < childNodes.getLength(); count++) {
                Node node =childNodes.item(count);

                if ("fuvar".equals(node.getNodeName())) {
                    taxitarsasag.removeChild(node);
                }
            }

            // Módosítsa a telephely elem példányban (t1) a parkolohely számát!
            NodeList nodeList = doc.getElementsByTagName("telephely");

            for (int i = 0; i < nodeList.getLength(); i++) {
                Node telephely = doc.getElementsByTagName("telephely").item(i);

                NodeList list = telephely.getChildNodes();

                for (int temp = 0; temp < list.getLength(); temp++) {
                    Node node = list.item(temp);
                    if (node.getNodeType() == Node.ELEMENT_NODE) {
                        Element eElement = (Element) node;
                        if ("parkolohely".equals(eElement.getNodeName())) {
                            if ("40".equals(eElement.getTextContent())) {
                                eElement.setTextContent("45");
                            }
                        }
                    }
                }
            }

            // A módosított XML fájlt írja ki a konzolra.
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);

            System.out.println("---------Módosított XML fájl---------");
            StreamResult consolResult = new StreamResult(System.out);
            transformer.transform(source,consolResult);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
