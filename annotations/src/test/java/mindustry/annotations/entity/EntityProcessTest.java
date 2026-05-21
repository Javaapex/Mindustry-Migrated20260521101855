package mindustry.annotations.entity;

import arc.files.Fi;
import arc.func.Prov;
import arc.struct.Seq;
import arc.util.Log;
import com.squareup.javapoet.TypeSpec;
import mindustry.annotations.Annotations;
import mindustry.annotations.EntityProcess;
import mindustry.annotations.util.TypeIOResolver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import java.lang.annotation.Annotation;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EntityProcessTest {

    @Mock
    private TypeIOResolver typeIOResolver;

    @InjectMocks
    private EntityProcess entityProcess;

    @BeforeEach
    void setup() {
        entityProcess.rounds = 3;
    }

    @Test
    void testProcessRound1() {
        // Arrange
        when(typeIOResolver.resolve(any())).thenReturn(mock(ClassSerializer.class));

        // Act
        entityProcess.process(mock(RoundEnvironment.class));

        // Assert
        assertEquals(3, entityProcess.rounds);
    }

    @Test
    void testProcessRound1NullTypeIOResolver() {
        // Arrange
        when(typeIOResolver.resolve(any())).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> entityProcess.process(mock(RoundEnvironment.class)));
    }

    @Test
    void testProcessRound1Exception() {
        // Arrange
        when(typeIOResolver.resolve(any())).thenThrow(new RuntimeException());

        // Act and Assert
        assertThrows(RuntimeException.class, () -> entityProcess.process(mock(RoundEnvironment.class)));
    }

    @Test
    void testGetDependencies() {
        // Arrange
        Stype component = mock(Stype.class);
        when(component.interfaces()).thenReturn(new Seq<>());

        // Act
        Seq<Stype> dependencies = entityProcess.getDependencies(component);

        // Assert
        assertEquals(0, dependencies.size);
    }

    @Test
    void testGetDependenciesWithInterfaces() {
        // Arrange
        Stype component = mock(Stype.class);
        Stype interface1 = mock(Stype.class);
        Stype interface2 = mock(Stype.class);
        when(component.interfaces()).thenReturn(new Seq<>(interface1, interface2));

        // Act
        Seq<Stype> dependencies = entityProcess.getDependencies(component);

        // Assert
        assertEquals(2, dependencies.size);
    }

    @Test
    void testWrite() {
        // Arrange
        TypeSpec.Builder typeSpec = TypeSpec.interfaceBuilder("TestInterface");

        // Act
        entityProcess.write(typeSpec);

        // Assert
        verify(typeIOResolver, times(1)).resolve(any());
    }

    @Test
    void testWriteNullTypeSpec() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> entityProcess.write(null));
    }
}