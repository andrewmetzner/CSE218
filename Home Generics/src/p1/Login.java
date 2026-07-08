package p1;

public class Login <U, P> {
	private U user;
	private P cred;
	
	public Login (U user, P cred) { this.user = user; this.cred = cred; }

	public U getUser() {
		return user;
	}

	public void setUser(U user) {
		this.user = user;
	}

	public P getCred() {
		return cred;
	}

	public void setCred(P cred) {
		this.cred = cred;
	}

	@Override
	public String toString() {
		return "[" + user + ", " + cred + "]";
	}
	
}
