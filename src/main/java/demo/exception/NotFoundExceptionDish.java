package demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotFoundExceptionDish extends RuntimeException{

    public NotFoundExceptionDish() {
        super("Блюдо c таким ID не нашлось в списке!");
    }
}
