# Team Workflow

**Course:** CP353004 Software Engineering (2/2569)
**Project:** Fizz Buzz in Java, developed with Test-Driven Development (JUnit 5, Maven)

## 1. Team Members

| Name | Student ID | Branch | Responsibility |
|---|---|---|---|
| ปริญญ์นกร อยู่แท้กูล | 673380277-1 | Parinnakorn_2771 | **Fizz**: multiples of 3 |
| ชนิณทร์ ใจช่วง | 673380264-0 | Chanin_2640 | **Buzz**: multiples of 5 |
| จิณณวัตร โพธิ์ศรีทอง | 673380263-2 | Jinnawat_2632 | **FizzBuzz**: multiples of 3 and 5, plus `Main` that prints 1-100 |

## 2. Project Requirements

Print the integers 1-100 with these rules:

1. A multiple of 3 is printed as `Fizz`.
2. A multiple of 5 is printed as `Buzz`.
3. A multiple of both 3 and 5 is printed as `FizzBuzz`.

## 3. Who Writes What

| Member | Production code | Unit test |
|---|---|---|
| Fizz owner | Fizz rule in `FizzBuzz.java` | `shouldReturnFizzForMultiplesOf3` |
| Buzz owner | Buzz rule in `FizzBuzz.java` | `shouldReturnBuzzForMultiplesOf5` |
| FizzBuzz owner | FizzBuzz rule in `FizzBuzz.java`, and `Main.java` | `shouldReturnFizzBuzzForMultiplesOf15` |

## 4. Repository Structure

```
Team-Repository/
├── README.md
├── AboutMyTeam/
│   └── TeamWorkflow.md
└── Project/
    ├── pom.xml
    └── src/
        ├── main/java/
        │   ├── FizzBuzz.java
        │   └── Main.java
        └── test/java/
            └── FizzBuzzTest.java
```

## 5. Branch Strategy

- `main` holds only working code that passes all tests. Nobody commits directly to it.
- Each member has a personal branch named `FirstName_Last4DigitsOfID`.
- Members work only on their own branch, and merge into `main` once their tests pass.
- Source code from every member is combined in the `Project` folder.

```
main        o-----------o-----------o-----------o
             \         / \         / \         /
Member A      o--o--o--o   |       |   |       |
Member B                   o--o--o-o   |       |
Member C                               o--o--o-o
```

## 6. Development Process (TDD)

Every member repeats this cycle for their own rule:

1. **Red:** write a failing JUnit test (`mvn test` fails).
2. **Green:** write the minimum code to make it pass (`mvn test` passes).
3. **Refactor:** clean up the code and re-run all tests.
4. **Commit** with a clear message, e.g. `Add test and code for Fizz rule`.

## 7. Git Workflow

1. The team leader creates the GitHub repository, adds the other members as **Collaborators**, and writes the project description in `README.md`.
2. The leader creates the `AboutMyTeam` and `Project` folders, adds `TeamWorkflow.md`, the Maven `pom.xml` and the starter `FizzBuzz.java` and `FizzBuzzTest.java`, and commits (`Created TeamWorkflow.md`).
3. Each member clones the repository and creates their own branch:
   ```bash
   git clone <team-repo-url>
   cd <repo-name>
   git checkout -b FirstName_1234
   git push -u origin FirstName_1234
   ```
4. Each member creates `About_Author.md` on their own branch, copies in the content of `Startfile.txt` from Activity 3.1, and commits.
5. Each member develops their rule with TDD on their own branch, running `mvn test` inside `Project/`.
6. Before merging, each member brings the latest `main` into their branch:
   ```bash
   git checkout main
   git pull origin main
   git checkout FirstName_1234
   git merge main
   ```
7. After all tests pass, merge into `main` and push:
   ```bash
   git checkout main
   git merge FirstName_1234
   git push origin main
   git push origin FirstName_1234
   ```

## 8. Merge Order

1. **Fizz owner** merges first.
2. **Buzz owner** merges second.
3. **FizzBuzz owner** merges last, because the FizzBuzz rule must be checked before the Fizz and Buzz rules.

The final `convert` method checks the rules in this order: multiple of 15, then multiple of 3, then multiple of 5, then the plain number.

## 9. Conflict Resolution

All three members edit `FizzBuzz.java` and `FizzBuzzTest.java`, so merge conflicts are expected. When one happens:

1. Stop and tell the team in the group chat.
2. Open the conflicted file and find the `<<<<<<<`, `=======` and `>>>>>>>` markers.
3. Resolve it together so that **both** members' code and tests are kept, then delete the markers.
4. Run `mvn test` and make sure every test passes.
5. Run `git add .` and `git commit -m "Resolve merge conflict"`.

## 10. Final Check

After all three members have merged:

```bash
git checkout main
git pull origin main
cd Project
mvn test
mvn -q compile
java -cp target/classes Main
```

All tests must pass, and the program must print 1-100 with the Fizz, Buzz and FizzBuzz rules applied.
