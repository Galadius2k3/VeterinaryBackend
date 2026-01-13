package Team12.VeterinaryWebServices.security.session;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import Team12.VeterinaryWebServices.model.account;
import Team12.VeterinaryWebServices.repository.accountRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class sessionFilter extends OncePerRequestFilter{

    private final accountRepository accountRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if(session != null)
        {
            account a = accountRepository.getByUserID(((Long) session.getAttribute("userID")));
            if(a != null)
            {
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                                a.getUserID(),
                                "VeterinaryCredential",
                                a.getAuthorities()
                        );

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
        filterChain.doFilter(request, response);
    }
    
}
