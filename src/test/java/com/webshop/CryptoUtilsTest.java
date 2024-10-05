import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CryptoUtilsTest {

    @Test
    void testHashPassword() {
        String password = "mysecretpassword";
        String hashedPassword = CryptoUtils.hashPassword(password);

        assertNotNull(hashedPassword);
        assertTrue(hashedPassword.length() > 0); // Basic check to ensure it returns something
    }

    @Test
    void testValidatePassword() {
        String password = "mysecretpassword";
        String hashedPassword = CryptoUtils.hashPassword(password);

        assertTrue(CryptoUtils.validatePassword(password, hashedPassword));
    }

    @Test
    void testEncryptDecrypt() {
        String originalText = "mySecret";

        String encryptedText = cryptoUtils.encrypt(originalText);
        String decryptedText = cryptoUtils.decrypt(encryptedText);

        assertEquals(originalText, decryptedText);
    }

    @Test
    void testEncryptThrowsExceptionOnNull() {
        assertThrows(IllegalArgumentException.class, () -> cryptoUtils.encrypt(null));
    }

}
