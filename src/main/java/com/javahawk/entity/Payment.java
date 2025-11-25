package com.javahawk.entity;

import com.javahawk.dto.UPIMode;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    @Id
    private String id;
    private String senderName;
    private String sourceAcct;
    private String destinationAcct;
    private double amount;
    @Enumerated(EnumType.STRING)
    private UPIMode upiMode;

}
