package de.hbrs.parkhaus.factory;

import javax.json.Json;
import javax.json.JsonArrayBuilder;
import javax.json.JsonObjectBuilder;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;

import static de.hbrs.parkhaus.util.ChartAttribute.*;

public class JsonBuilder {

    public static String buildChartJson(List<Object> xValues, List<Double> yValues, String type) {
        JsonArrayBuilder x = Json.createArrayBuilder(xValues), y = Json.createArrayBuilder(yValues);
        JsonArrayBuilder data = Json.createArrayBuilder();
        data.add(Json.createObjectBuilder()
                .add(X, x)
                .add(Y, y)
                .add(TYPE, type));
        JsonObjectBuilder object = Json.createObjectBuilder().add(DATA, data);
        try(Writer writer = new StringWriter()) {
            Json.createWriter(writer).write(object.build());
            return writer.toString();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return null;
    }
}
