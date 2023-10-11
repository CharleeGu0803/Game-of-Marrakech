## Code Review

Reviewed by: <Jing Gu>, <u7777749>

Reviewing code written by: <Jiaixin Xiao> <u7769692>

Component: <public static List<String> splitBoardStrings(String gameStrings)  
            public static Object[] splitRugStrings(String rugString)>

### Comments 

<1. best features ：Regular expressions are used effectively to extract the required patterns from the board string making it easier to modify one part without affecting the other，and the separated string would be used directly by other methods  
 2.Documentation: the code is well-documented in order to explain individual parts of the code   
 3.Program Decomposition: those methods belong to the StringUtil class that deals with game string processing or board management,which would be used mainly in the test part,so it's pretty important for the whole project   
\
 4.Variable names are descriptive (boardStrList, letterPattern, etc.)However, the method name splitBoardStrings might be slightly misleading. One might expect it to split the board strings into parts, but it's extracting specific patterns.  
 5.Spacing: The code is spaced consistently and is neatly organized.  
 6.Bracing Style: The code uses the common "Egyptian brackets" style used in Java, which is placing the opening bracket on the same line as the statement. This is consistent throughout the code.  
 In summary: The code is reasonably well-written, but improvements can be made in terms of method naming >




