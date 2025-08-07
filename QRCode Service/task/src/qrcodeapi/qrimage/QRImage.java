package qrcodeapi.qrimage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

public class QRImage {
    private final int size;
    private final String type;
    private final char correction;
    private BufferedImage image;
    private final QRCodeWriter writer = new QRCodeWriter();

    private final Map<Character, ErrorCorrectionLevel> charCorrectionMap = new HashMap<>();

    public QRImage (int size, char correction, String type) {
        this.size = size;
        this.type = type;
        this.correction = correction;
        initCharCorrectionMap();
    }

    public void write(Character correction, String contents) {
        Map<EncodeHintType, ?> hints = Map.of(EncodeHintType.ERROR_CORRECTION, charCorrectionMap.get(correction));
        try {
            BitMatrix bitMatrix = writer.encode(contents, BarcodeFormat.QR_CODE, size, size, hints);
            image = MatrixToImageWriter.toBufferedImage(bitMatrix);
        } catch (WriterException e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseEntity<BufferedImage> getResponseImage() {
        return ResponseEntity
                .ok()
                .contentType(MediaType.parseMediaType("image/" + type))
                .body(image);
    }

    private void initCharCorrectionMap() {
        charCorrectionMap.put('L', ErrorCorrectionLevel.L);
        charCorrectionMap.put('M', ErrorCorrectionLevel.M);
        charCorrectionMap.put('Q', ErrorCorrectionLevel.Q);
        charCorrectionMap.put('H', ErrorCorrectionLevel.H);
    }
}
