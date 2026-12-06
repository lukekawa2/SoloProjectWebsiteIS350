package indvidualproject.soloprojectwebsiteis350;

import indvidualproject.soloprojectwebsiteis350.converters.Conversion;
import indvidualproject.soloprojectwebsiteis350.converters.DistanceConversion;
import indvidualproject.soloprojectwebsiteis350.converters.WeightConversion;
import indvidualproject.soloprojectwebsiteis350.converters.MoneyConversion;
import indvidualproject.soloprojectwebsiteis350.filehandling.FileHandler;
import indvidualproject.soloprojectwebsiteis350.filehandling.FileParser;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@MultipartConfig
@WebServlet(name = "Converter Servlet", value = "/convert")
public class ConverterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Part uploadedFile = request.getPart("conversionFile");
        if (uploadedFile != null && uploadedFile.getSize()>0){
            String fileName = uploadedFile.getSubmittedFileName();

            FileHandler fileHandler = new FileHandler();
            FileParser fileParser = fileHandler.getParser(fileName);

            if (fileParser == null){
            response.getWriter().println(
                    "Please upload only .txt or .pdf file types");
            return;
            }
            List<Conversion> conversions = fileParser.parse(uploadedFile.getInputStream());
            for (Conversion conversion : conversions){ conversion.convert();}

            request.setAttribute("conversions", conversions);
            request.getRequestDispatcher("result.jsp").forward(request, response);

            return;
        }
        IO.println("value Parameter:"
        +request.getParameter("value"));
        double value = Double.parseDouble(request.getParameter("value"));

        String converterType = request.getParameter("converterType");
        String startType = request.getParameter("startType");
        String newType = request.getParameter("newType");
        Conversion converter = null;

        switch (converterType.toLowerCase()) {
            case "distance":
                converter = new DistanceConversion(value, startType, newType);
                break;
            case "weight":
                converter = new WeightConversion(value, startType, newType);
                break;
            case "money":
                converter = new MoneyConversion(value, startType, newType);
                break;
        }
        if (converter == null){
            response.getWriter().println("Error: Invalid converter type selected");
            return;
        }

        double result = converter.convert();
        request.setAttribute("startValue", value);
        request.setAttribute("startType", startType);
        request.setAttribute("newType", newType);
        request.setAttribute("result", result);

        request.getRequestDispatcher("result.jsp").forward(request, response);

    }
}