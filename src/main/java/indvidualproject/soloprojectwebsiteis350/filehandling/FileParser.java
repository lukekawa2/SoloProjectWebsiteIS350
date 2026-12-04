package indvidualproject.soloprojectwebsiteis350.filehandling;

import indvidualproject.soloprojectwebsiteis350.converters.Conversion;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

//Contract that other classes will follow
public interface FileParser {

    List<Conversion> parse(InputStream inputStream)
        throws IOException;

}
