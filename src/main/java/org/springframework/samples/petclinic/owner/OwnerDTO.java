package org.springframework.samples.petclinic.owner;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * A Data Transfer Object for Owner creation, used to prevent mass assignment
 * vulnerabilities by only exposing safe, writable fields.
 */
public class OwnerDTO {

	/**
	 * Identifier of an existing owner. Intentionally has no public setter so that it can
	 * never be populated from request parameters.
	 */
	private Integer id;

	@Size(max = 30)
	@NotBlank
	private String firstName;

	@Size(max = 30)
	@NotBlank
	private String lastName;

	@NotBlank
	private String address;

	@NotBlank
	private String city;

	@NotBlank
	@Pattern(regexp = "\\d{10}", message = "{telephone.invalid}")
	private String telephone;

	/**
	 * Creates a DTO pre-populated from an existing {@link Owner}.
	 * @param owner the owner to copy values from
	 * @return a new DTO holding the owner's editable values and identifier
	 */
	static OwnerDTO from(Owner owner) {
		OwnerDTO dto = new OwnerDTO();
		dto.assignId(owner.getId());
		dto.setFirstName(owner.getFirstName());
		dto.setLastName(owner.getLastName());
		dto.setAddress(owner.getAddress());
		dto.setCity(owner.getCity());
		dto.setTelephone(owner.getTelephone());
		return dto;
	}

	public Integer getId() {
		return this.id;
	}

	void assignId(Integer id) {
		this.id = id;
	}

	/**
	 * Used by the Thymeleaf template via {@code owner['new']}.
	 * @return {@code true} when this DTO does not represent an existing owner
	 */
	public boolean isNew() {
		return this.id == null;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getTelephone() {
		return this.telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

}
