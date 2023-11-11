package org.arinfo.easystation.security.service;


import org.arinfo.easystation.security.entities.AppRole;
import org.arinfo.easystation.security.entities.AppUser;
import org.arinfo.easystation.security.exception.RoleNotFoundException;
import org.arinfo.easystation.security.exception.UserNotFoundException;

import java.util.List;

public interface AccountService {
    AppUser saveUser(String username, String password, String confirmedPassword, Long roleId) throws Exception;
    AppRole save(AppRole role);
    AppUser loadUserByUsername(String username);
    void addRoleToUser(Long userId,Long roleId) throws UserNotFoundException, RoleNotFoundException;
    void invokeRoleToUser(Long userId,Long roleId) throws UserNotFoundException, RoleNotFoundException;;
    List<AppUser> listUsers();
    List<AppRole> listRole();
    List<AppRole> listRoleByUser(Long id) throws UserNotFoundException;

    void BloquerUser(Long userId) throws UserNotFoundException;

    void changerMotDePasse(String userName, String mdp, String nMdp, String confMdp) throws UserNotFoundException;
}
