package seguridad;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class PasswordUtil {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";

    private PasswordUtil() {
    }

    public static boolean verificar(String password, String hashAlmacenado) {
        if (password == null || hashAlmacenado == null) {
            return false;
        }

        try {
            String[] partes = hashAlmacenado.split("\\$");
            if (partes.length != 5 || !"pbkdf2-sha256".equals(partes[1])) {
                return false;
            }

            int iteraciones = Integer.parseInt(partes[2]);
            byte[] sal = Base64.getDecoder().decode(partes[3]);
            byte[] esperado = Base64.getDecoder().decode(partes[4]);
            PBEKeySpec especificacion = new PBEKeySpec(
                    password.toCharArray(), sal, iteraciones, esperado.length * 8
            );
            byte[] obtenido = SecretKeyFactory.getInstance(ALGORITMO)
                    .generateSecret(especificacion)
                    .getEncoded();
            especificacion.clearPassword();
            return MessageDigest.isEqual(esperado, obtenido);
        } catch (GeneralSecurityException | IllegalArgumentException ex) {
            return false;
        }
    }
}
