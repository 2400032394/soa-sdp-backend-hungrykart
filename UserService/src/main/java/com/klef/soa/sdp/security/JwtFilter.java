package com.klef.soa.sdp.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.klef.soa.sdp.service.UserService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter
{
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException
    {
        String authHeader =
                request.getHeader("Authorization");

        String username = null;
        String token = null;

        if (authHeader != null &&
                authHeader.startsWith("Bearer "))
        {
            token = authHeader.substring(7);

            try
            {
                username = jwtUtil.extractEmail(token);
            }
            catch (Exception e)
            {
                // Invalid JWT token
            }
        }

        if (username != null &&
                SecurityContextHolder
                        .getContext()
                        .getAuthentication() == null)
        {
            try
            {
                UserDetails userDetails =
                        userService.loadUserByUsername(username);

                if (jwtUtil.validateToken(token))
                {
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails.getUsername(),
                                    null,
                                    userDetails.getAuthorities());

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(authentication);
                }
            }
            catch (Exception e)
            {
                SecurityContextHolder.clearContext();
            }
        }

        filterChain.doFilter(request, response);
    }
}