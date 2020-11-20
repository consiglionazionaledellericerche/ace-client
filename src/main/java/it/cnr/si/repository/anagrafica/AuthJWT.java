package it.cnr.si.repository.anagrafica;

import feign.Headers;
import feign.Param;
import feign.RequestLine;
import it.cnr.si.service.dto.anagrafica.AceJwt;

@Headers("Content-Type: application/x-www-form-urlencoded; charset=utf-8")
public interface AuthJWT {

    String SCOPE = "webclient";
    String TOKEN_GRANT = "password";
    String REFRESH_TOKEN_GRANT = "refresh_token";

    @RequestLine("POST /authentication/auth/oauth/token")
    @Headers("authorization: Basic YWNlOnRoaXNpc3NlY3JldA==")
    AceJwt getTokenFull(@Param("grant_type") String grantType,
                        @Param("scope") String scope,
                        @Param("username") String username,
                        @Param("password") String password);

    default AceJwt getToken(@Param("username") String username, @Param("password") String password) {
        return getTokenFull(TOKEN_GRANT, SCOPE, username, password);
    }

    @RequestLine("POST /authentication/auth/oauth/token")
    @Headers("authorization: Basic YWNlOnRoaXNpc3NlY3JldA==")
    AceJwt getRefreshedTokenFull(@Param("grant_type") String grantType,
                                 @Param("scope") String scope,
                                 @Param("refresh_token") String refreshToken);

    default AceJwt getRefreshedToken(@Param("refresh_token") String refreshToken) {
        return getRefreshedTokenFull(REFRESH_TOKEN_GRANT, SCOPE, refreshToken);
    }


}

