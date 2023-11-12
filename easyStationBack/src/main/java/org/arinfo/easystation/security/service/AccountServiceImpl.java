package org.arinfo.easystation.security.service;


import org.arinfo.easystation.security.dao.AppRoleRepository;
import org.arinfo.easystation.security.dao.AppUserRepository;
import org.arinfo.easystation.security.entities.AppRole;
import org.arinfo.easystation.security.entities.AppUser;
import org.arinfo.easystation.security.exception.RoleNotFoundException;
import org.arinfo.easystation.security.exception.UserNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;


import org.apache.http.HttpEntity;
import org.apache.http.HttpHeaders;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import java.util.*;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {
    private AppUserRepository appUserRepository;
    private AppRoleRepository appRoleRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public AccountServiceImpl(AppUserRepository appUserRepository, AppRoleRepository appRoleRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.appUserRepository = appUserRepository;
        this.appRoleRepository = appRoleRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public AppUser saveUser(String username, String password, String confirmedPassword, Long roleId) throws Exception {
        AppUser user = appUserRepository.findByUsername(username);
        AppRole appRole = appRoleRepository.findById(roleId).orElse(null);
        if (appRole == null)
            throw new Exception("role not found");
        if (user != null) throw new RuntimeException("User already exists");
        if (!password.equals(confirmedPassword)) throw new RuntimeException("Please confirm your password");
        AppUser appUser = new AppUser();
        appUser.setUsername(username);
        appUser.setActived(true);
        Collection<AppRole> roles = new ArrayList<>();
        roles.add(appRole);
        appUser.setRoles(roles);
        appUser.setPassword(bCryptPasswordEncoder.encode(password));
        appUserRepository.save(appUser);
        //addRoleToUser(username,"USER");
        return appUser;
    }

    @Override
    public AppRole save(AppRole role) {
        return appRoleRepository.save(role);
    }

    @Override
    public AppUser loadUserByUsername(String username) {
        return appUserRepository.findByUsername(username);
    }

    @Override
    public void addRoleToUser(Long userId, Long roleId) throws UserNotFoundException, RoleNotFoundException {
        AppUser appUser = appUserRepository.findById(userId).orElseThrow(() -> {
            return new UserNotFoundException("user inrouvable");
        });
        AppRole appRole = appRoleRepository.findById(roleId).orElseThrow(() -> {
            return new RoleNotFoundException("role introuvable");
        });
        if (!appUser.getRoles().contains(appRole)) {
            appUser.getRoles().add(appRole);
            appUserRepository.save(appUser);
        } else {
            throw new RoleNotFoundException("l'utilisateur a deja  ce ce role");
        }
    }

    @Override
    public void invokeRoleToUser(Long userId, Long roleId) throws UserNotFoundException, RoleNotFoundException {
        AppUser appUser = appUserRepository.findById(userId).orElseThrow(() -> {
            return new UserNotFoundException("user inrouvable");
        });
        AppRole appRole = appRoleRepository.findById(roleId).orElseThrow(() -> {
            return new RoleNotFoundException("role introuvable");
        });
        if (appUser.getRoles().contains(appRole)) {
            appUser.getRoles().remove(appRole);
            appUserRepository.save(appUser);
        } else {
            throw new RoleNotFoundException("l'utilisateur n'a pas ce role");
        }
    }

    @Override
    public List<AppUser> listUsers() {
        return appUserRepository.findAll();
    }

    @Override
    public List<AppRole> listRole() {
        return appRoleRepository.findAll();
    }

    @Override
    public List<AppRole> listRoleByUser(Long id) throws UserNotFoundException {
        AppUser appUser = appUserRepository.findById(id).orElse(null);
        if (appUser == null)
            throw new UserNotFoundException("user introuvable");
        return (List<AppRole>) appUser.getRoles();
    }

    @Override
    public void BloquerUser(Long userId) throws UserNotFoundException {
        AppUser user = appUserRepository.findById(userId).orElseThrow(() -> {
            return new UserNotFoundException("user introuvable");
        });
        user.setActived(!user.isActived());
        appUserRepository.save(user);
    }

    @Override
    public void changerMotDePasse(String userName, String ancMdp, String nMdp, String cNMpd) throws UserNotFoundException {
        if (!nMdp.equals(cNMpd))
            throw new RuntimeException("Confirmer votre mot de passe svp");
        AppUser user = appUserRepository.findByUsername(userName);
        if (user == null)
            throw new UserNotFoundException("user introuvable");
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encode = passwordEncoder.encode(ancMdp);
        boolean matches = passwordEncoder.matches(ancMdp, user.getPassword());
        System.out.println(matches);
        if (!matches)
            throw new UserNotFoundException(" ancien mot de passe incorrect");
        String nvMdp = passwordEncoder.encode(nMdp);
        user.setPassword(nvMdp);
        appUserRepository.save(user);
    }


    public static void main(String[] args) {
        String keycloakUrl = "http://your-keycloak-server/auth";
        String realm = "your-realm";
        String clientId = "your-client-id";
        String clientSecret = "your-client-secret";

        // Set Keycloak admin API endpoint
        String adminApiUrl = keycloakUrl + "/admin/realms/" + realm + "/users";

//        // Prepare user data
//        Map<String, String> userData = Map.of(
//                "username", "newuser",
//                "email", "newuser@example.com",
//                "firstName", "New",
//                "lastName", "User",
//                "enabled", "true"
//        );
//
//        // Create a new user
//        createUser(adminApiUrl, clientId, clientSecret, userData);
    }

    private static void createUser(String apiUrl, String clientId, String clientSecret, Map<String, String> userData) {
        try {
            // Create HTTP client
            HttpClient client = HttpClients.createDefault();

            // Prepare user creation request
            HttpPost request = new HttpPost(apiUrl);
            request.setHeader(HttpHeaders.CONTENT_TYPE, "application/json");
            request.setHeader(HttpHeaders.AUTHORIZATION, "Bearer " + getAccessToken(apiUrl, clientId, clientSecret));
            request.setEntity(buildUserCreationEntity(userData));

            // Send the request and handle the response
            HttpResponse response = client.execute(request);

            // Read the response
            BufferedReader reader = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
            String line;
            StringBuilder responseContent = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                responseContent.append(line);
            }

            // Print the response
            System.out.println("User creation response code: " + response.getStatusLine().getStatusCode());
            System.out.println("User creation response body: " + responseContent.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String getAccessToken(String apiUrl, String clientId, String clientSecret) {
        // Implement token retrieval logic here (using Keycloak's token endpoint)
        // This will depend on how you manage authentication in your application
        // Typically, you may use the KeycloakClient library or another authentication library
        // to obtain an access token for the Admin API
        // For simplicity, this example does not include the token retrieval logic
        return "YOUR_ACCESS_TOKEN";
    }

    private static HttpEntity buildUserCreationEntity(Map<String, String> userData) throws Exception {
        // Build JSON payload for user creation
        List<NameValuePair> params = new ArrayList<>();
        userData.forEach((key, value) -> params.add(new BasicNameValuePair(key, value)));
        return new UrlEncodedFormEntity(params);
    }
}
