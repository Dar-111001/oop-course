# Object-Oriented Programming — Java Assignments

Seven assignments from a university OOP course, building from algorithmic fundamentals up to a full generic data-structure library integrated with a domain model.

---

## Assignment 1 — Algorithms & Math
**[`assignment1/assignment_1.java`](assignment1/assignment_1.java)**

- **Gaussian elimination** with partial pivoting — reduces any m×n augmented matrix to row-echelon form in-place
- **Chess threat detection** — determines whether a bishop, rook, or knight threatens a target square

---

## Assignment 2 — OOP Foundations
**[`assignment2/`](assignment2/)**

Designed a `Pokemon` / `Pokedex` system from scratch, practicing core OOP principles:

- Encapsulation with defensive copying in getters/setters
- Multiple constructors including a copy constructor
- Input validation (non-negative stats, null-safe name/type defaults)
- `Pokedex` as a collection that prevents duplicates and protects internal state

---

## Assignment 3 — Inheritance & Polymorphism
**[`assignment3/`](assignment3/)**

Extended the Pokemon model with `SpecialPokemon extends Pokemon`:

- `super(...)` constructor chaining
- `@Override calcAttack()` — multiplies base attack by a special-attack multiplier
- `@Override equals()` and `clone()` with correct deep-copy semantics

---

## Assignment 4 — Comparators & Sorting
**[`assignment4/`](assignment4/)**

Implemented `Comparator<Pokemon>` to enable flexible sorting of the Pokédex:

- `PokemonTypeComparator` — sorts by type alphabetically, delegating to `Type.compareTo()`
- `PokemonCalcAttackComparator` — sorts by computed attack value (`calcAttack()`), handles polymorphic dispatch correctly for `SpecialPokemon`

---

## Assignment 5 — Custom Exceptions
**[`assignment5/`](assignment5/)**

Added checked exception handling to the Pokemon system:

- `PokemonException extends Exception` with two constructors: one for bad name, one for bad numeric parameter
- Integrated into Pokédex operations to enforce valid input at system boundaries

---

## Assignment 6 — Generic Tree
**[`assignment6/MyTree.java`](assignment6/MyTree.java)**

Built a generic `MyTree<T>` from scratch with no library tree dependency:

- Internal `Node<T>` private static nested class (parent pointer + children list)
- Recursive traversal for `get`, `exists`, `size`
- Ancestor/descendant queries: `isSuccessorOf` and `isPredecessorOf` via parent-pointer walk
- Safe `remove` that detaches a subtree and throws on root removal

---

## Assignment 7 — Generic Forest + Serialization
**[`assignment7/`](assignment7/)**

Combined everything into a production-style feature:

- `MyForest<T> implements Serializable` — manages a list of `MyTree<T>` instances
- Deep copy constructor for the entire forest
- `areRelated`, `getTree`, `add(parent, element)` operations spanning multiple trees
- Serialization round-trip: forest state written to and restored from disk (`ObjectOutputStream` / `ObjectInputStream`)
- Full integration with the Pokemon domain model

---

## Skills Demonstrated

| Topic | Covered in |
|---|---|
| Encapsulation & defensive copying | A2–A7 |
| Inheritance & method overriding | A3–A7 |
| Polymorphism (`calcAttack` dispatch) | A3–A5 |
| `Comparator<T>` / sorting | A4 |
| Checked exceptions | A5 |
| Generics (`<T>`) | A6, A7 |
| Recursive data structures | A6, A7 |
| Java Serialization | A7 |
| Algorithm implementation | A1 |
