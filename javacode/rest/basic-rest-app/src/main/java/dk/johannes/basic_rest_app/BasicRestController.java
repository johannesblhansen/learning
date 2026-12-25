package dk.johannes.basic_rest_app;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@Slf4j
@RestController
public class BasicRestController {

    //Used for testing variables from docker
//    @Value("${my.env.thing}")
//    private String myEnvThingString;

    private final AsyncRestGetter asyncRestGetter;
    private final RestClient restClient = RestClient.create();

    public BasicRestController(AsyncRestGetter asyncRestGetter) {
        this.asyncRestGetter = asyncRestGetter;
    }

    @GetMapping("/hello")
    public ResponseEntity<String> getHello(){
  //      System.out.println(myEnvThingString);
        //The my-producer-container is the url to be used inside a docker container, not used when starting directly on the machine
        String body = restClient.get()
                .uri("http://my-producer-container:8085/getSomething") //Todo make property
//                .uri("http://localhost:8085/getSomething")
                .retrieve()
                .body(String.class);

        return ResponseEntity.ok("Hello from in here and response from producer is: " + body);
    }

    @GetMapping("/helloAsync")
    public ResponseEntity<String> getHelloAsync(){
        for (int i = 0; i < 100; i++) {
            log.info("Starting thread: {}", i);
            asyncRestGetter.getHelloFromProducer();
        }
        String body = "All threads started";
        return ResponseEntity.ok("Hello from in here and response from producer is: " + body);
    }


}
