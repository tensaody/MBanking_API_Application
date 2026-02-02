package wingbank.com.mbankingapi.api.accounttype;


import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "account_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class AccountType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String uuid;
    private String name;
}
