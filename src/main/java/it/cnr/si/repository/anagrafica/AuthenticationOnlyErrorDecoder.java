package it.cnr.si.repository.anagrafica;

import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "ace.url")
public class AuthenticationOnlyErrorDecoder implements ErrorDecoder {

    private ErrorDecoder inner = new ErrorDecoder.Default();

    public Exception decode(String methodKey, Response response) {
        if (response.status() == 401) {
            throw new RetryableAuthenticationException(
                    "Authentication expired",
                    null);
        } else {
            return inner.decode(methodKey, response);
        }
    }
}
