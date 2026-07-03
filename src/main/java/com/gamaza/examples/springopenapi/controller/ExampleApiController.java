package com.gamaza.examples.springopenapi.controller;

import com.gamaza.examples.springopenapi.generated.controller.ExampleApi;
import com.gamaza.examples.springopenapi.generated.dto.Body;
import com.gamaza.examples.springopenapi.generated.dto.ResponseDto;
import com.gamaza.examples.springopenapi.service.ExampleApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExampleApiController implements ExampleApi {

    // Injected services
    private final ExampleApiService service;

    public ExampleApiController(ExampleApiService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<ResponseDto> getExample() {
        return ResponseEntity.ok(
                service.get()
        );
    }

    @Override
    public ResponseEntity<ResponseDto> getIdExample(Long id) {
        return ResponseEntity.ok(
                service.getId(id)
        );
    }

    @Override
    public ResponseEntity<ResponseDto> getNameExample(String name) {
        return ResponseEntity.ok(
                service.getName(name)
        );
    }

    @Override
    public ResponseEntity<ResponseDto> postExample(Body body) {
        return ResponseEntity.ok(
                service.post(body)
        );
    }

}
