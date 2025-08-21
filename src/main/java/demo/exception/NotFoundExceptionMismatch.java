package demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotFoundExceptionMismatch extends RuntimeException{

    public NotFoundExceptionMismatch() {
        super("Блюдо не соответсвует категории!");
    }
}
