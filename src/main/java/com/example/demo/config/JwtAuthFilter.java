package com.example.demo.config;

import com.example.demo.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// JWT IS LIKE A CLUB WHERE JWTAUTHFILTER== BOUNCER WHO CHECKS THE UPCOMING REQS AND IF THE USER IS VALID OR NOT


@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService; // TO READ AND VALIDATE TOKEN
    private  final UserDetailsService userDetailsService; //LOADS USER FROM DB

    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException{
        final String authHeader=request.getHeader("Authorization");//REQ KA HEADER LO
        if(authHeader==null || !authHeader.startsWith("Bearer")){ //IF  THERES NO AUTH HEADER THEN IT MEANS IT WLL STOP THE JWT CHECKING AND RETURN
            filterChain.doFilter(request,response);
            return;
        }
        //BEARER HEADER:- BEARER-4545G4545GF454F5SOMETHING
        final String jwt=authHeader.substring(7);// THIS MEANS REMOVE THE BEARER PART FROM THE HEADER AND GIVE THE MAIN TOKEN
        final String email=jwtService.extractEmail(jwt);// THE HEADER MAY HAVE THE EMAIL TOO SO WE CATCH THAT EMAIL

        if(email!=null && SecurityContextHolder.getContext().getAuthentication()==null){  // THE SECURITYCONTEXTHOLDER CHECKS IF SOMEONE IS ALREADU LOGGED IN AUR AUTHENTICATED OR NOT
            UserDetails userDetails= userDetailsService.loadUserByUsername(email);// IF NULL THEN AUTHENTICATE THEM AND PICK THEM FROM DB
            if(jwtService.isTokenValid(jwt,userDetails)){
                UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(// THIS IS THE WHOLE PROCESS OF CHECKING LIKE IT CHECJS 1) IS TOKEN STILL VALID? 2) IS THE USER FRO DB WE FETCHED HAS THE SAME EMAIL?
                        userDetails,null,userDetails.getAuthorities()  // THIS IS AN AUTH OBJECT WHICH TELLS USER IS VERFIFIED WHERE ITS LIKE THIS_(USER, CREDENTIALS, ROLE)
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));// TAKES EXTRA REQ INFO LIKE IP ADDRESS TO AUTH TOKEN
                SecurityContextHolder.getContext().setAuthentication(authToken);//PUTS THE USER INTO SPRINGS PER REQ MEMORY BOX WHICH SHOWS THAT THE USER IS NOW AUTHENTICATED AND CAN SEND REQ NOW

            }
        }
        filterChain.doFilter(request,response);// WORK DONE NOW PASS THE REQ TO CONTROLLERS
    }

}
