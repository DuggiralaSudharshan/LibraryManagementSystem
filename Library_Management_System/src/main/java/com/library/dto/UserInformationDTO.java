package com.library.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserInformationDTO {
	
	private int userid;
	@NotBlank(message = "Invalid First Name")
	private String firstname;
	@NotBlank(message = "Invalid Last Name")
    private String lastname;
	@Email(message = "Invalid EmailId")
	private String emailid;
	@NotBlank(message = "Invalid Password")
	private String password;
	@Min(value =  6000000000l , message = "Invalid Mobile Number")
	@Max(value =  9999999999l , message = "Invalid Mobile Number")
	private long mobilenumber;
	@NotBlank(message = "Invalid Address")
	private String address;
	@NotBlank(message = "Invalid Gender")
	private String gender;
	
	
}
