package co.com.pragma.api;

import co.com.pragma.api.dto.SmsRequest;
import co.com.pragma.api.service.SmsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/mensajeria", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
@Tag(name = "Mensajería", description = "Operaciones para el envío de mensajes SMS")
public class ApiRest {

    private final SmsService smsService;

    @Operation(
            summary = "Enviar SMS",
            description = "Permite enviar un mensaje de texto SMS al número de teléfono especificado.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Mensaje enviado exitosamente"),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Solicitud inválida (por ejemplo, número de teléfono incorrecto o campos faltantes).",
                            content = @Content
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Error interno del servidor al intentar enviar el SMS.",
                            content = @Content
                    )
            }
    )
    @PostMapping("/enviar-sms")
    public ResponseEntity<Void> enviarSms(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Información necesaria para enviar el SMS",
                    required = true,
                    content = @Content(schema = @Schema(implementation = SmsRequest.class))
            )
            @RequestBody SmsRequest request
    ) {
        smsService.enviarSms(request);
        return ResponseEntity.ok().build();
    }
}
