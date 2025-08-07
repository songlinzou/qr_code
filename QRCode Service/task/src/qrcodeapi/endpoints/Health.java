package qrcodeapi.endpoints;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Health {

    @GetMapping("api/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok().build();
    }
}
