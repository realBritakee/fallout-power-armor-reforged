package com.britakee.powerarmor.client.model;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BbModelTest {
    private static final float DELTA = 0.0011f;
    private static BbModel t45;

    @BeforeAll
    static void loadModel() throws IOException {
        try (InputStream stream = BbModelTest.class
                .getResourceAsStream("/assets/fallout_power_armor/models/armor/t45.bbmodel");
             Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            t45 = BbModel.parse(reader);
        }
    }

    @Test
    void t45HasTheSizeOfTheOriginalModel() {
        assertEquals(256, t45.textureWidth());
        assertEquals(128, t45.textureHeight());
        assertEquals(186, t45.groupCount());
        assertEquals(232, t45.cubeCount());
    }

    @Test
    void t45HasOneTopLevelGroupPerArmorPart() {
        assertEquals(8, t45.roots().size());
        for (String name : new String[]{"body", "RightArm", "LeftArm", "LeftLeg", "RightLeg", "helm", "RightBoot", "LeftBoot"}) {
            t45.root(name);
        }
    }

    @Test
    void topLevelPartsSitOnTheVanillaPivots() {
        BbModel.Group rightArm = t45.root("RightArm");
        assertEquals(-5f, rightArm.x(), DELTA);
        assertEquals(2f, rightArm.y(), DELTA);
        BbModel.Group leftLeg = t45.root("LeftLeg");
        assertEquals(1.9f, leftLeg.x(), DELTA);
        assertEquals(12f, leftLeg.y(), DELTA);
    }

    // The expected numbers below were read from the compiled FIPA T-45 model (Modeltfourfive).
    @Test
    void rotatedChildMatchesTheCompiledModel() {
        BbModel.Group bodyo5 = t45.root("body").children().stream()
                .filter(group -> group.name().equals("bodyo_5")).findFirst().orElseThrow();
        assertEquals(3f, bodyo5.x(), DELTA);
        assertEquals(5.8f, bodyo5.y(), DELTA);
        assertEquals(-5f, bodyo5.z(), DELTA);
        assertEquals(1.2654f, bodyo5.rotX(), DELTA);
    }

    @Test
    void firstCubeMatchesTheCompiledModel() {
        BbModel.Cube cube = t45.root("body").cubes().get(0);
        assertEquals(-4f, cube.x(), DELTA);
        assertEquals(0f, cube.y(), DELTA);
        assertEquals(-2.5f, cube.z(), DELTA);
        assertEquals(8f, cube.width(), DELTA);
        assertEquals(7f, cube.height(), DELTA);
        assertEquals(1f, cube.depth(), DELTA);
        assertEquals(64, cube.u());
        assertEquals(79, cube.v());
    }

    @Test
    void cubeOutsideOfAGroupIsRejected() {
        String json = "{\"resolution\":{\"width\":16,\"height\":16},\"elements\":[],\"outliner\":[\"abc\"]}";
        assertThrows(IllegalArgumentException.class, () -> BbModel.parse(new StringReader(json)));
    }

    @Test
    void missingCubeIsRejected() {
        String json = "{\"resolution\":{\"width\":16,\"height\":16},\"elements\":[],"
                + "\"outliner\":[{\"name\":\"g\",\"origin\":[0,24,0],\"children\":[\"missing\"]}]}";
        assertThrows(IllegalArgumentException.class, () -> BbModel.parse(new StringReader(json)));
    }
}
