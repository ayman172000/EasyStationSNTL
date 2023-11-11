package org.arinfo.easystation.security.web;

//import com.auth0.jwt.JWT;
//import com.auth0.jwt.JWTVerifier;
//import com.auth0.jwt.algorithms.Algorithm;
//import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.arinfo.easystation.security.entities.AppRole;
import org.arinfo.easystation.security.entities.AppUser;
import org.arinfo.easystation.security.entities.ChangementMDPReq;
import org.arinfo.easystation.security.sec.SecurityParams;
import org.arinfo.easystation.security.service.AccountService;
import org.arinfo.easystation.security.exception.RoleNotFoundException;
import org.arinfo.easystation.security.exception.UserNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin("*")
public class UserController {
    private AccountService accountService;
    @PostMapping("/register")
    public AppUser register(@RequestBody  UserForm userForm) throws Exception {
        return  accountService.saveUser(
                userForm.getUsername(),userForm.getPassword(),userForm.getConfirmedPassword(),userForm.getRoleId());
    }

    @GetMapping("/users")
    public List<AppUser> getAllUsers()
    {
        return accountService.listUsers();
    }

    @GetMapping("/roles")
    public List<AppRole> getAllRoles()
    {
        return accountService.listRole();
    }

    @GetMapping("/users/roles/{id}")
    public List<AppRole> getRolesByUser(@PathVariable(name = "id") Long id) throws UserNotFoundException {
        return accountService.listRoleByUser(id);
    }

    @DeleteMapping("/users/{userId}/grantroles/{roleId}")
    public void grantRoleToUser(@PathVariable(name = "userId") Long userId,
                                @PathVariable(name = "roleId") Long roleId) throws UserNotFoundException, RoleNotFoundException {
        accountService.addRoleToUser(userId,roleId);
    }

    @DeleteMapping("/users/{userId}/invokeroles/{roleId}")
    public void invokeRoleToUser(@PathVariable(name = "userId") Long userId,
                                @PathVariable(name = "roleId") Long roleId) throws UserNotFoundException, RoleNotFoundException {
        accountService.invokeRoleToUser(userId,roleId);
    }

    @DeleteMapping("/users/{id}")
    public void bloquerUser(@PathVariable(name = "id") Long userId) throws UserNotFoundException {
        accountService.BloquerUser(userId);
    }

    @PutMapping("/users")
    public void changeMdp(@RequestBody ChangementMDPReq req) throws UserNotFoundException {
        System.out.println(req);
        accountService.changerMotDePasse(req.getUserName(),req.getAncMdp(),req.getNmdp(),req.getCnmpd());
    }

//    @GetMapping("/refreshToken/{refresh_token}")
//    public Map<String, String> getToken(@PathVariable(name = "refresh_token") String authToken) {
//        Map<String, String> idToken = new HashMap<>();
//        if (authToken != null && authToken.startsWith(SecurityParams.HEADER_PREFIX)) {
//            try {
//                String refreshToken = authToken.substring(SecurityParams.HEADER_PREFIX.length());
//                Algorithm algorithm = Algorithm.HMAC256(SecurityParams.SECRET);
//                JWTVerifier jwtVerifier = JWT.require(algorithm).build();
//                DecodedJWT decodedJWT = jwtVerifier.verify(refreshToken);
//                String username = decodedJWT.getSubject();
//                AppUser appUser = accountService.loadUserByUsername(username);
//                List<String> roles=new ArrayList<>();
//                appUser.getRoles().forEach(data->
//                        roles.add(data.getRoleName()));
//                String jwt = JWT.create()
//                        .withSubject(appUser.getUsername())
//                        .withArrayClaim("roles",roles.toArray(new String[roles.size()]))
//                        .withExpiresAt(new Date(System.currentTimeMillis() + SecurityParams.EXPIRATION))
//                        .sign(Algorithm.HMAC256(SecurityParams.SECRET));
//                String refreshJwt = JWT.create()
//                        .withSubject(appUser.getUsername())
//                        .withExpiresAt(new Date(System.currentTimeMillis() + SecurityParams.REFRESH_EXPIRATION))
//                        .sign(Algorithm.HMAC256(SecurityParams.SECRET));
//                idToken.put("acces_token", jwt);
//                idToken.put("refresh_token", refreshJwt);
//                return idToken;
//            } catch (Exception e) {
//                throw e;
//            }
//        }
//        return idToken;
//    }
}
@Data
class UserForm{
    private String username;
    private String password;
    private String confirmedPassword;
    private Long roleId;
}


