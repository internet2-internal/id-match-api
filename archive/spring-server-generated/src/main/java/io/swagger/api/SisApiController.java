package io.swagger.api;

import io.swagger.model.InlineResponse200;
import io.swagger.model.InlineResponse400;
import io.swagger.model.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.*;
import javax.validation.Valid;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;
import java.util.Map;
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2020-09-18T00:44:36.737Z[GMT]")
@Controller
public class SisApiController implements SisApi {

    private static final Logger log = LoggerFactory.getLogger(SisApiController.class);

    private final ObjectMapper objectMapper;

    private final HttpServletRequest request;

    @org.springframework.beans.factory.annotation.Autowired
    public SisApiController(ObjectMapper objectMapper, HttpServletRequest request) {
        this.objectMapper = objectMapper;
        this.request = request;
    }

    public ResponseEntity<List<Person>> sisGet(@ApiParam(value = "Limits the number of items on a page") @Valid @RequestParam(value = "limit", required = false) Integer limit
,@ApiParam(value = "Specifies the page number of the artists to be displayed") @Valid @RequestParam(value = "offset", required = false) Integer offset
) {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<List<Person>>(objectMapper.readValue("[ {\n  \"identifier\" : [ {\n    \"id\" : \"id\",\n    \"type\" : \"type\"\n  }, {\n    \"id\" : \"id\",\n    \"type\" : \"type\"\n  } ],\n  \"emailAddress\" : [ {\n    \"address\" : \"address\",\n    \"verified\" : \"verified\",\n    \"type\" : \"type\"\n  }, {\n    \"address\" : \"address\",\n    \"verified\" : \"verified\",\n    \"type\" : \"type\"\n  } ],\n  \"names\" : [ {\n    \"given\" : \"given\",\n    \"type\" : \"type\",\n    \"family\" : \"family\"\n  }, {\n    \"given\" : \"given\",\n    \"type\" : \"type\",\n    \"family\" : \"family\"\n  } ],\n  \"address\" : [ {\n    \"country\" : \"country\",\n    \"streetAddress\" : \"streetAddress\",\n    \"formatted\" : \"formatted\",\n    \"postalCode\" : \"postalCode\",\n    \"locality\" : \"locality\",\n    \"verified\" : \"verified\",\n    \"language\" : \"language\",\n    \"region\" : \"region\",\n    \"type\" : \"type\",\n    \"room\" : \"room\"\n  }, {\n    \"country\" : \"country\",\n    \"streetAddress\" : \"streetAddress\",\n    \"formatted\" : \"formatted\",\n    \"postalCode\" : \"postalCode\",\n    \"locality\" : \"locality\",\n    \"verified\" : \"verified\",\n    \"language\" : \"language\",\n    \"region\" : \"region\",\n    \"type\" : \"type\",\n    \"room\" : \"room\"\n  } ],\n  \"telephoneNumber\" : [ {\n    \"number\" : \"number\",\n    \"type\" : \"type\"\n  }, {\n    \"number\" : \"number\",\n    \"type\" : \"type\"\n  } ],\n  \"gender\" : \"gender\",\n  \"sorId\" : 0,\n  \"dateOfBirth\" : \"dateOfBirth\",\n  \"primaryAffiliation\" : \"primaryAffiliation\"\n}, {\n  \"identifier\" : [ {\n    \"id\" : \"id\",\n    \"type\" : \"type\"\n  }, {\n    \"id\" : \"id\",\n    \"type\" : \"type\"\n  } ],\n  \"emailAddress\" : [ {\n    \"address\" : \"address\",\n    \"verified\" : \"verified\",\n    \"type\" : \"type\"\n  }, {\n    \"address\" : \"address\",\n    \"verified\" : \"verified\",\n    \"type\" : \"type\"\n  } ],\n  \"names\" : [ {\n    \"given\" : \"given\",\n    \"type\" : \"type\",\n    \"family\" : \"family\"\n  }, {\n    \"given\" : \"given\",\n    \"type\" : \"type\",\n    \"family\" : \"family\"\n  } ],\n  \"address\" : [ {\n    \"country\" : \"country\",\n    \"streetAddress\" : \"streetAddress\",\n    \"formatted\" : \"formatted\",\n    \"postalCode\" : \"postalCode\",\n    \"locality\" : \"locality\",\n    \"verified\" : \"verified\",\n    \"language\" : \"language\",\n    \"region\" : \"region\",\n    \"type\" : \"type\",\n    \"room\" : \"room\"\n  }, {\n    \"country\" : \"country\",\n    \"streetAddress\" : \"streetAddress\",\n    \"formatted\" : \"formatted\",\n    \"postalCode\" : \"postalCode\",\n    \"locality\" : \"locality\",\n    \"verified\" : \"verified\",\n    \"language\" : \"language\",\n    \"region\" : \"region\",\n    \"type\" : \"type\",\n    \"room\" : \"room\"\n  } ],\n  \"telephoneNumber\" : [ {\n    \"number\" : \"number\",\n    \"type\" : \"type\"\n  }, {\n    \"number\" : \"number\",\n    \"type\" : \"type\"\n  } ],\n  \"gender\" : \"gender\",\n  \"sorId\" : 0,\n  \"dateOfBirth\" : \"dateOfBirth\",\n  \"primaryAffiliation\" : \"primaryAffiliation\"\n} ]", List.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<List<Person>>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<List<Person>>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<Void> sisPost(@ApiParam(value = "" ,required=true )  @Valid @RequestBody Person body
) {
        String accept = request.getHeader("Accept");
        return new ResponseEntity<Void>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<InlineResponse200> sisSorIdGet(@ApiParam(value = "",required=true) @PathVariable("sorId") String sorId
) {
        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            try {
                return new ResponseEntity<InlineResponse200>(objectMapper.readValue("{\n  \"artist_name\" : \"artist_name\",\n  \"albums_recorded\" : 0,\n  \"artist_genre\" : \"artist_genre\"\n}", InlineResponse200.class), HttpStatus.NOT_IMPLEMENTED);
            } catch (IOException e) {
                log.error("Couldn't serialize response for content type application/json", e);
                return new ResponseEntity<InlineResponse200>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<InlineResponse200>(HttpStatus.NOT_IMPLEMENTED);
    }

}
