package com.nit.main.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name = "TravelDb")
public class Travel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "ID")
	private Long id;
	@Nonnull
	@Column(name = "DESTINATION")
	private String destination;
	@Nonnull
	@Column(name = "PRICE")
	private Double price;
	@Nonnull
	@Column(name = "TRANSPORTATION_MODEL")
	private String transportationMode;

}
