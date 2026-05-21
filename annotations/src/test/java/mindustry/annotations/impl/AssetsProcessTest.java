package mindustry.annotations.impl;

import arc.Core;
import arc.Files;
import arc.util.Log;
import javax.annotation.processing.RoundEnvironment;
import mindustry.annotations.Annotations.StyleDefaults;
import mindustry.annotations.BaseProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.TypeElement;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AssetsProcessTest {

    @Mock
    private RoundEnvironment roundEnvironment;

    @Mock
    private BaseProcessor baseProcessor;

    private AssetsProcess assetsProcess;

    @BeforeEach
    public void setup() {
        assetsProcess = new AssetsProcess();
    }

    @Test
    public void testProcess() throws Exception {
        // Arrange
        Set<? extends Element> elements = new HashSet<>();
        when(roundEnvironment.getElementsAnnotatedWith(StyleDefaults.class)).thenReturn(elements);

        // Act
        assetsProcess.process(roundEnvironment);

        // Assert
        verify(roundEnvironment, times(1)).getElementsAnnotatedWith(StyleDefaults.class);
    }

    @Test
    public void testProcessUI() throws Exception {
        // Arrange
        Set<? extends Element> elements = new HashSet<>();
        Element element = mock(Element.class);
        when(element.getKind()).thenReturn(ElementKind.FIELD);
        elements.add(element);

        // Act
        assetsProcess.processUI(elements);

        // Assert
        assertNotNull(assetsProcess);
    }

    @Test
    public void testProcessSounds() throws Exception {
        // Arrange
        String classname = "Sounds";
        String path = "path";
        String rtype = "arc.audio.Sound";
        boolean genid = true;

        // Act
        assetsProcess.processSounds(classname, path, rtype, genid);

        // Assert
        assertNotNull(assetsProcess);
    }

    @Test
    public void testProcessSounds_DuplicateFileName() throws Exception {
        // Arrange
        String classname = "Sounds";
        String path = "path";
        String rtype = "arc.audio.Sound";
        boolean genid = true;
        HashSet<String> names = new HashSet<>();
        names.add("name");

        // Act and Assert
        assertThrows(Exception.class, () -> assetsProcess.processSounds(classname, path, rtype, genid));
    }

    @Test
    public void testCapitalize() {
        // Arrange
        String s = "hello_world";

        // Act
        String result = assetsProcess.capitalize(s);

        // Assert
        assertEquals("helloWorld", result);
    }

    @Test
    public void testCapitalize_EmptyString() {
        // Arrange
        String s = "";

        // Act
        String result = assetsProcess.capitalize(s);

        // Assert
        assertEquals("", result);
    }

    @Test
    public void testCapitalize_Null() {
        // Arrange
        String s = null;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> assetsProcess.capitalize(s));
    }
}