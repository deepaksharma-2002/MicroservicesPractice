package com.designpattern.Creational.Builder_DesignPattern;

public class BuilderDesign {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User user = new User.UserBuilder().
					setUserId("101").
					setUserName("Deepak").
					setEmailId("deepak@23").
					build();
		
		System.out.println(user); 

	}

}

class User {
	private final String userId;
	private final String userName;
	private final String emailId;
	
	private User(UserBuilder builder) {
		this.userName = builder.userName;
		this.emailId = builder.emailId;
		this.userId = builder.userId;
		
	}

	public String getUserId() {
		return userId;
	}

	public String getUserName() {
		return userName;
	}

	public String getEmailId() {
		return emailId;
	}

	@Override
	public String toString() {
		return "User [userId=" + this.userId + ", userName=" + this.userName + ", emailId=" + this.emailId + "]";
	}
	
	static class UserBuilder{
		private  String userId;
		private String userName;
		private String emailId;
		
		
		public UserBuilder setUserId(String userId) {
			this.userId = userId;
			return this;
		}
		
		public UserBuilder setUserName(String userName) {
			this.userName = userName;
			return this;
		}
		
		public UserBuilder setEmailId(String emailId) {
			this.emailId = emailId;
			return this;
		}

		public User build() {
			User user = new User(this);
			return user;
		}
	}
	
}
