package dev.lumenmc.tunneldigger.model;

import java.util.ArrayList;
import java.util.List;

/** Cross-section of the tunnel. Plain Java, no Minecraft: lateral is relative to the digger's right. */
public enum TunnelShape {
	ONE_BY_TWO(1, 2),
	TWO_BY_TWO(2, 2),
	THREE_BY_THREE(3, 3),
	FIVE_BY_FIVE(5, 5);

	private final int width;
	private final int height;
	private final List<Cell> cells;

	TunnelShape(int width, int height) {
		this.width = width;
		this.height = height;
		this.cells = buildCells(width, height);
	}

	private static List<Cell> buildCells(int width, int height) {
		int[] lateral = lateralOffsets(width);
		List<Cell> cells = new ArrayList<>();
		for (int vertical = 0; vertical < height; vertical++) {
			for (int lat : lateral) {
				cells.add(new Cell(lat, vertical));
			}
		}
		return List.copyOf(cells);
	}

	/** Odd widths centre on the player; even widths extend to the right of the player's column. */
	private static int[] lateralOffsets(int width) {
		int[] offsets = new int[width];
		int start = width % 2 == 0 ? 0 : -(width / 2);
		for (int i = 0; i < width; i++) {
			offsets[i] = start + i;
		}
		return offsets;
	}

	public int width() {
		return width;
	}

	public int height() {
		return height;
	}

	public List<Cell> cells() {
		return cells;
	}

	public String label() {
		return width + "x" + height;
	}

	public record Cell(int lateral, int vertical) {
	}
}
