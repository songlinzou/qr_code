package qrcodeapi.response;

import org.springframework.http.ResponseEntity;
import qrcodeapi.error.ErrorMessage;

public class Response {
    public static ResponseEntity<ErrorMessage> errorResponse(ErrorMessage error) {
        return ResponseEntity
                .badRequest()
                .body(error);
    }
}
