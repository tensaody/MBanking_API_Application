package wingbank.com.mbankingapi.api.accounts;


import jakarta.persistence.*;
import jakarta.websocket.OnClose;
import lombok.*;
import wingbank.com.mbankingapi.api.accounttype.AccountType;
import wingbank.com.mbankingapi.api.accounttype.AccountTypeDto;
import wingbank.com.mbankingapi.api.user.User;

import javax.print.attribute.HashAttributeSet;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String uuid;
    private String actNo;
    private Double transferLimit;
    private String pin;
    @ManyToOne(fetch = FetchType.LAZY)
    private AccountType accountType;
    @OneToMany(mappedBy = "account")
    private List<UserAccount> userAccounts;
}
