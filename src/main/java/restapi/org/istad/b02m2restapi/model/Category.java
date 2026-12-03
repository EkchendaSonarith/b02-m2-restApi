package restapi.org.istad.b02m2restapi.model;

import jakarta.persistence.*;
import lombok.*;


import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name="m2_categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String icon;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

}
