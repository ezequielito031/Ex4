import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.response.*
import io.ktor.http.*
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.client.j2se.MatrixToImageWriter
import java.io.ByteArrayOutputStream

fun Application.configureRouting() {
    routing {
        get("/qr") {
            val text = call.request.queryParameters["text"]
            if (text != null) {
                val writer = QRCodeWriter()
                val bitMatrix = writer.encode(text, BarcodeFormat.QR_CODE, 300, 300)
                val outputStream = ByteArrayOutputStream()
                MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream)
                call.response.header(HttpHeaders.ContentType, "image/png")
                call.respondBytes(outputStream.toByteArray())
            } else {
                call.respondText("Missing 'text' query parameter", status = HttpStatusCode.BadRequest)
            }
        }
    }
}
