package p1;

public class Demo1 {

	public static void main(String[] args) {
//		Login <String, Integer> userpin = new Login<> ("user", 1234);
//		Login <String, String> userpass = new Login<> ("user", "pw");
//		
//		System.out.println(userpin);
		
    	UserDatabase<Login<String, ?>> database = new UserDatabase<>();

        Login<String, Integer> userPin = new Login<>("alice", 1234);
        Login<String, String> userPass = new Login<>("bob", "secret");
        database.addUser(userPin);
        database.addUser(userPass);

        System.out.println("Alice login: " + database.authenticate("alice", 1234));

        System.out.println("Bob login: " + database.authenticate("bob", "secret"));

        System.out.println("Wrong login: " + database.authenticate("alice", 9999));
	}

}