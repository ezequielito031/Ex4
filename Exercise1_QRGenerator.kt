import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.client.j2se.MatrixToImageWriter
import java.nio.file.Paths

fun saveQRCode(content: String, fileName: String) {
    val writer = QRCodeWriter()
    val bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, 300, 300)
    val path = Paths.get(fileName)
    MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path)
}

fun main() {
    saveQRCode("efren.loragarcia@lc.cuny.edu", "my_email.png")
}
