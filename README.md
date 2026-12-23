# Assignment 2 · Playlist

## 1. What the program does

The program keeps songs in order and tracks their plays and likes. Each song has one artist, and that artist's details stay fixed. A song can appear in several playlists, so playing it in one updates its play count everywhere. The demo moves and removes songs, prints the total time and finds the most played song.

![UML class diagram showing Playlist, Song and Artist](docs/classes.png)

[Editable draw.io diagram](docs/classes.drawio)

## 2. Compile and run

Use Java 17 or newer. From the repository root, run these commands in order.

```sh
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main output

![Demo showing three plays for Maksat in both playlists](docs/screenshots/Main.png)

### Test results

![All 29 checks passing](docs/screenshots/LabTests.png)

## 3. Design and debugging

**Why can getArtist() return the artist directly?** All three fields in Artist are private and final. The class has no setters, so another piece of code can read the artist without changing it.

**Why copy the array in getSongs()?** If someone set the first slot of the original array to null, the playlist would have a gap while its count stayed the same. A new array protects the order and the slots. It still points to the same songs so their play counts stay shared.

**Why is this aggregation?** The demo creates Maksat before either playlist exists. Day and Night each hold a reference to it. Removing it from Day would leave it available in Night with all its plays and likes.

**What went wrong during testing?** In a test copy, removing the cast in `likeRate()` made one like in two plays give 0.0. Java divided two integers and dropped the fraction before returning the result. Casting likes first with `(double) likes / plays` gives 0.5 and passes the fractional rate check.

## 4. AI use

chatGPT helped me with understand certain functions and generally helped me improve my explanations
it wrote this README.md file, UML diagram was made by me, all Java files were written manually (with indirect help from AI, such as explaining certain parts, but never writing the code for me)
