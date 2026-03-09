package com.example.Model;

import java.io.Serializable;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Table(name ="Medical_Vaccine")
public class CoronaVaccine  implements Serializable {
  
  @Id
  @GeneratedValue(strategy =GenerationType.AUTO)
  @Column(length =20)
  //@Nonnull
  private Integer Batch_Id;
  @Column(length =20)
  private String Company_Name;
  @Column(length =5)
  @Nonnull
  private Integer Dose_No;
  @Column(length =20)
  private Double Medi_Cost;
  
  
  

}
