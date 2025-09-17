package fsa.training.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "tutorial")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@NamedQueries({@NamedQuery(name = "Tutorial.removeById", query = "DELETE FROM Tutorial t WHERE t.id = :id"
        ), @NamedQuery(name = "Tutorial.getById", query = "SELECT t FROM Tutorial t WHERE t.id = :id"
        ), @NamedQuery(name = "Tutorial.getAll", query = "SELECT t FROM Tutorial t")
})
public class Tutorial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private int level;

    private boolean isPublished;
}