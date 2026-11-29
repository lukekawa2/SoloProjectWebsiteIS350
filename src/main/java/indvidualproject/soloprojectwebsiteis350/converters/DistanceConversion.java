package indvidualproject.soloprojectwebsiteis350.converters;

public class DistanceConversion extends Conversion {
    public DistanceConversion(double startValue, String startType, String newType) {
        super(startValue, startType, newType);
    }
    //Does the conversion math to get miles to km or vice versa. Using if statement because there is only two types so no need for a switch
    @Override
    public double convert() {

        if (startType.equalsIgnoreCase("miles") && newType.equalsIgnoreCase("km")) {
            newValue = startValue * 1.609344;
        } else if (startType.equalsIgnoreCase("km") && newType.equalsIgnoreCase("miles")) {
            newValue = startValue * 0.62137119;
        }
        return newValue;
    }


}

