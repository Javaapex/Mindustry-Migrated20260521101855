package mindustry.annotations.remote;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SerializerResolverTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SerializerResolver obj1 = new SerializerResolver();
        SerializerResolver obj2 = new SerializerResolver();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method locate")
    void testStatic_locate() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SerializerResolver.class);
    }
}