//package org.arinfo.easystation.security.sec;
//
//
//import com.auth0.jwt.JWT;
//import com.auth0.jwt.algorithms.Algorithm;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//import javax.servlet.FilterChain;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.util.*;
//
//
//
//public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
//    private AuthenticationManager authenticationManager;
//
//    public JWTAuthenticationFilter(AuthenticationManager authenticationManager) {
//        this.authenticationManager = authenticationManager;
//    }
//
//
//    @Override
//    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
//
//            /*AppUser appUser=new ObjectMapper().readValue(request.getInputStream(),AppUser.class);*/
//            String username=request.getParameter("username");
//            String password=request.getParameter("password");
//            return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username,password));
//    }
//
//    @Override
//    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response,
//                                            FilterChain chain, Authentication authResult) throws IOException, ServletException {
//        User user=(User)authResult.getPrincipal();
//        List<String> roles=new ArrayList<>();
//        authResult.getAuthorities().forEach(a->{
//            roles.add(a.getAuthority());
//        });
//        String jwt= JWT.create()
//                .withIssuer(request.getRequestURI())
//                .withSubject(user.getUsername())
//                .withArrayClaim("roles",roles.toArray(new String[roles.size()]))
//                .withExpiresAt(new Date(System.currentTimeMillis()+SecurityParams.EXPIRATION))
//                .sign(Algorithm.HMAC256(SecurityParams.SECRET));
//        String refreshJwt= JWT.create()
//                .withSubject(user.getUsername())
//                .withExpiresAt(new Date(System.currentTimeMillis()+30*24*3600))
//                .withIssuer(request.getRequestURI())
//                .sign(Algorithm.HMAC256(SecurityParams.SECRET));
//        Map<String,String> idToken=new HashMap<>();
//        idToken.put("acces_token",jwt);
//        idToken.put("refresh_token",refreshJwt);
//        response.setContentType("application/json");
//        new ObjectMapper().writeValue(response.getOutputStream(),idToken);
//        //response.addHeader(SecurityParams.JWT_HEADER_NAME,jwt);
//    }
//}
