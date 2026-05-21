package mindustry.annotations.impl;

import arc.struct.Seq;
import com.squareup.javapoet.TypeSpec;
import mindustry.annotations.Annotations.Struct;
import mindustry.annotations.Annotations.StructField;
import mindustry.annotations.util.Svar;
import mindustry.annotations.util.Stype;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.lang.model.element.Element;
import javax.lang.model.type.TypeKind;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StructProcessTest {

    @Mock
    private RoundEnvironment env;

    @Mock
    private Stype elem;

    @Mock
    private Svar var;

    @InjectMocks
    private StructProcess structProcess;

    @BeforeEach
    void setup() {
        when(elem.name()).thenReturn("TestStruct");
        when(var.mirror().getKind()).thenReturn(TypeKind.BOOLEAN);
        when(var.annotation(StructField.class)).thenReturn(mock(StructField.class));
    }

    @Test
    void testProcess() {
        Seq<Stype> elements = mock(Seq.class);
        when(env.getElementsAnnotatedWith(any())).thenReturn(elements);
        when(elements.get(any())).thenReturn(elem);
        structProcess.process(env);
        verify(env, times(1)).getElementsAnnotatedWith(any());
    }

    @Test
    void testVarSizeBoolean() {
        when(var.mirror().getKind()).thenReturn(TypeKind.BOOLEAN);
        assertEquals(1, StructProcess.varSize(var));
    }

    @Test
    void testVarSizeFloat() {
        when(var.mirror().getKind()).thenReturn(TypeKind.FLOAT);
        assertEquals(32, StructProcess.varSize(var));
    }

    @Test
    void testVarSizeByte() {
        when(var.mirror().getKind()).thenReturn(TypeKind.BYTE);
        assertEquals(8, StructProcess.varSize(var));
    }

    @Test
    void testVarSizeShort() {
        when(var.mirror().getKind()).thenReturn(TypeKind.SHORT);
        assertEquals(16, StructProcess.varSize(var));
    }

    @Test
    void testVarSizeChar() {
        when(var.mirror().getKind()).thenReturn(TypeKind.CHAR);
        assertEquals(32, StructProcess.varSize(var));
    }

    @Test
    void testVarSizeInt() {
        when(var.mirror().getKind()).thenReturn(TypeKind.INT);
        assertEquals(32, StructProcess.varSize(var));
    }

    @Test
    void testVarSizeInvalidType() {
        when(var.mirror().getKind()).thenReturn(TypeKind.DOUBLE);
        assertThrows(IllegalArgumentException.class, () -> StructProcess.varSize(var));
    }

    @Test
    void testTypeForSizeByte() {
        assertEquals(byte.class, StructProcess.typeForSize(8));
    }

    @Test
    void testTypeForSizeShort() {
        assertEquals(short.class, StructProcess.typeForSize(16));
    }

    @Test
    void testTypeForSizeInt() {
        assertEquals(int.class, StructProcess.typeForSize(32));
    }

    @Test
    void testTypeForSizeLong() {
        assertEquals(long.class, StructProcess.typeForSize(64));
    }

    @Test
    void testTypeForSizeInvalid() {
        assertThrows(IllegalArgumentException.class, () -> StructProcess.typeForSize(128));
    }

    @Test
    void testBitString() {
        assertEquals("0b10000000L", StructProcess.bitString(7, 8));
    }

    @Test
    void testBitStringTotalSize() {
        assertEquals("0b11110000L", StructProcess.bitString(4, 8));
    }
}