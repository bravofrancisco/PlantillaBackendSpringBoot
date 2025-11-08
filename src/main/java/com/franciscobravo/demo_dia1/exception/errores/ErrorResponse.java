package com.franciscobravo.demo_dia1.exception.errores;

import java.util.List;

public record ErrorResponse(
        int status,
        String message,
        List<String> errors,
        String path

) {
}
