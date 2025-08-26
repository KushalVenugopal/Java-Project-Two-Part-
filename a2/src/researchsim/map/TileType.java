package researchsim.map;

import researchsim.util.BadSaveException;
import researchsim.util.Encodable;

/**
 * Represents the type of terrain that is at a tile. <br>
 * The terrain type restricts the entities that are allowed in inhabit a tile.
 * <p>
 * A characteristic of a tile type is its encoding.
 * <table border="1">
 *      <caption>Enum definitions</caption>
 *     <tr>
 *         <th>TileType</td>
 *         <th>Encoding</td>
 *     </tr>
 *     <tr>
 *         <td>LAND</td>
 *         <td>L</td>
 *     </tr>
 *     <tr>
 *         <td>OCEAN</td>
 *         <td>O</td>
 *     </tr>
 *     <tr>
 *         <td>SAND</td>
 *         <td>S</td>
 *     </tr>
 *     <tr>
 *         <td>MOUNTAIN</td>
 *         <td>X</td>
 *     </tr>
 * </table>
 * <p>
 * For this assignment you will need to add some values to the Java enum class, see the following
 * links.<br>
 * <a href="https://docs.oracle.com/javase/tutorial/java/javaOO/enum.html">
 * Java documentation - Recommended</a>
 * <br> OR <br>
 * <a href="https://www.baeldung.com/java-enum-values">Baeldung - Java enum values (section 1-4)</a>
 * <p>
 * <span style="font-size: 1.2em;">
 * <b>NOTE:</b> You do <b>not</b> need to implement the {@code values()} or
 * {@code valueOf(String)} methods as part of the assignment.
 * Their implementations are generated automatically by the compiler.
 * Also, you do <b>not</b> need to implement the {@code Serializable} or {@code Comparable}
 * interfaces, or extend {@code Enum}.
 * </span>
 *
 */
public enum TileType implements Encodable {
    /**
     * Generic land area for ground based entities
     *
     */
    LAND("L"),
    /**
     * Generic sea area for water based entities
     *
     */
    OCEAN("O"),
    /**
     * Sandy terrain to transition between LAND and SEA or represent a desert.
     *
     */
    SAND("S"),
    /**
     * A mountain, a rough terrain to inhabit, a good boundary tile.
     *
     */
    MOUNTAIN("X");

    /**
     * Label encoded
     */
    private final String label;

    /**
     * Represents the type of terrain that is at a tile.
     * @param label - Label of the tile type
     */
    TileType(String label) {
        this.label = label;
    }

    /**
     * Returns the decoded instance of the corresponding encoded string.
      * @param encoded - he encoded string containing the TileType
     * @return decoded object
     * @throws BadSaveException - if the given encoding does not match any enum 
     * elements encoding attribute
     */        
    public static TileType decode(String encoded) throws BadSaveException {
        if (encoded.equals("L")) {
            return LAND;
        } else if (encoded.equals("O")) {
            return OCEAN;
        } else if (encoded.equals("S")) {
            return SAND;
        } else if (encoded.equals("X")) {
            return MOUNTAIN;
        } else {
            throw new BadSaveException();
        }
    }

    /**
     * Returns the machine-readable encoding representation of this TileType.
     * @return encoded String representation
     */
    public String encode() {
        return this.label;
    }
}
