package demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotFoundExceptionDishMatchCategory extends RuntimeException{

    public NotFoundExceptionDishMatchCategory() {

        super("Блюдо не соответсвует категории!");
    }
}
