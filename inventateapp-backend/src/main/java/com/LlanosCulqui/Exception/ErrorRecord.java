package com.LlanosCulqui.Exception;

import java.time.LocalDateTime;

public record ErrorRecord(
        LocalDateTime dateTime,
        String mensaje,
        String detalle
) {

}
