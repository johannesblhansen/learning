package dk.johannes.basic_rest_app;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Slf4j
public class AsyncRestGetter {

    private final RestClient restClient = RestClient.create();

    @Async
    public void getHelloFromProducer(){
        String name = Thread.currentThread().getName();
        log.info("Hello From Thread: {}", name);
        ResponseEntity<String> forEntity = restClient.get()
//                .uri("http://localhost:8085/getSomethingAsync")
                .uri("http://my-producer-container:8085/getSomethingAsync")
                .retrieve()
                .toEntity(String.class);
        log.info("Response from producer for thread: {} - response: {}", name, forEntity.getStatusCode());
    }
}
