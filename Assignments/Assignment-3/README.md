# Assignment 3: Git Fundamentals and Collaboration

Local Git repository (`StudentRecordApp/`) demonstrating repository initialization, `.gitignore` configuration, feature branching, merge conflict creation and resolution, and remote repository synchronization.

---

## 📁 Project Structure

- `StudentRecordApp/` — Main Git repository
- `StudentRecordApp/.gitignore` — Ignores unnecessary Java and IDE-generated files
- `StudentRecordApp/README.md` — Project documentation
- `origin` — Configured remote repository

---

## 🔀 Workflow Executed

### 1. Initialize Repository and Initial Commit

Initialized the Git repository with the `main` branch and created the initial project setup.

```bash
git init -b main
git add .
git commit -m "Initial Project Setup"
```

### 2. Feature Branch and Implementation

Created a separate feature branch to implement an additional student attribute.

- Created the `feature-add-age` branch.
- Added the Student Age feature.
- Committed the changes.

```bash
git switch -c feature-add-age
git add .
git commit -m "Added Student age feature"
```

### 3. Deliberate Merge Conflict and Resolution

Created two branches from the project history:

- `branchA`
- `branchB`

Both branches independently modified the `README.md` file, resulting in a merge conflict.

The Git merge operation reported:

```text
CONFLICT (content): Merge conflict in README.md
Automatic merge failed; fix conflicts and then commit the result.
```

**Conflict Resolution:**

- Opened the conflicting `README.md` file.
- Reviewed the changes made in both branches.
- Combined the required updates.
- Removed Git conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`).
- Staged and committed the resolved file.

```bash
git add README.md
git commit -m "Resolved merge conflict"
```

### 4. Remote Repository Operations

Configured the remote repository using the name `origin`.

Demonstrated remote synchronization using Git push and pull operations.

```bash
git remote -v
git push -u origin main
git pull origin main
```

---

## 📜 Verified Commit History

The following history was captured using:

```bash
git log --oneline --graph --all
```

```text
*   20a0d53 (HEAD -> main, origin/main) Resolved merge conflict
|\
| * bda6c45 (branchB) Updated README in branchB
* | 856e824 (branchA) Updates README in branchA
|/
* cdbb339 (feature-add-age) Added Student age feature
* 64e0cba Initial Project Setup
```

---

## 🎯 Learning Outcomes

1. Understood Git repository initialization and version control.
2. Learned how to create and manage feature branches.
3. Practiced committing changes with meaningful commit messages.
4. Understood how merge conflicts occur when multiple branches modify the same file.
5. Learned how to manually resolve merge conflicts.
6. Practiced remote repository operations using Git push and pull.

---

## Conclusion

Successfully practiced Git fundamentals, branching, merging, conflict resolution, and remote repository synchronization through a Student Record Application project.