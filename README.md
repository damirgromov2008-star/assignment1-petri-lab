1. This program simulates a small microbial colony inside a Petri dish over time. Each Microbe has a name, species, energy, size, generation, and alive status, and can eat, burn energy through metabolism, divide into a new generation, or die when its energy runs out. PetriDish manages a fixed-capacity array of microbes, advances simulation ticks in a clean order, tracks statistics like average energy and the strongest microbe, and removes dead ones without leaving gaps. Main runs an 8-tick colony scenario with invalid input checks, feeding, division, death, and cleanup, while PetriTests checks normal, boundary, and invalid cases.
   
2. Run these commands from the project root folder in the terminal
   javac -d out src/*.java
   java -cp out PetriTests
   java -cp out Main

3. docs/screenshots/Main screenshots
   docs/screenshots/PetriTests

4. A microbe shouldn't be able to mutate its species after it's born, its energy has to stay tied to actual actions like eating or burning calories so the survival rules actually mean something, and generation is earned through lineage rather than set by hand.
Saving before locks in a clean snapshot of who is actually alive at the start of the tick, keeping the simulation phases strictly separated so newly added daughters don't mess up loop bounds or get processed mid-step even if they can't divide yet.
At first, I wrote a unit test expecting averageEnergy() to be 60.0 instead of 54.0 because I forgot to factor in the +20 energy alpha gained from eating earlier; recalculating (70 + 50 + 50 + 50 + 50) / 5 fixed the test assertion.

5. Claude was used for better understanding of assignment. Only recommendations were accepted and use in order to improve programming skills
   Prompts: 
   1. File Petri Lab: Grow Your First Colony
      "Обьясни пжпжпж то что я должен сделать как это работает"
   2. "Петридиш создать как класс?"
   3. "как закоммитить файлы микроба"
      