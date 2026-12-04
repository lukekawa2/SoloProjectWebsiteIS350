package indvidualproject.soloprojectwebsiteis350.filehandling;

import indvidualproject.soloprojectwebsiteis350.converters.Conversion;
import indvidualproject.soloprojectwebsiteis350.converters.DistanceConversion;
import indvidualproject.soloprojectwebsiteis350.converters.MoneyConversion;
import indvidualproject.soloprojectwebsiteis350.converters.WeightConversion;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TxtParser implements FileParser {
    @Override
    public List<Conversion> parse(InputStream inputStream)
        throws IOException {
        List<Conversion> conversions = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");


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

