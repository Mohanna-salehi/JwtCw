package ir.intellij.jwtcw.dto;

import ir.intellij.jwtcw.model.Role;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
@AllArgsConstructor
public class RegisterRequest {

    @NotNull
    private String username;

    @NotNull
    @Size(min = 5,max = 10)
    private String password;

    @NotNull
    private String role;

}
