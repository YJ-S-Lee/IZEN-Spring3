package third.springmvc;

import lombok.Data;

@Data
public class HelloData {

    private String username;
    private int age;
}

//@Getter , @Setter , @ToString , @EqualsAndHashCode , @RequiredArgsConstructor
//http://localhost:8080/model-attribute-v1?username=hello&age=20

