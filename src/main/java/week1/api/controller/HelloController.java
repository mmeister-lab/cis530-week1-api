/*
    Bellevue University. (2026). Assignment 1.2 - Spring Boot
        Project Setup and First REST API. CIS 530 Server-Side
        Development.

    Modified by M. Meister, 2026.
*/
package week1.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;
/*
 REST controller for the Week 1 API application.
 Provides endpoints for retrieving a welcome message
 and basic course and technology information.
 */
@RestController
/*Establish the base URL path for all endpoints in the controller.*/
@RequestMapping("/api")
public class HelloController {

    /*
     Processes an HTTP GET request to the /hello endpoint.
     This method does not require any parameters.
     return String containing a plain text welcome message.
     */
    @GetMapping("/hello")
    public String hello() {
    /*Return a message as plain text*/
   return  "Meister, Welcome to CIS-530  Server-Side Development!";
    }
    /**
     * Processes an HTTP GET request to the /info endpoint.
     * This method does not require any parameters.
     *
     * @return Map containing course, week, and technology
     *         information that is serialized into JSON.
     */
    @GetMapping("/info")
    public Map<String,Object> info() {
        /*create a map that maintains that formats the key-value pairs*/
        Map<String,Object> data = new LinkedHashMap<>();
        /*Populate the map with key-value pairs for the JSON response.*/
        data.put("course","CIS 530");
        data.put("week",1);
        data.put("technology","Spring Boot 4");
        data.put("courseName", "Server-Side Development");
        data.put("language", "Java");
        data.put("buildTool", "Maven");
        data.put("project", "REST API");
        /*Spring Boot automatically serializes the map into JSON.*/
        return data;
    }

}
