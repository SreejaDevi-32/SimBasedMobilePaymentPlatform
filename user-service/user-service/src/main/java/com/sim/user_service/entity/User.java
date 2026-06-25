package com.sim.user_service.entity;

import com.sim.user_service.systemconstants.KycStatus;
import com.sim.user_service.systemconstants.UserStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (
		name = "users",
		uniqueConstraints = {
				@UniqueConstraint(columnNames = "msisdn")
		}
		)
@Getter @Setter @AllArgsConstructor @Builder @NoArgsConstructor
public class User extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length=15)
    private String msisdn;
    
    @Column(nullable = false)
    private String simId;
    
    private String name;
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private KycStatus kycStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status;
 
}
