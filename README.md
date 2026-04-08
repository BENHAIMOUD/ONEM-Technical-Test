# ONEM Technical Test: GildedRose Refactoring Kata

This project is a refactored version of the GildedRose Kata implemented in Java.

- Each item type has its own class.
- A factory is used to handle the creation of item instances.
- Polymorphism is used to update items, avoiding long and complex if-else chains.
- Support for **"Conjured"** items has been added.
- All business rules from the GildedRose requirements are fully respected.

---

## Approach

The main goal of this refactoring was to improve **readability**, **maintainability**, and **extensibility** of the original implementation.

### Design choices

- **Polymorphism**  
  Each item type (Normal, Aged Brie, Backstage Pass, Sulfuras, Conjured) is represented by a dedicated class inheriting from a common abstract class (`GildedItem`).  
  This allows each item to encapsulate its own update logic.

- **Factory Pattern**  
  A `GildedItemFactory` is used to create the correct item implementation based on the item name.  
  This keeps the item creation logic centralized and makes the system open for extension but closed for modification.

- **Single Responsibility Principle**  
  Each class has a single responsibility:
  - `GildedRose` orchestrates the daily update.
  - Each `GildedItem` subclass manages its own business rules.
  - Shared logic (quality boundaries, expiration check) is handled in the abstract base class.

- **Extensibility**  
  Adding a new item type only requires:
  1. Creating a new `GildedItem` subclass.
  2. Registering it in the factory.

  No changes are required in the main update loop.

---

## How to run

1. Clone the repository
2. Navigate to the `Java` directory
3. Build and run the tests using Maven or your preferred IDE

---

## Origin

This project is based on the **GildedRose Refactoring Kata** by Emily Bache.  
Original repository: https://github.com/emilybache/GildedRose-Refactoring-Kata
