\# Arkanoid Game - Object-Oriented Programming Project



\## Author

Group 16 - Class INT2204 1

1\. Lê Hải Anh - 24022607

2\. Tạ Quang Đông - 24022627

3\. Nguyễn Minh Huy - 24020163

4\. Trần Thế Anh - 24020028



\*\*Instructor\*\*: Kiều Văn Tuyên  

\*\*Semester\*\*: HKII - Năm học 2025-2026



---



\## Description

This is a classic Arkanoid game developed in Java as a final project for Object-Oriented Programming course. The project demonstrates the implementation of OOP principles and design patterns.



\*\*Key features:\*\*

1\. The game is developed using Java 25+ with JavaFX for GUI.

2\. Implements core OOP principles: Encapsulation, Inheritance, Polymorphism, and Abstraction.

3\. Applies multiple design patterns: Singleton, Factory Method, Strategy, Observer, and State.

4\. Features multithreading for smooth gameplay and responsive UI.

5\. Includes sound effects, animations, and power-up systems.

6\. Supports save/load game functionality and leaderboard system.



\*\*Game mechanics:\*\*

\- Control a paddle to bounce a ball and destroy bricks

\- Collect power-ups for special abilities

\- Progress through multiple levels with increasing difficulty

\- Score points and compete on the leaderboard



---



\## UML Diagram



\### Class Diagram

!\[Class Diagram](docs/uml/class-diagram.png)



\_Có thể sử dụng IntelliJ để generate ra Class Diagrams: https://www.youtube.com/watch?v=yCkTqNxZkbY\_



\*Complete UML diagrams are available in the `docs/uml/` folder\*



---



\## Design Patterns Implementation



\_Có dùng hay không và dùng ở đâu\_



\### 1. Singleton Pattern

\*\*Used in:\*\* `GameManager`, `AudioManager`, `ResourceLoader`



\*\*Purpose:\*\* Ensure only one instance exists throughout the application.



---



\## Multithreading Implementation

\_Có dùng hay không và dùng như thế nào\_



The game uses multiple threads to ensure smooth performance:



1\. \*\*Game Loop Thread\*\*: Updates game logic at 60 FPS

2\. \*\*Rendering Thread\*\*: Handles graphics rendering (EDT for JavaFX Application Thread)

3\. \*\*Audio Thread Pool\*\*: Plays sound effects asynchronously

4\. \*\*I/O Thread\*\*: Handles save/load operations without blocking UI



---



\## Installation



1\. Clone the project from the repository.

2\. Open the project in the IDE.

3\. Run the project.



\## Usage



\### Controls

Use the mouse to play the game

\### How to Play

1\. \*\*Start the game\*\*: Click "New Game" from the main menu.

2\. \*\*Control the paddle\*\*: Use the mouse to move left and right.

3\. \*\*Launch the ball\*\*: Use the mouse to launch the ball from the paddle.

4\. \*\*Destroy bricks\*\*: Bounce the ball to hit and destroy bricks.

5\. \*\*Collect power-ups\*\*: Catch falling power-ups for special abilities.

6\. \*\*Avoid losing the ball\*\*: Keep the ball from falling below the paddle.

7\. \*\*Complete the level\*\*: Destroy all destructible bricks to advance.



\### Power-ups

| Icon | Name | Effect |

|------|------|--------|

| 🟦 | Expand Paddle | Increases paddle width for 10 seconds |

| 🟥 | Shrink Paddle | Decreases paddle width for 10 seconds |

| ⚡ | Fast Ball | Increases ball speed by 30% |

| 🐌 | Slow Ball | Decreases ball speed by 30% |

| 🎯 | Multi Ball | Spawns 2 additional balls |

| 🔫 | Gun | Shoot bullets to destroy bricks for 15 seconds |

| 🛡️ | Shield | Increase 1 shield point |



\### Scoring System

\- Normal Brick: 100 points

\- Strong Brick: 300 points

\- Explosive Brick: 500 points + nearby bricks

\- Power-up Collection: 50 points

---



\## Demo



\### Screenshots



\*\*Main Menu\*\*  

!\[Main Menu](docs/screenshots/menu.png)



\*\*Gameplay\*\*  

!\[Gameplay](docs/screenshots/gameplay.png)



\*\*Power-ups in Action\*\*  

!\[Power-ups](docs/screenshots/powerups.png)



\*\*Leaderboard\*\*  

!\[Leaderboard](docs/screenshots/leaderboard.png)



\### Video Demo

\[!\[Video Demo](docs/screenshots/video-thumbnail.png)](docs/demo/gameplay.mp4)



\*Full gameplay video is available in `docs/demo/gameplay.mp4`\*



---



\## Future Improvements



\### Planned Features

1\. \*\*Additional game modes\*\*

&nbsp;  - Time attack mode

&nbsp;  - Survival mode with endless levels

&nbsp;  - Co-op multiplayer mode



2\. \*\*Enhanced gameplay\*\*

&nbsp;  - Boss battles at end of worlds

&nbsp;  - More power-up varieties (freeze time, shield wall, etc.)

&nbsp;  - Achievements system



3\. \*\*Technical improvements\*\*

&nbsp;  - Migrate to LibGDX or JavaFX for better graphics

&nbsp;  - Add particle effects and advanced animations

&nbsp;  - Implement AI opponent mode

&nbsp;  - Add online leaderboard with database backend



---



\## Technologies Used



| Technology | Version | Purpose |

|------------|---------|---------|

| Java | 17.0.16 | Core language |

| JavaFX | 21.0.6 | GUI framework |

---



\## License



This project is developed for educational purposes only.



\*\*Academic Integrity:\*\* This code is provided as a reference. Please follow your institution's academic integrity policies.



---



\## Notes



\- The game was developed as part of the Object-Oriented Programming with Java course curriculum.

\- All code is written by group members with guidance from the instructor.

\- Some assets (images, sounds) may be used for educational purposes under fair use.

\- The project demonstrates practical application of OOP concepts and design patterns.



---



\*Last updated: \[11/11/2025]\*

