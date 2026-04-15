package com.areaofshap.area;
import com.area.*;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class AreaEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/area";

    // ==================== CIRCLE ====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CircleAreaRequest")
    @ResponsePayload
    public CircleAreaResponse calculateCircleArea(@RequestPayload CircleAreaRequest request) {
        CircleAreaResponse response = new CircleAreaResponse();

        double radius = request.getRadius();                    // Fixed: was getRectangle()
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than 0");
        }
        double area = Math.PI * Math.pow(radius, 2);

        response.setCircleArea(Math.round(area * 100.0) / 100.0);
        return response;
    }

    // ==================== SQUARE ====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "SquareAreaRequest")
    @ResponsePayload
    public SquareAreaResponse calculateSquareArea(@RequestPayload SquareAreaRequest request) {
        SquareAreaResponse response = new SquareAreaResponse();
        if (request.getSide() <= 0) {
            throw new IllegalArgumentException("Side must be greater than 0");
        }

        double area = Math.pow(request.getSide(), 2);
        response.setSquareArea(Math.round(area * 100.0) / 100.0);
        return response;
    }

    // ==================== RECTANGLE ====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RectangleAreaRequest")
    @ResponsePayload
    public RectangleAreaResponse calculateRectangleArea(@RequestPayload RectangleAreaRequest request) {
        RectangleAreaResponse response = new RectangleAreaResponse();
        if (request.getLength() <= 0) {
            throw new IllegalArgumentException("Length must be greater than 0");
        }
        if (request.getWidth() <= 0) {
            throw new IllegalArgumentException("Width must be greater than 0");
        }
        double area = request.getLength() * request.getWidth();
        response.setRectangleArea(Math.round(area * 100.0) / 100.0);
        return response;
    }

    // ==================== PARALLELOGRAM ====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ParallelogramAreaRequest")
    @ResponsePayload
    public ParallelogramAreaResponse calculateParallelogramArea(@RequestPayload ParallelogramAreaRequest request) {
        ParallelogramAreaResponse response = new ParallelogramAreaResponse();

        if (request.getBase() <= 0) {
            throw new IllegalArgumentException("Base must be greater than 0");
        }
        if (request.getHeight() <= 0) {
            throw new IllegalArgumentException("Height must be greater than 0");
        }
        double area = request.getBase() * request.getHeight();
        response.setParallelogramArea(Math.round(area * 100.0) / 100.0);
        return response;
    }

    // ==================== TRIANGLE ====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "TriangleAreaRequest")
    @ResponsePayload
    public TriangleAreaResponse calculateTriangleArea(@RequestPayload TriangleAreaRequest request) {
        TriangleAreaResponse response = new TriangleAreaResponse();
        if (request.getHeight() <= 0) {
            throw new IllegalArgumentException("Height must be greater than 0");
        }
        if (request.getBase() <= 0) {
            throw new IllegalArgumentException("Base must be greater than 0");
        }
        double area = (request.getBase() * request.getHeight()) / 2;
        response.setTriangleArea(Math.round(area * 100.0) / 100.0);
        return response;
    }
}