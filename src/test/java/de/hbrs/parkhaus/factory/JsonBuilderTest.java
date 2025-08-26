package de.hbrs.parkhaus.factory;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;


import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonBuilderTest {

    private JsonBuilder underTest;
    ArrayList<Object> xValues=new ArrayList();
    ArrayList<Double> yValues=new ArrayList();
    @Test
    @DisplayName("Return value is expected string")
     void XYlistValue() {
        xValues.add("Car_1");
        xValues.add("Car_2");
        xValues.add("Car_3");
        xValues.add("Car_4");
        yValues.add(1D);
        yValues.add(2D);
        yValues.add(3D);
        yValues.add(4D);

        assertEquals("{\"data\":[{\"x\":[\"Car_1\",\"Car_2\",\"Car_3\",\"Car_4\"],\"y\":[1.0,2.0,3.0,4.0],\"type\":\"bar\"}]}", underTest.buildChartJson(xValues,yValues , "bar"));

    }


    @Test
    @DisplayName("Return value is valid json structure")
    void buildChartJson_Structure() {
        JsonReader jsonReader = Json.createReader(new StringReader(underTest.buildChartJson(xValues,yValues , "bar")));

        JsonObject jsonObject = jsonReader.readObject();

        JsonReader jsonReader_2 = Json.createReader(new StringReader("{\"data\":[{\"x\":[],\"y\":[],\"type\":\"bar\"}]}"));

        JsonObject jsonObject_2 = jsonReader_2.readObject();
        assertEquals(jsonObject_2, jsonObject);

    }
}