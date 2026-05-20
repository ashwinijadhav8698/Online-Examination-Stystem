package repository;

public interface AdminRepository {

	public boolean isAdminLogin(String email, String password);
}