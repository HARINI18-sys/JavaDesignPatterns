abstract class Document {
    abstract void open();

    abstract void save();
}

class WordDocument extends Document {
    void open() {
        System.out.println("Opening Word Document");
    }

    void save() {
        System.out.println("Saving Word Document");
    }
}

class PdfDocument extends Document {
    void open() {
        System.out.println("Opening PDF Document");
    }

    void save() {
        System.out.println("Saving PDF Document");
    }
}

abstract class DocumentFactory {
    abstract Document createDocument();
}

class WordFactory extends DocumentFactory {
    Document createDocument() {
        return new WordDocument();
    }
}

class PdfFactory extends DocumentFactory {
    Document createDocument() {
        return new PdfDocument();
    }
}

public class FactoryMethodPatternExample {
    public static void main(String[] args) {
        DocumentFactory wordFactory = new WordFactory();
        Document word = wordFactory.createDocument();
        word.open();
        word.save();

        DocumentFactory pdfFactory = new PdfFactory();
        Document pdf = pdfFactory.createDocument();
        pdf.open();
        pdf.save();
    }
}