// this class is a ctrller to handle http request
// creates bean for it, obj created by spring and mapped to the ctrller.
// get- only for reading for server.
// default error mapping. if you enter other page auto white page error.

package org.example.FirstSpring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String Hello(){
        return "Hello World!";
    }

    @PostMapping("/hello")
    public String HelloPost(@RequestBody String name){
        System.out.println("Hello, today is July 3, 2026, it is Friday !!!");
        System.out.println("feature request for Pull Request");
        System.out.println("changes in GitHub");
        return "Hello " + name +"!";
    }
}
