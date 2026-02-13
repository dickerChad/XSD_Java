package fr.univrouen.sepa26;

import static org.junit.jupiter.api.Assertions.*;

import java.io.InputStream;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

public class TestXML {

    @Test
    public void testResources() {
        boolean error = false;

        // Vérification du fichier XSD
        InputStream xsd = getClass().getResourceAsStream("/sepa26.tp1.xsd");
        if (xsd == null) {
            System.out.println("Erreur : fichier sepa.xsd introuvable");
            error = true;
        }

        // Vérification du fichier XML
        InputStream xml = getClass().getResourceAsStream("/sepa26.tp2a.xml");
        if (xml == null) {
            System.out.println("Erreur : fichier tp2a.xml introuvable");
            error = true;
        }

        assertFalse(error);
    }

    @Test
    public void test_with_DOM() {
        try {
            InputStream xsdStream = getClass().getResourceAsStream("/sepa26.tp1.xsd");
            assertNotNull(xsdStream, "XSD introuvable");

            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new StreamSource(xsdStream));

            SimpleErrorHandler errorHandler = new SimpleErrorHandler();
            Validator validator = schema.newValidator();
            validator.setErrorHandler(errorHandler);

            InputStream xmlStream = getClass().getResourceAsStream("/sepa26.tp2a.xml");
            assertNotNull(xmlStream, "XML introuvable");

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder builder = dbf.newDocumentBuilder();
            Document doc = builder.parse(xmlStream);

            validator.validate(new DOMSource(doc));

            System.out.println("DOM validation OK");
            assertFalse(errorHandler.hasError(), "Le fichier XML devrait être valide");

        } catch (Exception e) {
            e.printStackTrace();
            fail("DOM validation failed: " + e.getMessage());
        }
    }

    
    @Test
    public void test_with_SAX() {
        try {
            // Charger le schéma XSD
            InputStream xsdStream = getClass().getResourceAsStream("/sepa26.tp1.xsd");
            assertNotNull(xsdStream, "XSD introuvable");

            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new StreamSource(xsdStream));

            // Configurer SAX
            SAXParserFactory spf = SAXParserFactory.newInstance();
            spf.setNamespaceAware(true);
            spf.setSchema(schema);

            SAXParser parser = spf.newSAXParser();
            XMLReader reader = parser.getXMLReader();
            SimpleErrorHandler errorHandler = new SimpleErrorHandler();
            reader.setErrorHandler(errorHandler);

            // Charger le XML
            InputStream xmlStream = getClass().getResourceAsStream("/sepa26.tp2b.xml");
            assertNotNull(xmlStream, "XML introuvable");

            reader.parse(new InputSource(xmlStream));

            System.out.println("SAX validation OK");
            assertFalse(errorHandler.hasError(), "Le fichier XML devrait être valide");

        } catch (Exception e) {
            e.printStackTrace();
            fail("SAX validation failed: " + e.getMessage());
        }
    }

}
