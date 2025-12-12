package ir.intellij.jwtcw.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class PostDto {
    private String title;
    private String content;
    private Boolean isPublished;
    private Long userId;
}
