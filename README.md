# Chess Engine Console

A simple console-based chess engine project. With Testcases (available in resources/screenshots)

## Overview

This repository contains a console application for playing chess and exploring engine behavior.

## Design

Game is designed with a Board as the input , White is represented as Uppercase characters and Black as lowercase characters. Each move is given as an input using "e2 e4" like inputs where e is the horizontal identifier and 2,4 is the vertical position identifier.

## Features

- Console-based chess board display
- Move input in algebraic or coordinate notation
- Basic engine move generation
- Game state tracking (turns, captures, check/checkmate)

## Getting Started

1. Clone the repository
2. Open the project in your IDE or terminal
3. Build the application
4. project built using Spring Boot, add new Spring Boot configuration with main class and run OR use mvn Spring-boot:run to execute
5. provide input as "e2 e4" (ie: "source destination")

## Usage

- Start the application
- Enter moves like `e2 e4` , first is the source second is the destination
- Follow prompts for player turns
- Quit using `quit` or `exit` if supported

## Assumptions

- assumed white is represented as Uppercase letters
- move once made cant be changed
- game mode is always classic , no timer or any other game modes possible

## Limitations

- Pawn promotion is not handled
- En Passant is not calculated thus not applicable
- Castling is not available currently