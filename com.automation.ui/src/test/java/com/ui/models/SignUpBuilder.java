package com.ui.models;

import java.awt.image.SinglePixelPackedSampleModel;

public class SignUpBuilder {
	private String gender;
	private String name;
	private String email;
	private String password;
	private String firstName;
	private String lastName;
	private String company;
	private String address;
	private String address2;
	private String state;
	private String city;
	private String zipcode;
	private String mobileNumber;
	public SignUpBuilder(String gender, String name, String email, String password, String firstName, String lastName,
			String company, String address, String address2, String state, String city, String zipcode,
			String mobileNumber) {
		super();
		this.gender=gender;
		this.name = name;
		this.email = email;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.company = company;
		this.address = address;
		this.address2 = address2;
		this.state = state;
		this.city = city;
		this.zipcode = zipcode;
		this.mobileNumber = mobileNumber;
	}
	
	
	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getAddress2() {
		return address2;
	}
	public void setAddress2(String address2) {
		this.address2 = address2;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getZipcode() {
		return zipcode;
	}
	public void setZipcode(String zipcode) {
		this.zipcode = zipcode;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	
	

	@Override
	public String toString() {
		return "SignUpBuilder [gender=" + gender + ", name=" + name + ", email=" + email + ", password=" + password
				+ ", firstName=" + firstName + ", lastName=" + lastName + ", company=" + company + ", address="
				+ address + ", address2=" + address2 + ", state=" + state + ", city=" + city + ", zipcode=" + zipcode
				+ ", mobileNumber=" + mobileNumber + "]";
	}



	public static class Builder{
		private String gender;
		private String name;
		private String email;
		private String password;
		private String firstName;
		private String lastName;
		private String company;
		private String address;
		private String address2;
		private String state;
		private String city;
		private String zipcode;
		private String mobileNumber;
		
		public Builder gender(String gender) {
			this.gender=gender;
			return this;
		}
		
		public Builder name(String name) {
			this.name=name;
			return this;
		}
		public Builder email(String email) {
			this.email=email;
			return this;
		}
		public Builder password(String password) {
			this.password=password;
			return this;
		}
		public Builder firstName(String firstName) {
			this.firstName=firstName;
			return this;
		}
		public Builder lastName(String lastName) {
			this.lastName=lastName;
			return this;
		}
		public Builder company(String company) {
			this.company=company;
			return this;
		}
		public Builder address(String address) {
			this.address=address;
			return this;
		}
		public Builder address2(String address2) {
			this.address2=address2;
			return this;
		}
		public Builder state(String state) {
			this.state=state;
			return this;
		}
		public Builder city(String city) {
			this.city=city;
			return this;
		}
		public Builder zipcode(String zipcode) {
			this.zipcode=zipcode;
			return this;
		}
		public Builder mobileNumber(String mobileNumber) {
			this.mobileNumber=mobileNumber;
			return this;
		}
		public SignUpBuilder build() {
			SignUpBuilder signUpBuilder = new SignUpBuilder(gender, name, email, password, firstName, lastName, company, address, address2, state, city, zipcode, mobileNumber);
			return signUpBuilder;
		}
		
		
	}
	
}
