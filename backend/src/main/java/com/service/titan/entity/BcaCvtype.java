package com.service.titan.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "bca_cvtype")
public class BcaCvtype {

	@Id
	@Column(name = "CVTypeID", nullable = false, updatable = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer cvtypeId;

	@Column(name = "Name", length = 50)
	private String name;

	@OneToMany(mappedBy = "cvtype")
	private Set<StorageClientvendor> cvtypeStorageClientvendors;

	public Integer getCvtypeId() {
		return cvtypeId;
	}

	public void setCvtypeId(final Integer cvtypeId) {
		this.cvtypeId = cvtypeId;
	}

	public String getName() {
		return name;
	}

	public void setName(final String name) {
		this.name = name;
	}

	public Set<StorageClientvendor> getCvtypeStorageClientvendors() {
		return cvtypeStorageClientvendors;
	}

	public void setCvtypeStorageClientvendors(final Set<StorageClientvendor> cvtypeStorageClientvendors) {
		this.cvtypeStorageClientvendors = cvtypeStorageClientvendors;
	}

}
