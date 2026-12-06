package com.example.productmanagement.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class)
 public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException ex){return response(HttpStatus.NOT_FOUND,ex.getMessage());}
 @ExceptionHandler({IllegalArgumentException.class})
 public ResponseEntity<Map<String,Object>> badRequest(RuntimeException ex){return response(HttpStatus.BAD_REQUEST,ex.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex){
  String message=ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()+": "+e.getDefaultMessage()).findFirst().orElse("Invalid request");
  return response(HttpStatus.BAD_REQUEST,message);
 }
 private ResponseEntity<Map<String,Object>> response(HttpStatus status,String message){
  Map<String,Object> body=new LinkedHashMap<>(); body.put("status",status.value()); body.put("error",status.getReasonPhrase()); body.put("message",message);
  return ResponseEntity.status(status).body(body);
 }
}
