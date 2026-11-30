package sldhoo.domparse.hu;

import java.io.File;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class SldhooDOMRead {

    public static void main(String[] args) throws SAXException, IOException, ParserConfigurationException {

        // Ebből a fájlból olvas
        File xmlFile = new File("SLDHOO_XML.xml");

        //A DocumentBuilderFactory-ból megkaojuk a DocumentBuildert
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

        DocumentBuilder dBuilder = factory.newDocumentBuilder();

        Document doc = dBuilder.parse(xmlFile);

        doc.getDocumentElement().normalize();

        System.out.println("Gyökér elem: " + doc.getDocumentElement().getNodeName());

        NodeList nList = doc.getElementsByTagName("utas");

        for (int i = 0; i < nList.getLength(); i++) {
            Node nNode = nList.item(i);

            System.out.println("\nAkktuális elem: " + nNode.getNodeName());

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                String id = elem.getAttribute("ukod");
                Node node1 = elem.getElementsByTagName("nev").item(0);
                String name = node1.getTextContent();

                Node node2 = elem.getElementsByTagName("telefonszam").item(0);
                String phone = node2.getTextContent();

                Node node3 = elem.getElementsByTagName("email").item(0);
                String email = node3.getTextContent();

                System.out.println("Utas ID: " + id);
                System.out.println("Név: " + name);
                System.out.println("Telefonszám: " + phone);
                System.out.println("Email: " + email);
            }
        }

        nList = doc.getElementsByTagName("fuvar");

        for (int i = 0; i < nList.getLength(); i++) {
            Node nNode = nList.item(i);

            System.out.println("\nAkktuális elem: " + nNode.getNodeName());

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                String u_s_u = elem.getAttribute("u_s_u");
                String u_s_s = elem.getAttribute("u_s_s");
                String travel = "A(z) " + u_s_u + " azonosítójú utast a(z) " + u_s_s + " azonosítójú sofőr vitte.";

                Node node1 = elem.getElementsByTagName("honnan").item(0);
                String form = node1.getTextContent();

                Node node2 = elem.getElementsByTagName("hova").item(0);
                String to = node2.getTextContent();

                Node node3 = elem.getElementsByTagName("tavolsag").item(0);
                String distance = node3.getTextContent();

                Node node4 = elem.getElementsByTagName("osszeg").item(0);
                String price = node4.getTextContent();

                System.out.println(travel);
                System.out.println("Honnan: " + form);
                System.out.println("Hová: " + to);
                System.out.println("Távolság: " + distance);
                System.out.println("Összeg: " + price);
            }
        }

        nList = doc.getElementsByTagName("sofor");

        for (int i = 0; i < nList.getLength(); i++) {
            Node nNode = nList.item(i);

            System.out.println("\nAkktuális elem: " + nNode.getNodeName());

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                String id = elem.getAttribute("skod");

                Node node1 = elem.getElementsByTagName("nev").item(0);
                String name = node1.getTextContent();

                Node node2 = elem.getElementsByTagName("telefonszam").item(0);
                String phone = node2.getTextContent();

                Node node3 = elem.getElementsByTagName("kor").item(0);
                String age = node3.getTextContent();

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


        nList = doc.getElementsByTagName("auto");

        for (int i = 0; i < nList.getLength(); i++) {
            Node nNode = nList.item(i);

            System.out.println("\nAkktuális elem: " + nNode.getNodeName());

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                String id = elem.getAttribute("akod");
                String s_a = elem.getAttribute("s_a");
                String t_a = elem.getAttribute("t_a");
                String work = "Ezt az autót a(z) " + s_a + " azonosítójú sofőr vezeti és a(z) " + t_a + " azonosítójú telephelyhez tartozik.";

                Node node1 = elem.getElementsByTagName("rendszam").item(0);
                String licenseplate = node1.getTextContent();

                Node node2 = elem.getElementsByTagName("gyarto").item(0);
                String manufacturer = node2.getTextContent();

                Node node3 = elem.getElementsByTagName("tipus").item(0);
                String type = node3.getTextContent();

                Node node4 = elem.getElementsByTagName("szam").item(0);
                String number = node4.getTextContent();

                System.out.println("Autó ID: " + id);
                System.out.println(work);
                System.out.println("Rendszám: " + licenseplate);
                System.out.println("Gyártó: " + manufacturer);
                System.out.println("Típus: " + type);
                System.out.println("Szám: " + number);
            }
        }


        nList = doc.getElementsByTagName("telephely");

        for (int i = 0; i < nList.getLength(); i++) {
            Node nNode = nList.item(i);

            System.out.println("\nAkktuális elem: " + nNode.getNodeName());

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                String id = elem.getAttribute("tkod");

                Node node1 = elem.getElementsByTagName("nev").item(0);
                String name = node1.getTextContent();

                Node node2 = elem.getElementsByTagName("parkolohely").item(0);
                String age = node2.getTextContent();

                Node node3 = elem.getElementsByTagName("varos").item(0);
                String city = node3.getTextContent();

                Node node4 = elem.getElementsByTagName("utca").item(0);
                String street = node4.getTextContent();

                Node node5 = elem.getElementsByTagName("hazszam").item(0);
                String number = node5.getTextContent();

                String adr = city + ", " + street + " utca " + number + ".";

                Node node6;
                String management = "";
                for (int j = 0; j < elem.getElementsByTagName("vezetoseg").getLength(); j++) {
                    node6 = elem.getElementsByTagName("vezetoseg").item(j);
                    Element element6 = (Element) node6;
                    String mName = element6.getElementsByTagName("nev").item(0).getTextContent();
                    String mPrincipal = element6.getElementsByTagName("igazgatosag").item(0).getTextContent();
                    String managementElement = "\tNév: " + mName + ", Igazgatóság: " + mPrincipal;
                    if (j == elem.getElementsByTagName("vezetoseg").getLength() - 1) {
                        management += managementElement;
                    } else {
                        management += managementElement + "\n";
                    }
                }

                System.out.println("Telephely ID: " + id);
                System.out.println("Név: " + name);
                System.out.println("Parkolóhely: " + age);
                System.out.println("Cím: " + adr);
                System.out.println("Vezetőség: \n" + management);
            }
        }

        nList = doc.getElementsByTagName("diszpecser");

        for (int i = 0; i < nList.getLength(); i++) {
            Node nNode = nList.item(i);

            System.out.println("\nAkktuális elem: " + nNode.getNodeName());

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;

                String id = elem.getAttribute("dkod");
                String t_d = elem.getAttribute("t_d");
                String work = "Ez a diszpécser a(z) " + t_d + " azonosítójú telephelyen dolgozik.";

                Node node1 = elem.getElementsByTagName("nev").item(0);
                String name = node1.getTextContent();

                Node node2 = elem.getElementsByTagName("fizetes").item(0);
                String salary = node2.getTextContent();

                Node node3 = elem.getElementsByTagName("beosztas").item(0);
                String shift = node3.getTextContent();

                System.out.println("Diszpécser ID: " + id);
                System.out.println(work);
                System.out.println("Név: " + name);
                System.out.println("Fizetés: " + salary);
                System.out.println("Beosztás: " + shift);
            }
        }
    }
}
