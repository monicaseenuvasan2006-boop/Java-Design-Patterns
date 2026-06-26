package FactoryDesignPattern;

public class Test {
	public static void main(String[] args) {
		DocumentFactory factory = new ExcelFactory();

        Document doc = factory.createDocument();
        
        doc.open();
        
        DocumentFactory factory1 = new WordFactory();

        Document doc1 = factory1.createDocument();
        
        doc1.open();
        
        DocumentFactory factory2 = new PdfFactory();

        Document doc2 = factory2.createDocument();
        
        doc2.open();
	}

}
