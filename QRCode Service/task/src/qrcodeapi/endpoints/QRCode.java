package qrcodeapi.endpoints;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import qrcodeapi.error.ErrorMessage;
import qrcodeapi.qrimage.QRImage;

import java.util.Set;

import static qrcodeapi.response.Response.errorResponse;

@RestController
public class QRCode {
    QRImage image;

    @GetMapping("api/qrcode")
    public ResponseEntity<?> qrCode(@RequestParam(defaultValue = "250") Integer size,
                       @RequestParam(defaultValue = "png") String type,
                       @RequestParam String contents,
                       @RequestParam(defaultValue = "L") Character correction) {

        if (contents == null || contents.isBlank()) {
            ErrorMessage error = new ErrorMessage("Contents cannot be null or blank");
            return errorResponse(error);
        }

        if (size < 150 || size > 350) {
            ErrorMessage error = new ErrorMessage("Image size must be between 150 and 350 pixels");
            return errorResponse(error);
        }

        if (! Set.of('L', 'M', 'Q', 'H').contains(correction)) {
            ErrorMessage error = new ErrorMessage("Permitted error correction levels are L, M, Q, H");
            return errorResponse(error);
        }

        if (!Set.of("png", "jpeg", "gif").contains(type)) {
            ErrorMessage error = new ErrorMessage("Only png, jpeg and gif image types are supported");
            return errorResponse(error);
        }

        image = new QRImage(size, correction, type);
        image.write(correction ,contents);
        return image.getResponseImage();
    }
}
