package com.zircky.industrialsorcerygreg.common.data.multiblock;

import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.multiblock.pattern.MultiblockPatternBuilder;
import com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

import static com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection.*;

public final class ISGMultiBlockFileReader {

  private ISGMultiBlockFileReader() {
  }

  public static MultiblockPatternBuilder start(MultiblockMachineDefinition definition, String name) {
    String[][] slices = loadSlices(name);
    MultiblockPatternBuilder pattern = MultiblockPatternBuilder.start(FRONT, UP, RIGHT);
    for (String[] slice : slices) {
      pattern.slice(slice);
    }
    return pattern;
  }

  public static MultiblockPatternBuilder start(MultiblockMachineDefinition definition, String name,
                                               RelativeDirection... directions) {
    String[][] slices = loadSlices(name);
    MultiblockPatternBuilder pattern = directions.length == 3 ?
        MultiblockPatternBuilder.start(directions[0], directions[1], directions[2]) : MultiblockPatternBuilder.start();
    for (String[] aisle : slices) {
      pattern.slice(aisle);
    }
    return pattern;
  }

  /**
   * Raw Slices of a pattern resource: [aisle toward front][row bottom-up][column toward left].
   */
  public static String[][] loadSlices(String name) {
    String resource = "pattern/" + name + ".mbs";
    try (InputStream stream = ISGMultiBlockFileReader.class.getClassLoader().getResourceAsStream(resource)) {
      if (stream == null) {
        throw new IllegalStateException("Missing multiblock pattern resource: " + resource);
      }
      try (DataInputStream input = new DataInputStream(stream)) {
        int outer = input.readInt();
        String[][] Slices = new String[outer][];
        for (int i = 0; i < outer; i++) {
          int inner = input.readInt();
          Slices[i] = new String[inner];
          for (int j = 0; j < inner; j++) {
            int length = input.readInt();
            StringBuilder row = new StringBuilder(length);
            for (int index = 0; index < length; index++) {
              row.append(decodeSymbol(input.readUnsignedByte()));
            }
            Slices[i][j] = row.toString();
          }
        }
        return Slices;
      }
    } catch (IOException e) {
      throw new RuntimeException("Failed to load multiblock pattern: " + resource, e);
    }
  }

  private static char decodeSymbol(int symbol) {
    return switch (symbol) {
      case 0 -> 'C';
      case 1 -> 'B';
      case 2 -> 'A';
      case 3 -> 'J';
      case 4 -> 'G';
      case 5 -> 'F';
      case 6 -> 'E';
      case 7 -> 'D';
      case 8 -> 'K';
      case 9 -> 'L';
      case 10 -> 'I';
      case 11 -> 'H';
      case 12 -> 'O';
      case 13 -> 'N';
      case 14 -> 'M';
      case 15 -> 'P';
      case 16 -> 'S';
      case 18 -> 'Q';
      case 20 -> 'R';
      case 21 -> 'V';
      case 22 -> 'X';
      case 23 -> '1';
      case 24 -> '2';
      case 25 -> '3';
      case 19 -> ' ';
      case 61 -> '~';
      case 99 -> ' ';
      default -> throw new IllegalArgumentException("Unknown multiblock pattern symbol: " + symbol);
    };
  }
}
