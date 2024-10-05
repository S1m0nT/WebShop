import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.webshop.model.user.User;
import com.webshop.model.user.UserDAO;
import com.webshop.model.user.UserServiceImpl;

class UserServiceImplTest {

    @Mock
    private UserDAO userDAO; // Mock the DAO

    @InjectMocks
    private UserServiceImpl userService; // Class under test

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterUser() throws Exception {
        User user = new User(1, "testuser", "password", UserRole.CUSTOMER);

        when(userDAO.insertUser(user)).thenReturn(true);

        boolean result = userService.registerUser(user);

        assertTrue(result);
        verify(userDAO, times(1)).insertUser(user);
    }

    @Test
    void testGetUserById() throws Exception {
        User user = new User(1, "testuser", "password", UserRole.CUSTOMER);

        when(userDAO.getUserById(1)).thenReturn(user);

        User result = userService.getUserById(1);
        assertNotNull(result);
        assertEquals("testuser", result.getUsername());

        verify(userDAO, times(1)).getUserById(1);
    }

    @Test
    void testChangeUserRole() throws Exception {
        User user = new User(1, "testuser", "password", UserRole.CUSTOMER);

        when(userDAO.updateUserRole(1, UserRole.ADMIN)).thenReturn(true);

        boolean result = userService.changeUserRole(1, UserRole.ADMIN);

        assertTrue(result);
        verify(userDAO, times(1)).updateUserRole(1, UserRole.ADMIN);
    }

    @Test
    void testCreateUserFailsWhenUsernameExists() {
        User existingUser = new User("john_doe", "password123");

        when(userDAO.findByUsername("john_doe")).thenReturn(Optional.of(existingUser));

        assertThrows(UsernameTakenException.class, () -> userService.createUser(existingUser));
    }

    @Test
    void testUpdateUserWithInvalidData() {
        User invalidUser = new User(null, ""); // invalid username and password

        assertThrows(IllegalArgumentException.class, () -> userService.updateUser(invalidUser));
    }

}
