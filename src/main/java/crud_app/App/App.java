package crud_app.App;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "apps")
public class App {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    // Example: "fa-solid fa-gear" or "text-blue-400"
    private String iconClass;

    // The internal route or URL the app opens
    private String actionUrl;
}