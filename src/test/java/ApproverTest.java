import handler.*;
import model.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ApproverTest {

    private Approver buildChain() {
        Approver manager = new Manager(1000);
        Approver director = new Director(10000);
        Approver ceo = new CEO();

        manager.setNext(director).setNext(ceo);
        return manager;
    }

    @Test
    void shouldApproveByManager() {
        Approver chain = buildChain();
        Order order = new Order("Office supplies", 500);

        String result = chain.approve(order);

        assertEquals("Manager", result);
    }

    @Test
    void shouldApproveByDirector() {
        Approver chain = buildChain();
        Order order = new Order("Server", 8000);

        String result = chain.approve(order);

        assertEquals("Director", result);
    }

    @Test
    void shouldApproveByCEO() {
        Approver chain = buildChain();
        Order order = new Order("Acquisition", 500000);

        String result = chain.approve(order);

        assertEquals("CEO", result);
    }

    @Test
    void shouldThrowExceptionWhenNoHandler() {
        Approver manager = new Manager(1000); // sem next
        Order order = new Order("Expensive", 5000);

        assertThrows(IllegalStateException.class, () -> {
            manager.approve(order);
        });
    }
}