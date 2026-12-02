package com.britakee.powerarmor.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * An armor model read from a Blockbench "modded entity" file (box UV, groups with cubes).
 *
 * <p>All values are already converted to Minecraft model space, so a renderer can use them as they are:
 * part offsets are relative to the parent group, rotations are in radians, and cube boxes are relative
 * to their group's pivot. The conversion rules were checked cube by cube against the compiled FIPA T-45 model.
 * This class has no Minecraft dependency, so it can be tested without starting the game.
 */
public record BbModel(int textureWidth, int textureHeight, List<Group> roots) {

    /** A box with its texture offset. */
    public record Cube(float x, float y, float z, float width, float height, float depth, int u, int v) {
    }

    /** A named pivot with cubes and child groups. */
    public record Group(String name, float x, float y, float z, float rotX, float rotY, float rotZ,
                        List<Cube> cubes, List<Group> children) {
    }

    // Blockbench model space has its origin at the player's feet, Minecraft's at the neck.
    private static final float[] ROOT_ORIGIN = {0f, 24f, 0f};

    public int groupCount() {
        return roots.stream().mapToInt(BbModel::countGroups).sum();
    }

    public int cubeCount() {
        return roots.stream().mapToInt(BbModel::countCubes).sum();
    }

    public Group root(String name) {
        return roots.stream()
                .filter(group -> group.name().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No top-level group named " + name));
    }

    public static BbModel parse(Reader reader) {
        JsonObject file = JsonParser.parseReader(reader).getAsJsonObject();
        JsonObject resolution = file.getAsJsonObject("resolution");
        Map<String, JsonObject> cubesById = new HashMap<>();
        for (JsonElement element : file.getAsJsonArray("elements")) {
            JsonObject cube = element.getAsJsonObject();
            cubesById.put(cube.get("uuid").getAsString(), cube);
        }
        List<Group> roots = new ArrayList<>();
        for (JsonElement entry : file.getAsJsonArray("outliner")) {
            if (!entry.isJsonObject()) {
                throw new IllegalArgumentException("A cube outside of any group is not supported");
            }
            roots.add(parseGroup(entry.getAsJsonObject(), ROOT_ORIGIN, cubesById));
        }
        return new BbModel(resolution.get("width").getAsInt(), resolution.get("height").getAsInt(), List.copyOf(roots));
    }

    private static Group parseGroup(JsonObject json, float[] parentOrigin, Map<String, JsonObject> cubesById) {
        float[] origin = floats(json.getAsJsonArray("origin"));
        float[] rotation = json.has("rotation") ? floats(json.getAsJsonArray("rotation")) : new float[3];
        List<Cube> cubes = new ArrayList<>();
        List<Group> children = new ArrayList<>();
        for (JsonElement child : json.getAsJsonArray("children")) {
            if (child.isJsonObject()) {
                children.add(parseGroup(child.getAsJsonObject(), origin, cubesById));
            } else {
                cubes.add(parseCube(requireCube(cubesById, child.getAsString()), origin));
            }
        }
        return new Group(
                json.get("name").getAsString(),
                -(origin[0] - parentOrigin[0]),
                -(origin[1] - parentOrigin[1]),
                origin[2] - parentOrigin[2],
                (float) Math.toRadians(-rotation[0]),
                (float) Math.toRadians(-rotation[1]),
                (float) Math.toRadians(rotation[2]),
                List.copyOf(cubes),
                List.copyOf(children));
    }

    private static JsonObject requireCube(Map<String, JsonObject> cubesById, String id) {
        JsonObject cube = cubesById.get(id);
        if (cube == null) {
            throw new IllegalArgumentException("The outliner points to a cube that does not exist: " + id);
        }
        return cube;
    }

    private static Cube parseCube(JsonObject json, float[] origin) {
        float[] from = floats(json.getAsJsonArray("from"));
        float[] to = floats(json.getAsJsonArray("to"));
        JsonArray uv = json.getAsJsonArray("uv_offset");
        return new Cube(
                origin[0] - to[0],
                origin[1] - to[1],
                from[2] - origin[2],
                to[0] - from[0],
                to[1] - from[1],
                to[2] - from[2],
                uv.get(0).getAsInt(),
                uv.get(1).getAsInt());
    }

    private static float[] floats(JsonArray array) {
        float[] values = new float[array.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = array.get(i).getAsFloat();
        }
        return values;
    }

    private static int countGroups(Group group) {
        return 1 + group.children().stream().mapToInt(BbModel::countGroups).sum();
    }

    private static int countCubes(Group group) {
        return group.cubes().size() + group.children().stream().mapToInt(BbModel::countCubes).sum();
    }
}
