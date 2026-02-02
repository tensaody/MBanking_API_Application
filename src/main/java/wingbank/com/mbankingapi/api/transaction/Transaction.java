package wingbank.com.mbankingapi.api.transaction;


import jakarta.persistence.*;
import lombok.*;
import wingbank.com.mbankingapi.api.accounts.Account;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(unique = true, nullable = false)
    private String uuid;
    @ManyToOne
    @JoinColumn(name = "sender_act_id")
    private Account sender;
    @ManyToOne
    @JoinColumn(name = "receiver_act_id")
    private Account receiver;
    private Double amount;
    private String remark;
    private Boolean isPayment;
    private String studentCardNo;
    private LocalDateTime transactionAt;
}
