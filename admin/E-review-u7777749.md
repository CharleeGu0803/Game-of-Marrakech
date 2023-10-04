## Code Review

Reviewed by: Jing Gu, u7777749

Reviewing code written by: Jiaxin Xiao, u7769692

Component: player class 127-160

### Comments 
##### the best features of this code
* playInGames is used to check if a player is out.
* getWinnerCouple and getWhetherExist extract and organize data from an array of input strings and return it as a HashMap object in order to complete task12.
##### Is the code well-documented?
* There is some annotation, but it could be written in more detail. Especially for getWinnerCouple and getWhetherExist, make it clear what the method is supposed to accomplish.
##### Is the program decomposition (class and method structure) appropriate?
* Yes, each class and method has a clear responsibility with the right number of lines of code
##### Does it follow Java code conventions (for example, are methods and variables properly named), and is the style consistent throughout?
* The naming of the code is standardized, and the indentation and formatting style is consistent. However, a certain amount of space should be reserved between methods with different roles and clearly commented, so that other programmers can easily read them.


