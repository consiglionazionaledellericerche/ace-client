package it.cnr.si.repository.anagrafica;

import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;

@Component
@ConditionalOnProperty(name = "ace.url")
public class AuthenticationOnlyErrorDecoder implements ErrorDecoder {

    private ErrorDecoder inner = new ErrorDecoder.Default();

    public Exception decode(String methodKey, Response response) {
        if (response.status() == 401) {
            throw new RetryableAuthenticationException(
                    401,
                    "Authentication expired",
                    null,
                    null,
                    null
            );
        } else {
            return inner.decode(methodKey, response);
        }
    }
}
