package numberrangesummarizer;
import java.util.Collection;
import java.util.Collections;
import java.util.TreeSet;

public class NumberRangeSummarizerImpl implements NumberRangeSummarizer {
    
    @Override
    public Collection<Integer> collect(String input){

        //Null input cannot represent a valid list of numbers
        if(input == null){
            throw new IllegalArgumentException("Input must not be null");
        }

        String trimInput = input.trim();

        //An empty or whitespace-only input treated as an empty collection
        if(trimInput.isEmpty()){
            return Collections.emptyList();
        }

        /*
         * A TreeSet keeps numbers in ascending order and removes duplicates
         * This allows the summarizer to handle unordered input
         */
        Collection<Integer> numbers = new TreeSet<>();

        // Keep trailing empty tokens, so input eg. "1,2," is detected
        String[] tokens = trimInput.split(",", -1);

        for(String token : tokens){
            String trimToken = token.trim();

            // Rejects missing numbers, eg. input "1,,4" or "1,2,"
            if(trimToken.isEmpty()){
                throw new IllegalArgumentException("Input contains an empty number");
            }

            try{
                numbers.add(Integer.parseInt(trimToken));
            }catch (NumberFormatException exception){
                // Parsing errors converted into clear exception for invalid input
                throw new IllegalArgumentException("Invalid integer value: '" + trimToken + "'", exception);

            }
        }

        return numbers;
    }
    
    @Override
    public String summarizeCollection(Collection<Integer> input){
        if(input == null){
            throw new IllegalArgumentException("Input collection must not be null");
        }

        // An empty collection has no ranges to summarize
        if(input.isEmpty()){
            return "";
        }

        // Null elements cannot be placed in a numerical range
        for(Integer num : input){
            if(num == null){
                throw new IllegalArgumentException("Input collection must not contain null values");
            }
        }

        /*
         * Sort and remove duplicates here as well to ensure method remains robust
         * when called directly with a collection that did not come from collect()
         */
        TreeSet<Integer> sortedNumbers = new TreeSet<>(input);

        // StringBuilder used to avoid repeated creation of String objects
        StringBuilder result = new StringBuilder();

        Integer startRange = null;
        Integer endRange = null;

        for(Integer currentNum : sortedNumbers){

            // The first number begins the first potential range
            if(startRange == null){
                startRange = currentNum;
                endRange = currentNum;
                continue;
            }

            /*
             * Extend current rang when next number is sequential
             * Long arithmetic avoids integer overflow when endRange is MAX_VALUE
             */
            if((long)currentNum == (long)endRange + 1L){
                endRange = currentNum;
            } else {
                // Sequence ended, therefore append completed range
                appendRange(result, startRange, endRange);

                // Start a new range from the current number
                startRange = currentNum;
                endRange = currentNum;
            }
        }

        // Append the final range, which is not followed by another number
        appendRange(result, startRange, endRange);
        
        return result.toString();
    }

    //Appends either a single number or a range to the result
    private void appendRange(StringBuilder result, int start, int end){

        // Seperate each completed range with a comma and space
        if(result.length() > 0){
            result.append(", ");

        }

        if(start == end){
            result.append(start);
        } else {
            result.append(start).append("-").append(end);
        }

    }
}
