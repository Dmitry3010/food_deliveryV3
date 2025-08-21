package demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotFoundExceptionCategory extends RuntimeException{

    public NotFoundExceptionCategory() {
        super("Категория c таким ID не нашлось в списке!");
    }
}
