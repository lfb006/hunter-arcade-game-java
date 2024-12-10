# Team 4 - Skeet Shooter Javafx Game:
We are building a Javafx game that replicates the skeet shooter game played in real
life with a little twist as we will add other animals to shoot with various
healths and speeds that will also all be worth a different amount of points. The
goal of this game is to get the highest score that you can throughout the various
rounds.

### Team Members:

- Andrew Tandler: Project Manager

- Jameson McParland: Scrum Master

- Luis Barrios: Developer

- Alex Searle: Developer

### Project Description:
Our Project is a JavaFX game that is a skeet shooter game. When loading the game the user
will be prompted with a title screen and a play button. Once the user clicks the play button
they will be taken to the game screen where they will be able to shoot the skeets. The
skeets will be flying across the screen and the user will have to click on the skeet to
shoot it. The user will have a limited amount of ammo and will have to reload after they
run out. The user will have a score that will be displayed on the screen and will increase
as they shoot the skeets. On top of skeets, there will be other animals that will be flying
across the screen including birds, and deer. The user will have to shoot these animals in
order to earn a higher score. Once all skeets have been fired the game will end prompting an
ending screen with the user's score and a play again button. The user will be able to click
the play again button to play the game again.

### Package Structure:
src/  
└── main/  
└── java/  
└── org/  
└── skeet/  
├── controllers/  
├── EndController.java  # controls the end scene  
├── GameController.java # controls the Game scene  
├── MenuController.java # controls the menu scene  
├── models/          # Contains all entity classes  
├── Deer.java           # Represents a deer entity  
├── Eagle.java          # Represents an eagle entity  
├── RedSkeet.java       # Represents a red skeet entity  
├── YellowSkeet.java    # Represents a yellow skeet entity  
├── Entity.java            # Base class for all entities  
├── EntityType.java        # Enum defining different entity types (e.g., DEER, EAGLE)  
├── BlueSkeet.java  # dictates the blue skeet  
├── RedSkeet.java  # dictates the red skeet  
├── Player.java  # controls the player in the game  
├── Gun.java  # manages the guns in the game  
└── GameManager  # manages the game that the user plays  
├── GameView.java # controls the view of the Game  
└── Main.java              # Main application or game entry point  
└── test/  
└── java/  
└── org/  
└── skeet/  
└── GameManagerTest # Unit tests for the GameManager class  
└── models/  
├── BlueSkeetTest.java      # Unit tests for the Deer entity  
├── DeerTest.java      # Unit tests for the Deer entity  
├── EagleTest.java     # Unit tests for the Eagle entity  
├── RedSkeetTest.java  # Unit tests for the RedSkeet entity  
└── YellowSkeetTest.java # Unit tests for the YellowSkeet entity  
└── GameManagerTest.java # Unit tests for the GameManager class  

###### 

### 3rd Party libraries used
JavaFX, Scenebuilder, JUnit, gradle

### URL to video presentation:(The url should point to a video placed on Google Drive or Bucknell's media Space)
###### TODO
