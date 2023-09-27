
# Test plan

## List of classes

* List below all classes in your implementation that should have unit tests.
* For each class, list methods that can be tested in isolation.
* For each class, if there are conditions on the class' behaviour that cannot
  be tested by calling one method in isolation, give at least one example of
  a test for such a condition.

Do **not** include in your test plan the `Marrakech` class or the predefined
static methods for which we have already provided unit tests.
  
#### 1.Class Assam:
* PressedTest() : Test whether the Assam can move accroding to the button the player push 
* RedirectTest(): Test whether player can only push one button
* GetAssamPosTest(): Input a gameSting to get AssamPosition
* GetAssamDireTest(): Input a gameSting to get AssamPosition

#### 2.Class Board:
* GetSquareStringTest():Input a gameSting to get the state of every square
* GetSquareIsEmptyTest(): According to the string of every square to check if the square is empty or not and return boolean value
* GetSquareColorsTest(): A two-dimensional array representing the coordinates of the squares, checking to see if the correct rug colors have been obtained based on the coordinates.
* GetSquareIDsTest(): A two-dimensional array representing the coordinates of the squares, checking to see if the correct squareID have been obtained based on the coordinates.
* GetSquareCoordinatesTest(): According to the string of every square to check if the coordinates of blanket is correct or not

#### 3.Class Gamestate:
* GetSplitStringTest():Input a gamestring,check if playerString assamString and boardString is correct

#### 4.Class Player:
* PlayerStringTest(): Input a gameSting to check if playerstring is divided into spPlayers
* GetPlayerColorsTest():By spPlayers to get colors using by players
* GetPlayerDirhamsTest():By spPlayers to get residual dirhams of each palyer
* GetPlayerRugsTest():By spPlayers to get residual rugs of each palyer
* GetPlayerInGameTest(): By spPlayers to get gamestate(whether the player is out or not) of each palyer

#### 5.Class Position:
* InitialPositionTest():Test when create a new object , where this object use set the '' and 'y' value correctly
* GetPositionValueTest():Test where the object can return the x and y value correctly

#### 6.Class Rug:
* RugStringTest(): Checked by Rug String passed in by the system
* IsOnBoardTest(): Check if rug is on a 7*7 board
