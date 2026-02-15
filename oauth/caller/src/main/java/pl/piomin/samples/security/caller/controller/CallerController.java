package pl.piomin.samples.security.caller.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/caller")
public class CallerController {

    private final RestClient restClient;

    public CallerController(RestClient restClient) {
        this.restClient = restClient;
    }

    @PreAuthorize("hasAuthority('SCOPE_TEST')")
    @GetMapping("/ping")
    public String ping() {
        String scopes = restClient
                .get()
                .uri("http://localhost:8040/callme/ping")
                .retrieve()
                .body(String.class);
        return "Callme scopes: " + scopes;
    }
}
