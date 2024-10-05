import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.webshop.model.order.Order;
import com.webshop.model.order.OrderDAO;
import com.webshop.model.item.ItemDAO;
import com.webshop.model.order.OrderServiceImpl;

class OrderServiceImplTest {

    @Mock
    private OrderDAO orderDAO;

    @Mock
    private ItemDAO itemDAO; // Assume the OrderServiceImpl depends on both DAOs

    @InjectMocks
    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddOrder() throws Exception {
        Order order = new Order(1, 100.0, new ArrayList<>());

        when(orderDAO.insertOrder(order)).thenReturn(true);

        boolean result = orderService.addOrder(order);

        assertTrue(result);
        verify(orderDAO, times(1)).insertOrder(order);
    }

    @Test
    void testGetAllOrders() throws Exception {
        List<Order> orders = Arrays.asList(new Order(1, 100.0, new ArrayList<>()));

        when(orderDAO.getAllOrders()).thenReturn(orders);

        List<Order> result = orderService.getAllOrders();

        assertEquals(1, result.size());
        verify(orderDAO, times(1)).getAllOrders();
    }

    @Test
    void testProcessOrderFailsWhenOrderIsEmpty() {
        Order emptyOrder = new Order(Collections.emptyList());

        assertThrows(IllegalArgumentException.class, () -> orderService.processOrder(emptyOrder));
    }

}
