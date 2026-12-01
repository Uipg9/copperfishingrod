package dev.brian.copperfishingrod;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** The rod must be in the enchantable tags, or Lure / Luck of the Sea / Unbreaking / Mending never apply. */
class EnchantableTagTest {
	private static final Path TAGS = Path.of("src/main/resources/data/minecraft/tags/item/enchantable");
	private static final String ROD = "copperfishingrod:copper_fishing_rod";

	@ParameterizedTest
	@ValueSource(strings = {"fishing", "durability"})
	void tagListsTheCopperRod(String tag) throws IOException {
		Path file = TAGS.resolve(tag + ".json");
		assertTrue(Files.exists(file), "missing " + file);
		JsonArray values = JsonParser.parseString(Files.readString(file)).getAsJsonObject().getAsJsonArray("values");
		boolean listed = false;
		for (var v : values) {
			listed |= ROD.equals(v.isJsonObject() ? v.getAsJsonObject().get("id").getAsString() : v.getAsString());
		}
		assertTrue(listed, "#minecraft:enchantable/" + tag + " does not list " + ROD);
	}
}
