package indvidualproject.soloprojectwebsiteis350.filehandling;

public class FileHandler {
    public FileParser getParser(String fileName) {
        if (fileName == null) {
            return null;
        }
        String lowerCaseFileName = fileName.toLowerCase();
        if (lowerCaseFileName.endsWith(".txt")) {
            return new TxtParser();
        }
        if (lowerCaseFileName.endsWith(".pdf")){
            return new PdfParser();
        }
        return null;
    }
}
