# 23BS5PCJAP Java Programming — 12 solutions

Each numbered `Q*.java` file is an independent, runnable solution to the matching B.M.S. College of Engineering question. The programs use only the Java standard library and compile with JDK 8 or newer.

## Run on Windows

1. Install a JDK and make sure `java` and `javac` work in Command Prompt.
2. Download this repository as a ZIP or clone it, then open Command Prompt in the repository folder.
3. Run `run_windows.cmd 1` through `run_windows.cmd 12`, one question at a time. For example, `run_windows.cmd 4` prints the required Animal/Dog output.

The script changes to its own folder, compiles all source files into `build`, and runs the chosen program. It works even if called from another working directory. Question 8 asks for a name, age, and email. For a valid case, enter `Maya`, `20`, and `maya@example.com` on separate lines. Try age `17` or email `mayaexample.com` to see the two exception types. Question 12 runs for 10 seconds because its enum states each last one second.

## Run on macOS or Linux

```sh
mkdir -p build
javac -d build Q*.java
java -cp build Q04AnimalDog
```

Replace `Q04AnimalDog` with the class named in the corresponding source file.

| Question | Source file | Main idea |
| --- | --- | --- |
| 1 | `Q01VehicleHierarchy.java` | Constructor chaining, overriding, interface references |
| 2 | `Q02Complex.java` | `this`, overloading, argument passing, recursion, `final` |
| 3 | `Q03Employees.java` | Abstract classes, static count, salary polymorphism |
| 4 | `Q04AnimalDog.java` | Field hiding versus method overriding |
| 5 | `Q05Student.java` | Static and instance initialization, overloads |
| 6 | `Q06Overloading.java` | Primitive widening in overload selection |
| 7 | `Q07Constructors.java` | Explicit `super(x)` in a multilevel hierarchy |
| 8 | `Q08Exceptions.java` | Checked/unchecked exceptions and cause chaining |
| 9 | `Q09SharedCounter.java` | `Thread`, `Runnable`, synchronization, `join()` |
| 10 | `Q10ThreadControl.java` | Thread states and safe pause/resume/stop flags |
| 11 | `Q11ProducerConsumer.java` | Single-slot buffer using `wait()`/`notify()` |
| 12 | `Q12TrafficLight.java` | Enum constructors, transitions, signal thread |

Thread priorities are hints to the scheduler, so thread output order may differ between runs. In Question 10, a running thread can appear as `RUNNABLE` or `TIMED_WAITING` depending on when its state is sampled. The final state is `TERMINATED`.
