package com.gamaza.examples.springopenapi.service.impl;

import com.gamaza.examples.springopenapi.exception.NotFoundException;
import com.gamaza.examples.springopenapi.generated.dto.Body;
import com.gamaza.examples.springopenapi.generated.dto.ResponseDto;
import com.gamaza.examples.springopenapi.service.ExampleApiService;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class ExampleServiceImpl implements ExampleApiService {

    // Class constants
    private static final Random RANDOM = new Random();

    @Override
    public ResponseDto get() {
        if (RANDOM.nextBoolean()) {
            return new ResponseDto("Hello world!");
        }
        throw new NotFoundException();
    }

    @Override
    public ResponseDto post(Body body) {
        if (RANDOM.nextBoolean()) {
            return new ResponseDto(
                    String.format("Hello world with body [id=%d, name=%s]!", body.getId(), body.getName())
            );
        }
        throw new NotFoundException();
    }

    @Override
    public ResponseDto getId(Long id) {
        if (RANDOM.nextBoolean()) {
            return new ResponseDto(
                    String.format("Hello world with ID %d!", id)
            );
        }
        throw new NotFoundException();
    }

    @Override
    public ResponseDto getName(String name) {
        if (RANDOM.nextBoolean()) {
            return new ResponseDto(
                    String.format("Hello world with name %s!", name)
            );
        }
        throw new NotFoundException();
    }

}
