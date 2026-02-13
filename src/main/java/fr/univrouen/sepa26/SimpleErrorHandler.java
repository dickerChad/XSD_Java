package fr.univrouen.sepa26;

import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

public class SimpleErrorHandler implements ErrorHandler {

    private boolean errorOccured = false;

    @Override
    public void warning(SAXParseException e) {
        System.out.println("[WARNING] " + format(e));
        errorOccured = true;
    }
    
    @Override
    public void error(SAXParseException e) {
        System.out.println("[ERROR] " + format(e));
        errorOccured = true;
    }

    @Override
    public void fatalError(SAXParseException e) {
        System.out.println("[FATAL] " + format(e));
        errorOccured = true;
    }

    private String format(SAXParseException e) {
        return "Line " + e.getLineNumber() + ", Column " + e.getColumnNumber() + " : " + e.getMessage();
    }

    public boolean hasError() {
        return errorOccured;
    }
}
