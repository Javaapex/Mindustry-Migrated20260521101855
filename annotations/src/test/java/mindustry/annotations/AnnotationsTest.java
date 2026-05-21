package mindustry.annotations;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AnnotationsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        Annotations obj = new Annotations();
        assertNotNull(obj);
    }
}