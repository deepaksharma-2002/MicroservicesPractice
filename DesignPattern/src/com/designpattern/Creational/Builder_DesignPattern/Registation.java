package com.designpattern.Creational.Builder_DesignPattern;

public class Registation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student student = Student.StudentBuilder.builder()
				.setAddress("Bengaluru")
				.setEmail("deepak@123")
				.setName("Deepk")
				.setAmount(1200.0)
				.build();
		System.out.println(student);

	}

}

class Student {
	private final String name;
	private final String email;
	private final String address;
	private final Double amount;
	
	public Student(StudentBuilder builder) {
		this.name = builder.name;
		this.address = builder.address;
		this.amount = builder.amount;
		this.email = builder.email;
	}
	
	

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getAddress() {
		return address;
	}

	public Double getAmount() {
		return amount;
	}
	
	
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", email=" + email + ", address=" + address + ", amount=" + amount + "]";
	}



	static class StudentBuilder {
		private String name;
		private String email;
		private String address;
		private Double amount;
		
		public StudentBuilder() {
			
		}
		
		public static StudentBuilder builder() {
			return new StudentBuilder();
		}

		public StudentBuilder setName(String name) {
			this.name = name;
			return this;
		}

		public StudentBuilder setEmail(String email) {
			this.email = email;
			return this;
		}

		public StudentBuilder setAddress(String address) {
			this.address = address;
			return this;
		}

		public StudentBuilder setAmount(Double amount) {
			this.amount = amount;
			return this;
		}
		
		public Student build() {
			return new Student(this);
		}
	}
	
}




















