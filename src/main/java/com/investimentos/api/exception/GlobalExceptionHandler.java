package com.investimentos.api.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Captura os erros das regras de negócio (Ex: "Saldo insuficiente")
    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroPadrao handleRuntimeException(RuntimeException ex, HttpServletRequest request) {
        return new ErroPadrao(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(), // Aqui entra a nossa mensagem customizada
                request.getRequestURI(),
                null
        );
    }

    // 2. Captura os erros de Validação do @Valid (Ex: "A quantidade deve ser maior que zero")
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroPadrao handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {

        // Mapeia todos os campos que falharam na validação
        List<ErroPadrao.CampoInvalido> errosDeCampo = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> new ErroPadrao.CampoInvalido(erro.getField(), erro.getDefaultMessage()))
                .collect(Collectors.toList());

        return new ErroPadrao(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Erro na validação dos dados enviados.",
                request.getRequestURI(),
                errosDeCampo
        );
    }
}