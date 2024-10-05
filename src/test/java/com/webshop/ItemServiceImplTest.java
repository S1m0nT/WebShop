import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDAO;
import com.webshop.model.item.ItemServiceImpl;

class ItemServiceImplTest {

    @Mock
    private ItemDAO itemDAO; // Mock the DAO

    @InjectMocks
    private ItemServiceImpl itemService; // Class under test

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Initialize mocks
    }

    @Test
    void testAddItem() throws Exception {
        Item item = new Item(1, "Test Item", 10);

        // Stub the DAO method
        when(itemDAO.insertItem(item)).thenReturn(true);

        boolean result = itemService.addItem(item);

        assertTrue(result);
        verify(itemDAO, times(1)).insertItem(item);
    }

    @Test
    void testGetItemById() throws Exception {
        Item item = new Item(1, "Test Item", 10);

        // Mock the DAO's response
        when(itemDAO.getItemById(1)).thenReturn(item);

        Item result = itemService.getItemById(1);
        assertNotNull(result);
        assertEquals("Test Item", result.getName());

        verify(itemDAO, times(1)).getItemById(1);
    }

    @Test
    void testUpdateItemStock() throws Exception {
        Item item = new Item(1, "Test Item", 10);

        when(itemDAO.updateItemStock(item)).thenReturn(true);

        boolean result = itemService.updateItemStock(item);

        assertTrue(result);
        verify(itemDAO, times(1)).updateItemStock(item);
    }

    @Test
    void testGetItemByIdThrowsExceptionWhenItemNotFound() {
        long nonExistentId = 999L;

        when(itemDAO.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(ItemNotFoundException.class, () -> itemService.getItemById(nonExistentId));
    }

}
