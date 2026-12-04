package indvidualproject.soloprojectwebsiteis350.filehandling;
import indvidualproject.soloprojectwebsiteis350.converters.Conversion;
import indvidualproject.soloprojectwebsiteis350.converters.MoneyConversion;
import indvidualproject.soloprojectwebsiteis350.converters.WeightConversion;
import indvidualproject.soloprojectwebsiteis350.converters.DistanceConversion;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.ArrayList;


public class PdfParser implements FileParser {
    @Override
    public List<Conversion> parse(InputStream inputStream)
    throws IOException{
        List<Conversion> conversions = new ArrayList<>();

        PDDocument document = Loader.loadPDF(inputStream.readAllBytes());
        PDFTextStripper stripper = new PDFTextStripper();

        String text = stripper.getText(document);
        document.close();

        String[]lines = text.split("\n");
        for(String line : lines){
            String[]parts=line.split(",");
            if(parts.length!=3){
                continue;
            }
            double value = Double.parseDouble(parts[0].trim());
            String startType = parts[1].trim();
            String newType = parts[2].trim();
            Conversion conversion = createConversion(value, startType, newType);
            if (conversion != null) {
                conversions.add(conversion);
            }
        }
        return conversions;
    }
    private Conversion createConversion(double value, String startType, String newType) {
        //distance conversion
        if (startType.equalsIgnoreCase("miles") || startType.equalsIgnoreCase("km")) {
            return new DistanceConversion(value, startType, newType);
        }

        //weight conversion
        if (startType.equalsIgnoreCase("lbs") || startType.equalsIgnoreCase("kg")) {
            return new WeightConversion(value, startType, newType);
        }
        //money conversion
        if (startType.equalsIgnoreCase("euro") || startType.equalsIgnoreCase("usd") || startType.equalsIgnoreCase("pounds")) {
            return new MoneyConversion(value, startType, newType);
        }

        return null;
    }
}
