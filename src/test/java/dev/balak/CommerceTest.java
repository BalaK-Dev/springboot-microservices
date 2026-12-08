package dev.balak;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CommerceTest {
 @Test void reservation(){var c=new Commerce();c.set("a",new Commerce.Item(5));assertEquals(3,c.reserve("a",new Commerce.Item(2)).quantity());assertThrows(org.springframework.web.server.ResponseStatusException.class,()->c.reserve("a",new Commerce.Item(4)));}
}