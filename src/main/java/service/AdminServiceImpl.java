package service;

import repository.AdminRepositoryImpl;

public class AdminServiceImpl implements AdminService {

	AdminRepositoryImpl repo = new AdminRepositoryImpl();

	@Override
	public boolean isAdminLogin(String email, String password) {

		return repo.isAdminLogin(email, password);
	}
}