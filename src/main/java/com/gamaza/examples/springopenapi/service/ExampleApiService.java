package com.gamaza.examples.springopenapi.service;

import com.gamaza.examples.springopenapi.generated.dto.Body;
import com.gamaza.examples.springopenapi.generated.dto.ResponseDto;

/**
 * An example Service
 */
public interface ExampleApiService {

    /**
     * Example GET method
     *
     * @return The generated response
     */
    ResponseDto get();

    /**
     * Example POST method
     *
     * @param body The request body
     * @return The generated response
     */
    ResponseDto post(Body body);

    /**
     * Example GET by ID method
     *
     * @param id The ID parameter
     * @return The generated response
     */
    ResponseDto getId(Long id);

    /**
     * Example GET by name method
     *
     * @param name The name parameter
     * @return The generated response
     */
    ResponseDto getName(String name);

}
