package org.example.soapspringboot.client;

import org.example.soapspringboot.calculator.AddRequest;
import org.example.soapspringboot.calculator.AddResponse;
import org.example.soapspringboot.calculator.DivideRequest;
import org.example.soapspringboot.calculator.DivideResponse;
import org.example.soapspringboot.calculator.MultiplyRequest;
import org.example.soapspringboot.calculator.MultiplyResponse;
import org.example.soapspringboot.calculator.SubtractRequest;
import org.example.soapspringboot.calculator.SubtractResponse;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

public class CalculatorClient extends WebServiceGatewaySupport {

    public AddResponse add(double a, double b) {
        AddRequest request = new AddRequest();
        request.setA(a);
        request.setB(b);
        return (AddResponse) getWebServiceTemplate().marshalSendAndReceive("http://localhost:8080/ws", request);
    }

    public SubtractResponse subtract(double a, double b) {
        SubtractRequest request = new SubtractRequest();
        request.setA(a);
        request.setB(b);
        return (SubtractResponse) getWebServiceTemplate().marshalSendAndReceive("http://localhost:8080/ws", request);
    }

    public MultiplyResponse multiply(double a, double b) {
        MultiplyRequest request = new MultiplyRequest();
        request.setA(a);
        request.setB(b);
        return (MultiplyResponse) getWebServiceTemplate().marshalSendAndReceive("http://localhost:8080/ws", request);
    }

    public DivideResponse divide(double a, double b) {
        DivideRequest request = new DivideRequest();
        request.setA(a);
        request.setB(b);
        return (DivideResponse) getWebServiceTemplate().marshalSendAndReceive("http://localhost:8080/ws", request);
    }
}