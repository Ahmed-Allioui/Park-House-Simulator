package de.hbrs.parkhaus.servlet;

import de.hbrs.parkhaus.adapter.CarAdapter;
import de.hbrs.parkhaus.config.GarageConfig;
import de.hbrs.parkhaus.config.GarageConfigAdapter;
import de.hbrs.parkhaus.controller.StatGarageController;
import de.hbrs.parkhaus.dto.Car;
import de.hbrs.parkhaus.dto.CarImpl;
import de.hbrs.parkhaus.factory.StatGarageControllerFactory;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.*;

import static de.hbrs.parkhaus.util.Command.*;

/**
 * common superclass for all servlets
 * groups all auxiliary common methods used in all servlets
 */
public abstract class ParkhausServlet extends HttpServlet {

    abstract String NAME();
    abstract String config(); // configuration of a single parking level
    protected final StatGarageController garageController;

    protected ParkhausServlet(GarageConfig config) {
        garageController = StatGarageControllerFactory.create(config);
    }

    /**
     * HTTP GET
     */
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        String cmd = request.getParameter("cmd");
        System.out.println( cmd + " requested: " + request.getQueryString());

        switch ( from(cmd) ) {
            case CONFIG:
                out.println( garageController.config() );
                break;
            case SUM:
                out.println( SUM + " = " + garageController.sumPrice() );
                break;
            case AVG:
                out.println( "price = " + garageController.avgPrice() + " time = " + garageController.avgTime() );
                break;
            case MIN:
                out.println( MIN + " = " + garageController.minPrice() );
                break;
            case MAX:
                out.println( MAX + " = " + garageController.maxPrice());
                break;
            case CARS:
                out.println( garageController.CarsState() );
                // out.println( garageController.departedCars() );
                // TODO: Send list of cars stored on the server to the client.
                // Cars are separated by comma.
                // Values of a single car are separated by slash.
                // Format: Nr, timer begin, duration, price, Ticket, color, space, client category, vehicle type, license (PKW Kennzeichen)
                // For example:
                // TODO replace by real list of cars
                // out.println("1/1648465400000/_/_/Ticket1/#0d1e0a/2/any/PKW/1,2/1648465499999/_/_/Ticket2/#dd10aa/3/any/PKW/2");
                break;
            case CHART:
                out.println( garageController.leavingCarsPricesChart() );
                // TODO send chart infos as JSON object to client
                break;
            case SUM_DAILY_GAIN:
                out.println( SUM_DAILY_GAIN + " = " + garageController.sumDailyGain() );
                break;
            case SUM_WEEKLY_GAIN:
                out.println( SUM_WEEKLY_GAIN + " = " + garageController.sumWeeklyGain() );
                break;
            case ACTUAL_COSTS:
                out.println( ACTUAL_COSTS + " = " + garageController.actualCosts() );
                break;
            case UNDO:
                garageController.undo();
                break;
            case REDO:
                garageController.redo();
                break;
            default:
                System.out.println("Invalid Command: " + request.getQueryString());
        }
    }

    /**
     * HTTP POST
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String body = getBody( request );
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        System.out.println( body );
        String[] params = body.split(",");
        String event = params[0];
        Car car;

        switch(from(event)){
            case ENTER:
                car = new CarImpl(new CarAdapter(params));
                out.println( garageController.enter(car) );  // locator value
                break;
            case LEAVE:
                car = new CarImpl(new CarAdapter(params));
                Car leaved = garageController.leave(car);
                out.println( leaved.price() * 100 );  // TODO
                break;
            case OCCUPIED:
                System.out.println(OCCUPIED);
            case INVALID:
                System.out.println(INVALID);
                System.out.println( body );
                break;
            case TOMCAT:
                out.println( getServletConfig().getServletContext().getServerInfo()
                        + getServletConfig().getServletContext().getMajorVersion()
                        + getServletConfig().getServletContext().getMinorVersion() );
                break;
            case CHANGE_MAX:
            case CHANGE_OPEN_FROM:
            case CHANGE_OPEN_TO:
            case CHANGE_DELAY:
            case CHANGE_SIMULATION_SPEED:
                garageController.configure(new GarageConfigAdapter(garageController.config(), params));
            default:
                System.out.println( body );
        }
    }

    // auxiliary methods used in HTTP request processing

    /**
     * @return the servlet context
     */
    ServletContext getContext(){
        return getServletConfig().getServletContext();
    }

    /**
     * @param request the HTTP POST request
     * @return the body of the request
     */
    String getBody( HttpServletRequest request ) throws IOException {

        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader bufferedReader = null;

        try {
            InputStream inputStream = request.getInputStream();
            if ( inputStream != null ) {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                char[] charBuffer = new char[128];
                int bytesRead;
                while ((bytesRead = bufferedReader.read(charBuffer)) > 0) {
                    stringBuilder.append(charBuffer, 0, bytesRead);
                }
            }
        } finally {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
        }
        return stringBuilder.toString();
    }

    @Override
    public void destroy() {
        System.out.println("Servlet destroyed.");
    }
}