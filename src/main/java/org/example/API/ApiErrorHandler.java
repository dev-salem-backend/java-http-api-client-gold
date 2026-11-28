package org.example.API;

public class ApiErrorHandler {

    public String errorHandler(int statusCode) {
        String message = "";
        switch (statusCode) {

            case 200:{
                message = "success";
                break;
            }
            case 400:{
                message = "Bad request";
                break;
            }
            case 401:{
                message = "Unauthorized";
                break;
            }
            case 403:{
                message = "Forbidden";
                break;
            }
            case 404:{
                message = "Not found";
                break;
            }
            case 405:{
                message = "Method not allowed";
                break;
            }
            case 429:{
                message = "Too Many Requests";
                break;
            }
            case 500:{
                message = "Internal Server Error";
                break;
            }
            case 501:{
                message = "Not Implemented";
                break;
            }
            case 502:{
                message = "Bad Gateway";
                break;
            }
            case 503:{
                message = "Service Unavailable";
                break;
            }
            default:{
                message = "Unknown Error";
            }
        }
        return message;
    }
}
