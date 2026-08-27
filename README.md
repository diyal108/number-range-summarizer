- Number Range Summarizer
A Java implementation of the provided NumberRangeSummarizer interface. The NumberRangeSummarizerImpl class implements the required functionality to accept a comma-delimited list of integers and groups sequential numbers into ranges.

For example:

Input: 1,3,6,7,8,12,13,14,15,21,22,23,24,31
Output: 1, 3, 6-8, 12-15, 21-24, 31

- Assumptions
The following assumptions were made where behaviour was not explicitly specified:
1) Input numbers are not required to be provided in sorted order. Values are sorted in ascending order before summarisation
2) Duplicate numbers are ignored because repeated values do not affect the resulting numerical ranges
3) Two consecutive numbers are considered a range. For example, 1,2,5 is summarised as 1-2, 5
4) Whitespace surrounding individual numbers is permitted and ignored
5) Negative integers are valid input
6) Empty or whitespace-only input represents an empty collection and produces an empty summarised string
7) Non-integer values and missing values between commas are considered invalid and result in an IllegalArgumentException
8) A trailing comma is considered invalid input
9) null input is considered invalid input

These assumptions are represented by corresponding JUnit tests in NumberRangeSummarizerImplTest.java

- Requirements
1) Java 8 or later
2) JUnit 5 for running unit tests

- Running the Program 
Run Main.java and enter a comma-separated list of integers when prompted

Example: 
Enter comma-seperated numbers: 1,2,3,5,8,9,10
Summarized ranges: 1-3, 5, 8-10

- Unit Tests
Unit tests are provided in NumberRangeSummarizerImplTest.java using JUnit 5 and can be run using the Java Test Runner in Visual Studio Code
