package sldhooJSON;

import java.io.FileReader;
import java.io.Reader;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JSONReadSldhoo {

	public static void main(String[] args) {

		JSONParser jsonParser = new JSONParser();

		try (Reader reader = new FileReader("orarendSLDHOO.json")) {
			JSONObject jsonObject = (JSONObject) jsonParser.parse(reader);

			JSONObject orarend = (JSONObject) jsonObject.get("SLDHOO_orarend");
			JSONArray orak = (JSONArray) orarend.get("ora");

			System.out.println("Órarend (SLDHOO):\n");

			for (int i = 0; i < orak.size(); i++) {
				JSONObject ora = (JSONObject) orak.get(i);
				JSONObject idopont = (JSONObject) ora.get("idopont");

				System.out.println("Tárgy: " + ora.get("targy"));
				System.out.println("Időpont: ");
				System.out.println("\tNap: " + idopont.get("nap"));
				System.out.println("\tTól: " + idopont.get("tol"));
				System.out.println("\tIg: " + idopont.get("ig"));
				System.out.println("Helyszín: " + ora.get("helyszin"));
				System.out.println("Oktató: " + ora.get("oktato"));
				System.out.println("Szak: " + ora.get("szak"));
				System.out.println("--------------------------------");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
