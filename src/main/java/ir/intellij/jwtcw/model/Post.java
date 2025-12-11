package ir.intellij.jwtcw.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.*;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class Post extends BaseEntity<Long>{
    private String title;
    private String content;

    private LocalDate createdDate;
    private LocalDate updatedDate;
    private Boolean isPublished;

    @ManyToOne
    private User user;


    @PrePersist
    public void prePersist(){
        this.createdDate = LocalDate.now();
        this.updatedDate = LocalDate.now();
    }

    @PreUpdate
    public void preUpdate(){
        this.updatedDate =  LocalDate.now();
    }
}
