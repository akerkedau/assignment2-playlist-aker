# Assignment 2. Playlist

## 1. What the program does

This is the core of a small music app. An `Artist` never changes after it is created. A `Song` belongs to one artist and counts its plays and likes, with at most one like per play. A `Playlist` keeps songs in a fixed order in an array, and the same song object can be in several playlists at once. Invalid input never crashes the program: a missing or impossible value is stored as unknown.

![Class diagram](docs/classes.png)

## 2. How to compile and run

Java 17 or newer is needed. Run these commands in the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Output of `Main`:

![Main output](docs/screenshots/main.png)

All tests pass:

![LabTests output](docs/screenshots/tests.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

An `Artist` cannot be changed: all its fields are final and it has no setters. So it is safe to give the object to other code. An array is different, because anyone who has it can change its cells. If `getSongs()` returned the real array, other code could write `songs[0] = null` and break the playlist without using `add` or `remove`, and `count` would be wrong. A new array protects the playlist: changing the copy changes nothing inside.

**Why is the link between `Playlist` and `Song` an aggregation?**

A playlist holds songs but does not own their life. A song is created outside the playlist and passed to `add`. The same song can be in two playlists at once, and it still exists after it is removed or when the playlist is gone.

**One bug and how it was fixed**

In the first version of the class diagram the relationship lines did not touch the class boxes, so the diamond and the arrow hung in the air. The cause was the default margin that Graphviz adds around every node. Setting `margin=0` for the nodes fixed it, and now both lines connect to the boxes.

## 4. AI use

Tool: AI was used as an assistant for this project to help me understand the concepts of java and clarify the requirements of the assignment. When I had bugs in my code, I sent screenshots and it helped me fix them. It also explained the difficult parts of the code and helped me debug it.
