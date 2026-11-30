package sldhoo.domparse.hu;

import java.io.File;
import java.io.IOException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class SldhooDOMQuery {

    public static void main(String[] args) throws ParserConfigurationException, IOException, SAXException, TransformerException {

        File xmlFile = new File("SLDHOO_XML.xml");

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = factory.newDocumentBuilder();

        Document doc = dBuilder.parse(xmlFile);

        doc.getDocumentElement().normalize();

        System.out.println("Gyökér elem: " + doc.getDocumentElement().getNodeName() + "\n");

        // Kérdezze le azokat a telephelyeket, amiknek a vezetősége között van ügyvezető!
        System.out.println("Azok a telephelyek, amiknek a vezetősége között van ügyvezető:\n");

        NodeList nodeList = doc.getElementsByTagName("telephely");

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node nNode = nodeList.item(i);

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                Node node3;

                for (int j = 0; j < elem.getElementsByTagName("vezetoseg").getLength(); j++) {
                    node3 = elem.getElementsByTagName("vezetoseg").item(j);
                    Element element = (Element) node3;
                    String principal = element.getElementsByTagName("igazgatosag").item(0).getTextContent();
                    // Ha van, akkor kiíratom az adatait
                    if ("Ügyvezető".equals(principal)) {
                        String id = elem.getAttribute("tkod");

                        Node node1 = elem.getElementsByTagName("nev").item(0);
                        String name = node1.getTextContent();

                        Node node2 = elem.getElementsByTagName("parkolohely").item(0);
                        String age = node2.getTextContent();

                        Node node4 = elem.getElementsByTagName("varos").item(0);
                        String city = node4.getTextContent();

                        Node node5 = elem.getElementsByTagName("utca").item(0);
                        String street = node5.getTextContent();

                        Node node6 = elem.getElementsByTagName("hazszam").item(0);
                        String number = node6.getTextContent();

                        String adr = city + ", " + street + " utca " + number + ".";

                        Node node7;
                        String management = "";
                        for (int k = 0; k < elem.getElementsByTagName("vezetoseg").getLength(); k++) {
                            node7 = elem.getElementsByTagName("vezetoseg").item(k);
                            Element element7 = (Element) node7;
                            String mName = element7.getElementsByTagName("nev").item(0).getTextContent();
                            String mPrincipal = element7.getElementsByTagName("igazgatosag").item(0).getTextContent();
                            String managementElement = "\tNév: " + mName + ", Igazgatóság: " + mPrincipal;
                            if (k == elem.getElementsByTagName("vezetoseg").getLength() - 1) {
                                management += managementElement;
                            } else {
                                management += managementElement + "\n";
                            }
                        }

                        System.out.println("Telephely ID: " + id);
                        System.out.println("Név: " + name);
                        System.out.println("Parkolóhely: " + age);
                        System.out.println("Cím: " + adr);
                        System.out.println("Vezetőség: \n" + management + "\n");
                    }
                }
            }
        }
        System.out.println("----------------------");

        //  Kérdezze le azokat a sofőröket, akik 40 évnél idősebbek!
        System.out.println("Azok a sofőrök, akik 40 évnél idősebbek:\n");

        nodeList = doc.getElementsByTagName("sofor");

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node nNode = nodeList.item(i);

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                Node node3 = elem.getElementsByTagName("kor").item(0);
                String age = node3.getTextContent();

                if (40 < Integer.parseInt(age)) {

                    String id = elem.getAttribute("skod");

                    Node node1 = elem.getElementsByTagName("nev").item(0);
                    String name = node1.getTextContent();

                    Node node2 = elem.getElementsByTagName("telefonszam").item(0);
                    String phone = node2.getTextContent();

                    Node node4 = elem.getElementsByTagName("varos").item(0);
                    String city = node4.getTextContent();

                    Node node5 = elem.getElementsByTagName("utca").item(0);
                    String street = node5.getTextContent();

                    Node node6 = elem.getElementsByTagName("hazszam").item(0);
                    String number = node6.getTextContent();

                    String adr = city + ", " + street + " utca " + number + ".";

                    System.out.println("Sofőr ID: " + id);
                    System.out.println("Név: " + name);
                    System.out.println("Telefonszám: " + phone);
                    System.out.println("Kor: " + age);
                    System.out.println("Cím: " + adr);

                }
            }
        }
        System.out.println("----------------------");

        //  Kérdezze le azokat a diszpécsereet, akik éjjszakások!
        System.out.println("Azok a diszpécserek, akik éjjszakások:\n");

        nodeList = doc.getElementsByTagName("diszpecser");

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node nNode = nodeList.item(i);

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                Node node3 = elem.getElementsByTagName("beosztas").item(0);
                String shift = node3.getTextContent();

                if ("Éjszakai".equals(shift)) {
                    String id = elem.getAttribute("dkod");
                    String t_d = elem.getAttribute("t_d");
                    String work = "Ez a diszpécser a(z) " + t_d + " azonosítójú telephelyen dolgozik.";

                    Node node1 = elem.getElementsByTagName("nev").item(0);
                    String name = node1.getTextContent();

                    Node node2 = elem.getElementsByTagName("fizetes").item(0);
                    String salary = node2.getTextContent();

                    System.out.println("Diszpécser ID: " + id);
                    System.out.println(work);
                    System.out.println("Név: " + name);
                    System.out.println("Fizetés: " + salary);
                    System.out.println("Beosztás: " + shift);
                }
            }
        }
        System.out.println("----------------------");


        //  Kérdezze le azokat a fuvarokat, amik több, mint 8 km hosszúak!
        System.out.println("Azok a fuvarok, amik több, mint 8 km hosszúak:\n");

        nodeList = doc.getElementsByTagName("fuvar");

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node nNode = nodeList.item(i);

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                Node node3 = elem.getElementsByTagName("tavolsag").item(0);
                String distance = node3.getTextContent();

                if (8 < Integer.parseInt(distance)) {
                    String u_s_u = elem.getAttribute("u_s_u");
                    String u_s_s = elem.getAttribute("u_s_s");
                    String travel = "A(z) " + u_s_u + " azonosítójú utast a(z) " + u_s_s + " azonosítójú sofőr vitte.";

                    Node node1 = elem.getElementsByTagName("honnan").item(0);
                    String form = node1.getTextContent();

                    Node node2 = elem.getElementsByTagName("hova").item(0);
                    String to = node2.getTextContent();

                    Node node4 = elem.getElementsByTagName("osszeg").item(0);
                    String price = node4.getTextContent();

                    System.out.println(travel);
                    System.out.println("Honnan: " + form);
                    System.out.println("Hová: " + to);
                    System.out.println("Távolság: " + distance);
                    System.out.println("Összeg: " + price);
                }
            }
        }
    }
}
