package numberrangesummarizer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NumberRangeSummarizerImplTest {

    private NumberRangeSummarizer summarizer;

    @BeforeEach
    void setUp(){
        // Create a fresh summarizer before each test
        summarizer = new NumberRangeSummarizerImpl();
    }

    @Test
    void summarizeProvidedExample() {

        Collection<Integer> numbers = summarizer.collect("1,3,6,7,8,12,13,14,15,21,22,23,24,31");

        String result = summarizer.summarizeCollection(numbers);

        assertEquals("1, 3, 6-8, 12-15, 21-24, 31", result);
    }

    @Test
    void handleUnsortedInput(){
        // Assumption: input does not need to already be sorted
        Collection<Integer> numbers = summarizer.collect("8,1,7,3,6");

        assertEquals("1, 3, 6-8", summarizer.summarizeCollection(numbers));
    }

    @Test
    void ignoreDuplicateNumbers(){
        // Assumption: duplicate numbers do not affect the sumarized range
        Collection<Integer> numbers = summarizer.collect("1,1,2,2,3,5");

        assertEquals("1-3, 5", summarizer.summarizeCollection(numbers));

    }

    @Test
    void summarizeUnsortedCollectionWithDuplicates(){
        Collection<Integer> numbers = Arrays.asList(8, 7, 6, 6, 3, 1);

        assertEquals("1, 3, 6-8", summarizer.summarizeCollection(numbers));
    }

    @Test
    void keepNonSequentialNumbersSeparate(){
        Collection<Integer> numbers = Arrays.asList(1, 3, 5, 7);

        assertEquals("1, 3, 5, 7", summarizer.summarizeCollection(numbers));
    }

    @Test
    void treatTwoSequentialNumbersAsRange(){
        // Assumption: two consecutive numbers are considered a valid range
        Collection<Integer> numbers = Arrays.asList(1, 2, 5);

        assertEquals("1-2, 5", summarizer.summarizeCollection(numbers));
    }

    @Test
    void supportNegativeNumbers(){
        //Assumption: valid java integers, including negatives, are supported
        Collection<Integer> numbers = Arrays.asList(-3, -2, -1, 2);

        assertEquals("-3--1, 2", summarizer.summarizeCollection(numbers));
    }

    @Test
    void ignoreWhitespaceAroundNumbers(){
        // Assumption: surrounding whitespace should not make valid input fail
        Collection<Integer> numbers = summarizer.collect(" 1, 2, 3, 5 ");

        assertEquals("1-3, 5", summarizer.summarizeCollection(numbers));
    }

    @Test
    void returnEmptyCollectionForBlankInput(){
        // Assumption: blank input represents no numbers
        Collection<Integer> numbers = summarizer.collect("    ");

        assertTrue(numbers.isEmpty());
    }

    @Test
    void returnEmptyStringForEmptyCollection(){
        assertEquals("", summarizer.summarizeCollection(Collections.emptyList()));
    }

    @Test
    void summarizeSingleNumber(){
        Collection<Integer> numbers = Arrays.asList(5);

        assertEquals("5", summarizer.summarizeCollection(numbers));
    }

    @Test
    void rejectMissingValueBetweenCommas(){
        assertThrows(IllegalArgumentException.class, () -> summarizer.collect("1,2,,4"));
    }

    @Test
    void rejectNonIntegerInput(){
        assertThrows(IllegalArgumentException.class, () -> summarizer.collect("1,2,abc,4"));
    }

    @Test
    void rejectNullStringInput(){
        assertThrows(IllegalArgumentException.class, () -> summarizer.collect(null));
    }

    @Test
    void rejectNullCollection(){
        assertThrows(IllegalArgumentException.class, () -> summarizer.summarizeCollection(null));
    }

    @Test
    void rejectTrailingComma(){
        assertThrows(IllegalArgumentException.class, () -> summarizer.collect("1,2,3,"));
    }

    @Test
    void rejectNullElementsInsideCollection(){
        Collection<Integer> numbers = Arrays.asList(1, 2, null, 4);

        assertThrows(IllegalArgumentException.class, () -> summarizer.summarizeCollection(numbers));
    }




}