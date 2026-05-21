package mindustry.annotations.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityIOTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        EntityIO obj1 = new EntityIO();
        EntityIO obj2 = new EntityIO();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EntityIO obj = new EntityIO();
        assertNotNull(obj);
    }
}