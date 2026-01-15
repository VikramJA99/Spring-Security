package Spring.boot.Version.Security.Spring.boot.Version.Security.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;


@Component
public class JwtUtil {

    private static final String SECRET_KEY_STRING = "38c52755b19848a80022c0c905cad6a49f666d7ac2a3a527a773187ea41310cf";

    private final SecretKey SECRET_KET = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());

    public String generateToken(UserDetails user){
        return Jwts.builder()
                .subject(user.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(SECRET_KET,Jwts.SIG.HS256)
                .compact();
    }

    private boolean isTokenExpired(String token){
        Date exp = Jwts.parser()
                .verifyWith(SECRET_KET)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();

        return exp.before(new Date());
    }

    public  boolean validateToken(String token, UserDetails userDetails){
        return extractUsername(token).equals(userDetails.getUsername())
                && isTokenExpired(token);
    }

    public String extractUsername(String token){
       return Jwts.parser()
                .verifyWith(SECRET_KET)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
