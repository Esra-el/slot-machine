# Slot Machine Game – Java

This project implements a **slot machine game** in Java. The game simulates a slot machine grid, rotates the columns (reels), and checks for a winning condition. It's designed to demonstrate array manipulation, recursion, and basic game logic in Java.

## Features

- Rotate each column of the slot machine grid by a specified number of steps  
- Check for a winning condition (all `1`s in the middle row)  
- Recursive game simulation to perform multiple spins automatically  
- Prints the result: win ("Jackpot!") or no win after the maximum spins
- 
## How It Works

1. The game grid is represented as a 2D array of integers (`0`s and `1`s).  
2. Each column can be rotated independently by a number of steps.  
3. The program checks the middle row for a winning condition: all values are `1`.  
4. If the win condition is not met, the game recursively rotates the reels up to a maximum number of spins.  
5. The program prints whether the player won the jackpot or not.
