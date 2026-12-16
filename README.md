# Assignment 1: Petri Lab — Grow Your First Colony

## 1. What the program does
This Java application simulates the life cycle of a microbe colony inside a petri dish over discrete time ticks. Microbes consume food to increase energy, metabolize energy based on their size, live, divide when energy reaches 80 or above, and die when their energy drops to 0. The `PetriDish` manages microbes inside a fixed-capacity array, tracking the simulation progress, feeding the colony, moving time forward, removing dead microbes, and outputting statistics such as count, alive microbe ratio, and average energy. The simulation runs through multiple time ticks in `Main` to demonstrate survival, reproduction, and starvation dynamics, while `PetriTests` validates rule boundaries and edge cases.

## 2. How to compile and run
The project uses Java 17 and is organized with source files directly inside the `src/` directory (no package declarations).

### To compile the project:
```bash
javac -d out src/*.java