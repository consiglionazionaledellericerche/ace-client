package it.cnr.si.repository.anagrafica;

import feign.Response;
import feign.codec.ErrorDecoder;
import it.cnr.si.service.AceURLCondition;
import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Component;

@Component
@Conditional(AceURLCondition.class)
public class AuthenticationOnlyErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder inner = new ErrorDecoder.Default();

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
