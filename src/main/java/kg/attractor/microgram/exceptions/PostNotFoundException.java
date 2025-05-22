package kg.attractor.microgram.exceptions;

import java.util.NoSuchElementException;

public class PostNotFoundException extends NoSuchElementException {
    public PostNotFoundException() {
        super("Post not found");
    }
}
