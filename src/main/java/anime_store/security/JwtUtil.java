package anime_store.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;
public class JwtUtil {
	
	private final String SECRET_KEY = "AnimeStoreSecretKey2026AnimeStoreJWTSecureKey";
	public String generateToken(String username)
	{
		return Jwts.builder().setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
                .signWith(
                		SignatureAlgorithm.HS256,
                		SECRET_KEY).compact();
	}

}
