package entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class Client {
    private Long id;
    private String name;
    private String lastName;
    private String email;
    private String address;
}
