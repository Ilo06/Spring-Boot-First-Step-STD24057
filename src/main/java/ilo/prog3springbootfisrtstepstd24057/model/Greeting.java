package ilo.prog3springbootfisrtstepstd24057.model;

import lombok.*;

@Getter
@Setter
@EqualsAndHashCode
@ToString
public class Greeting {
    private long id;
    private String content;

    public Greeting() {}

    public Greeting(long id, String content) {
        this.id = id;
        this.content = content;
    }
}
