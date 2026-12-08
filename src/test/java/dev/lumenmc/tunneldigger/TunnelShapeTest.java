package dev.lumenmc.tunneldigger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.lumenmc.tunneldigger.model.TunnelShape;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class TunnelShapeTest {
	@Test
	void cellCountIsWidthTimesHeight() {
		for (TunnelShape s : TunnelShape.values()) {
			assertEquals(s.width() * s.height(), s.cells().size(), s.label());
		}
	}

	@Test
	void oddWidthsAreCentredOnThePlayer() {
		Set<Integer> lat = TunnelShape.FIVE_BY_FIVE.cells().stream().map(TunnelShape.Cell::lateral).collect(Collectors.toSet());
		assertEquals(Set.of(-2, -1, 0, 1, 2), lat);
		assertEquals(Set.of(0), TunnelShape.ONE_BY_TWO.cells().stream().map(TunnelShape.Cell::lateral).collect(Collectors.toSet()));
	}

	@Test
	void evenWidthsExtendRight() {
		Set<Integer> lat = TunnelShape.TWO_BY_TWO.cells().stream().map(TunnelShape.Cell::lateral).collect(Collectors.toSet());
		assertEquals(Set.of(0, 1), lat);
	}

	@Test
	void layersAreMinedBottomUpAndStartAtFeet() {
		TunnelShape s = TunnelShape.THREE_BY_THREE;
		assertEquals(0, s.cells().get(0).vertical());
		assertTrue(s.cells().stream().allMatch(c -> c.vertical() >= 0 && c.vertical() < s.height()));
		for (int i = 1; i < s.cells().size(); i++) {
			assertTrue(s.cells().get(i).vertical() >= s.cells().get(i - 1).vertical());
		}
	}
}
