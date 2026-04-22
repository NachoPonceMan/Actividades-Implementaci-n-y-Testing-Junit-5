package org.iesvdm.tddjava.asserts;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MiniDesarrollosTest {

    MiniDesarrollo miniDesarrollos = new MiniDesarrollo();

    // ============================================================
    // EJERCICIO 1: countDigitOccurrences
    // ============================================================
    @Test
    void countDigitOccurrencesTest() {
        int result = miniDesarrollos.countDigitOccurrences(5551235, 5);
        assertEquals(4, result);

        result = miniDesarrollos.countDigitOccurrences(2468, 1);
        assertEquals(0, result);

        result = miniDesarrollos.countDigitOccurrences(7, 7);
        assertEquals(1, result);

        result = miniDesarrollos.countDigitOccurrences(9999, 9);
        assertEquals(4, result);
    }

    // ============================================================
    // EJERCICIO 2: firstIndexOf
    // ============================================================
    @Test
    void firstIndexOfTest() {
        int index = miniDesarrollos.firstIndexOf(new int[]{9, 8, 7, 6}, 7);
        assertEquals(2, index);

        index = miniDesarrollos.firstIndexOf(new int[]{1, 2, 3, 4}, 5);
        assertEquals(-1, index);

        index = miniDesarrollos.firstIndexOf(new int[]{5, 2, 3}, 5);
        assertEquals(0, index);

        index = miniDesarrollos.firstIndexOf(new int[]{}, 3);
        assertEquals(-1, index);
    }

    // ============================================================
    // EJERCICIO 3: lastIndexOf
    // ============================================================
    @Test
    void lastIndexOfTest() {
        int[] array = new int[]{5, 3, 5, 7, 5, 9};

        int index = miniDesarrollos.lastIndexOf(array, 5);
        assertEquals(4, index);

        index = miniDesarrollos.lastIndexOf(array, 10);
        assertEquals(-1, index);

        index = miniDesarrollos.lastIndexOf(new int[]{7}, 7);
        assertEquals(0, index);
    }

    // ============================================================
    // EJERCICIO 4: reverseCopy
    // ============================================================
    @Test
    void reverseCopyTest() {
        int[] reverseArray = miniDesarrollos.reverseCopy(new int[]{});
        assertArrayEquals(new int[]{}, reverseArray);

        reverseArray = miniDesarrollos.reverseCopy(new int[]{4, 5, 6, 7});
        assertArrayEquals(new int[]{7, 6, 5, 4}, reverseArray);

        reverseArray = miniDesarrollos.reverseCopy(new int[]{9});
        assertArrayEquals(new int[]{9}, reverseArray);

        int[] original = {1, 2, 3};
        miniDesarrollos.reverseCopy(original);
        assertArrayEquals(new int[]{1, 2, 3}, original); // no modifica el original
    }

    // ============================================================
    // EJERCICIO 5: sumGreaterThan
    // ============================================================
    @Test
    void sumGreaterThanTest() {
        int result = miniDesarrollos.sumGreaterThan(new int[]{2, 10, 5, 1}, 4);
        assertEquals(15, result);

        result = miniDesarrollos.sumGreaterThan(new int[]{1, 2, 3}, 10);
        assertEquals(0, result);

        result = miniDesarrollos.sumGreaterThan(new int[]{5, 6, 7}, 1);
        assertEquals(18, result);

        result = miniDesarrollos.sumGreaterThan(new int[]{}, 10);
        assertEquals(0, result);
    }

    // ============================================================
    // EJERCICIO 6: countEvenNumbers
    // ============================================================
    @Test
    void countEvenNumbersTest() {
        int result = miniDesarrollos.countEvenNumbers(new int[]{2, 4, 6, 7});
        assertEquals(3, result);

        result = miniDesarrollos.countEvenNumbers(new int[]{1, 3, 5, 7});
        assertEquals(0, result);

        result = miniDesarrollos.countEvenNumbers(new int[]{8});
        assertEquals(1, result);

        result = miniDesarrollos.countEvenNumbers(new int[]{2, 4, 6});
        assertEquals(3, result);

        result = miniDesarrollos.countEvenNumbers(new int[]{});
        assertEquals(0, result);
    }

    // ============================================================
    // EJERCICIO 7: duplicateChars
    // ============================================================
    @Test
    void duplicateCharsTest() {
        String result = miniDesarrollos.duplicateChars("xyz");
        assertEquals("xxyyzz", result);

        result = miniDesarrollos.duplicateChars("Java");
        assertEquals("JJaavvaa", result);

        result = miniDesarrollos.duplicateChars("");
        assertEquals("", result);

        result = miniDesarrollos.duplicateChars("a");
        assertEquals("aa", result);
    }

    // ============================================================
    // EJERCICIO 8: removeChar
    // ============================================================
    @Test
    void removeCharTest() {
        String result = miniDesarrollos.removeChar("programacion", 'a');
        assertEquals("progrmcion", result);

        result = miniDesarrollos.removeChar("codigo", 'x');
        assertEquals("codigo", result);

        result = miniDesarrollos.removeChar("aaa", 'a');
        assertEquals("", result);

        result = miniDesarrollos.removeChar("", 'a');
        assertEquals("", result);
    }

    // ============================================================
    // EJERCICIO 9: countWords
    // ============================================================
    @Test
    void countWordsTest() {
        int result = miniDesarrollos.countWords("hola mundo prueba");
        assertEquals(3, result);

        result = miniDesarrollos.countWords("hola");
        assertEquals(1, result);

        result = miniDesarrollos.countWords("  uno   dos tres  ");
        assertEquals(3, result);

        result = miniDesarrollos.countWords("");
        assertEquals(0, result);
    }

    // ============================================================
    // EJERCICIO 10: isPalindrome
    // ============================================================
    @Test
    void isPalindromeTest() {
        assertTrue(miniDesarrollos.isPalindrome("oso"));
        assertFalse(miniDesarrollos.isPalindrome("java"));
        assertTrue(miniDesarrollos.isPalindrome("abba"));
        assertTrue(miniDesarrollos.isPalindrome(""));
        assertTrue(miniDesarrollos.isPalindrome("a"));
    }

    // ============================================================
    // EJERCICIO 11: startsAndEndsWithSameChar
    // ============================================================
    @Test
    void testStartsAndEndsWithSameChar() {
        assertTrue(miniDesarrollos.startsAndEndsWithSameChar("radar"));
        assertFalse(miniDesarrollos.startsAndEndsWithSameChar("casa"));
        assertTrue(miniDesarrollos.startsAndEndsWithSameChar("a"));
        assertFalse(miniDesarrollos.startsAndEndsWithSameChar(""));
    }

    // ============================================================
    // EJERCICIO 12: splitInHalf
    // ============================================================
    @Test
    void testSplitInHalf() {
        assertArrayEquals(new String[]{"ab", "cd"}, miniDesarrollos.splitInHalf("abcd"));
        assertArrayEquals(new String[]{"ab", "cde"}, miniDesarrollos.splitInHalf("abcde"));
        assertArrayEquals(new String[]{"", ""}, miniDesarrollos.splitInHalf(""));
        assertArrayEquals(new String[]{"", "a"}, miniDesarrollos.splitInHalf("a"));
    }

    // ============================================================
    // EJERCICIO 13: replaceDigit
    // ============================================================
    @Test
    void testReplaceDigit() {
        assertEquals(129491, miniDesarrollos.replaceDigit(123431, 3, 9));
        assertEquals(111, miniDesarrollos.replaceDigit(555, 5, 1));
        assertEquals(2468, miniDesarrollos.replaceDigit(2468, 7, 0));
        assertEquals(9, miniDesarrollos.replaceDigit(5, 5, 9));
    }

    // ============================================================
    // EJERCICIO 14: mergeAlternating
    // ============================================================
    @Test
    void testMergeAlternating() {
        assertEquals("aXbYcZ", miniDesarrollos.mergeAlternating("abc", "XYZ"));
        assertEquals("h1o2la", miniDesarrollos.mergeAlternating("hola", "12"));
        assertEquals("abc", miniDesarrollos.mergeAlternating("", "abc"));
        assertEquals("", miniDesarrollos.mergeAlternating("", ""));
    }

    // ============================================================
    // EJERCICIO 15: commonPrefixLength
    // ============================================================
    @Test
    void testCommonPrefixLength() {
        assertEquals(3, miniDesarrollos.commonPrefixLength("programa", "proceso"));
        assertEquals(4, miniDesarrollos.commonPrefixLength("java", "javascript"));
        assertEquals(0, miniDesarrollos.commonPrefixLength("sol", "luna"));
        assertEquals(5, miniDesarrollos.commonPrefixLength("mismo", "mismo"));
    }

    // ============================================================
    // EJERCICIO 16: maxInArray
    // ============================================================
    @Test
    void testMaxInArray() {
        assertEquals(9, miniDesarrollos.maxInArray(new int[]{4, 8, 2, 9, 1}));
        assertEquals(-1, miniDesarrollos.maxInArray(new int[]{-3, -8, -1}));
        assertEquals(7, miniDesarrollos.maxInArray(new int[]{7}));
        assertThrows(IllegalArgumentException.class, () -> miniDesarrollos.maxInArray(new int[]{}));
    }

    // ============================================================
    // EJERCICIO 17: minPosition
    // ============================================================
    @Test
    void testMinPosition() {
        assertEquals(1, miniDesarrollos.minPosition(new int[]{4, 2, 7, 2}));
        assertEquals(0, miniDesarrollos.minPosition(new int[]{9}));
        assertEquals(-1, miniDesarrollos.minPosition(new int[]{}));
        assertEquals(2, miniDesarrollos.minPosition(new int[]{5, 5, 1, 1}));
    }

    // ============================================================
    // EJERCICIO 18: containsOnlyLetters
    // ============================================================
    @Test
    void testContainsOnlyLetters() {
        assertTrue(miniDesarrollos.containsOnlyLetters("Hola"));
        assertFalse(miniDesarrollos.containsOnlyLetters("Hola123"));
        assertTrue(miniDesarrollos.containsOnlyLetters("abcDEF"));
        assertFalse(miniDesarrollos.containsOnlyLetters(""));
        assertFalse(miniDesarrollos.containsOnlyLetters("con espacios"));
    }

    // ============================================================
    // EJERCICIO 19: scalarProductOfArrays
    // ============================================================
    @Test
    void testScalarProductOfArrays() {
        assertEquals(32, miniDesarrollos.scalarProductOfArrays(new int[]{1, 2, 3}, new int[]{4, 5, 6}));
        assertEquals(14, miniDesarrollos.scalarProductOfArrays(new int[]{2, 0}, new int[]{7, 8}));
        assertEquals(0, miniDesarrollos.scalarProductOfArrays(new int[]{}, new int[]{}));
        assertThrows(IllegalArgumentException.class,
                () -> miniDesarrollos.scalarProductOfArrays(new int[]{1}, new int[]{1, 2}));
    }

    // ============================================================
    // EJERCICIO 20: countCharBlocks
    // ============================================================
    @Test
    void testCountCharBlocks() {
        assertEquals(2, miniDesarrollos.countCharBlocks("aaabbbaaac", 'a'));
        assertEquals(0, miniDesarrollos.countCharBlocks("bbbb", 'a'));
        assertEquals(3, miniDesarrollos.countCharBlocks("aXaXa", 'a'));
        assertEquals(1, miniDesarrollos.countCharBlocks("aaa", 'a'));
    }
}
