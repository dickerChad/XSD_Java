package fr.univrouen.sepa26;

import static org.junit.jupiter.api.Assertions.*;

import java.io.InputStream;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;

/**
 * Test de validation de fichiers XML non-valides
 */
public class TestInvalidXML {

    @Test
    public void test_invalid_BIC_with_DOM() {
        try {
            InputStream xsdStream = getClass().getResourceAsStream("/sepa26.tp1.xsd");
            assertNotNull(xsdStream, "XSD introuvable");

            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new StreamSource(xsdStream));

            SimpleErrorHandler errorHandler = new SimpleErrorHandler();
            Validator validator = schema.newValidator();
            validator.setErrorHandler(errorHandler);

            InputStream xmlStream = getClass().getResourceAsStream("/sepa26.tp2c.xml");
            assertNotNull(xmlStream, "XML introuvable");

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder builder = dbf.newDocumentBuilder();
            Document doc = builder.parse(xmlStream);

            validator.validate(new DOMSource(doc));

            System.out.println("Validation du fichier tp2c.xml (BIC invalide)");
            assertTrue(errorHandler.hasError(), "Le fichier XML devrait être invalide (BIC incorrect)");

        } catch (Exception e) {
            e.printStackTrace();
            fail("DOM validation failed: " + e.getMessage());
        }
    }

    @Test
    public void test_missing_element_with_DOM() {
        try {
            InputStream xsdStream = getClass().getResourceAsStream("/sepa26.tp1.xsd");
            assertNotNull(xsdStream, "XSD introuvable");

            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new StreamSource(xsdStream));

            SimpleErrorHandler errorHandler = new SimpleErrorHandler();
            Validator validator = schema.newValidator();
            validator.setErrorHandler(errorHandler);

            InputStream xmlStream = getClass().getResourceAsStream("/sepa26.tp2d.xml");
            assertNotNull(xmlStream, "XML introuvable");

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder builder = dbf.newDocumentBuilder();
            Document doc = builder.parse(xmlStream);

            validator.validate(new DOMSource(doc));

            System.out.println("Validation du fichier tp2d.xml (élément manquant + IBAN invalide)");
            assertTrue(errorHandler.hasError(), "Le fichier XML devrait être invalide (élément manquant)");

        } catch (Exception e) {
            e.printStackTrace();
            fail("DOM validation failed: " + e.getMessage());
        }
    }
}

