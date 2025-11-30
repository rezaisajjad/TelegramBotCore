package sa.telegram.bot.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "role_keys", indexes = {@Index(name = "role_key_idx", columnList = "key")})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String key;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "role_roles",
            joinColumns = @JoinColumn(name = "id")
    )
    @Column
    private Set<String> roles = new HashSet<>();
}