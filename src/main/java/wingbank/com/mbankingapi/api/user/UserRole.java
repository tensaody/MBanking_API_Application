package wingbank.com.mbankingapi.api.user;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import wingbank.com.mbankingapi.api.authority.Role;

import java.time.LocalDateTime;

@Entity
@Table(name = "users_roles")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRole {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    //@JsonBackReference
    private User user;

    @ManyToOne
    //@JsonBackReference
    private Role role;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
