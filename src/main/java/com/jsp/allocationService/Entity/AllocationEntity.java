package com.jsp.allocationService.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.math.BigInteger;
import java.util.Date;

@Data
@Entity
@Table(name ="allocation_service")

public class AllocationEntity {
    @Id
    @Column(name = "alt_key")
    private BigInteger altkey;

    @Column(name = "grant_Id")
    private BigInteger grantId;

    @Column(name = "allocation_Number")
    private Double allocationNumber;

    @Column(name = "plannedAllocation_Date")
    private Date plannedAllocationDate;

    @Column(name = "status")
    private String status;

    @Column(name = "allocation_year")
    private String allocationYear;

    @Column(name = "created_date")
    private Date createdDate;

    @Column(name = "modified_date")
    private Date modifiedDate;
}
