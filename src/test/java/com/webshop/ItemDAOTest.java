import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.webshop.model.item.Item;
import com.webshop.model.utils.DatabaseConnection;
import com.webshop.model.item.ItemDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class ItemDAOTest {

    @Mock
    private DatabaseConnection dbConnection;

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet rs;

    @InjectMocks
    private ItemDAO itemDAO;

    @BeforeEach
    void setUp() throws SQLException {
        MockitoAnnotations.openMocks(this);
        when(dbConnection.connect()).thenReturn(conn);
    }

    @Test
    void testGetItemById() throws Exception {
        Item expectedItem = new Item(1, "Test Item", 10);

        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true);
        when(rs.getInt("id")).thenReturn(1);
        when(rs.getString("name")).thenReturn("Test Item");
        when(rs.getInt("stock")).thenReturn(10);

        Item result = itemDAO.getItemById(1);

        assertNotNull(result);
        assertEquals(expectedItem.getId(), result.getId());
        assertEquals(expectedItem.getName(), result.getName());
    }
}
