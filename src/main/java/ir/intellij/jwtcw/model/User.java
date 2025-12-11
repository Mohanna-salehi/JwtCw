package ir.intellij.jwtcw.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User extends BaseEntity<Long> {

    @Column(unique = true,nullable = false)
    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}
