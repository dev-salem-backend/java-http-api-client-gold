package org.example.API;

public class ApiErrorHandler {

    public void errorHandler(int statusCode) {
        switch (statusCode) {
            case 200:{
                System.out.println("success");
                break;
            }
            case 400:{
                System.out.println("Bad request");
                break;
            }
            case 401:{
                System.out.println("Unauthorized");
                break;
            }
            case 403:{
                System.out.println("Forbidden");
                break;
            }
            case 404:{
                System.out.println("Not found");
                break;
            }
            case 405:{
                System.out.println("Method not allowed");
                break;
            }
            case 429:{
                System.out.println("Too Many Requests");
                break;
            }
            case 500:{
                System.out.println("Internal Server Error");
                break;
            }
            case 501:{
                System.out.println("Not Implemented");
                break;
            }
            case 502:{
                System.out.println("Bad Gateway");
                break;
            }
            case 503:{
                System.out.println("Service Unavailable");
                break;
            }
            default:{
                System.out.println("Unknown Error");
            }
        }
    }
}
