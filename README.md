# Design Patterns in This Project

This repository contains small, focused Java examples of several classic **Gang of Four** design patterns.
Each pattern lives in its own package under `src/main/java`.

## Overview

- **Adapter** (`Adapter`)
- **Abstract Factory** (`Factory`)
- **Builder** (teaching examples in `Builder`, production-style in `ProductionBuilder`)
- **Prototype with Registry** (`PrototypeRegistry`)
- **Singleton** (`Singleton`)
- **Decorator** (`Decorator`)

Each section below explains:

- The **intent** of the pattern
- The **problem** it solves
- The **key classes in this repo** that play each role
- How the **example flow** works

---

## Adapter Pattern (`Adapter`)

**Intent**  
Convert the interface of a class (third‑party bank APIs) into another interface (`BankingService`) that clients (`PhonePe`) expect, so that you can use existing code without modifying it.

**Problem it solves**

- You control the `PhonePe` code but **do not control** the third‑party bank SDKs (`YesBankApi`, `ICICIBankApi`).
- Their method signatures and data formats do not match what your app expects.
- You want a single, uniform abstraction for your app to talk to any bank.

**Key classes and roles**

- **Client**
  - `Main` – boots the example and wires everything together.
  - `PhonePe` – uses a `BankingService` without caring which bank implementation is used.
- **Target interface**
  - `BankingService` – what `PhonePe` knows about (`addBankAccount`, `pay`, `checkBalance`).
- **Adaptees (existing / third‑party APIs)**
  - `YesBankApi` (in `Adapter.thirdparty`)
  - `ICICIBankApi` (in `Adapter.thirdparty`)
- **Adapters**
  - `YesBankAdapter` – implements `BankingService` and delegates to `YesBankApi`.
  - `ICICIBankAdapter` – implements `BankingService` and delegates to `ICICIBankApi`.
- **Data object**
  - `Bank` – simple data holder used by the client and adapters.

**How the flow works**

1. `Main` creates a `YesBankAdapter` with a `YesBankApi` instance.
2. `Main` passes this adapter into the `PhonePe` constructor.
3. `PhonePe.createBankAccount()` builds a `Bank` object and calls `bankingService.addBankAccount(bank)`.
4. `YesBankAdapter.addBankAccount` converts the `Bank` fields to the parameters expected by `YesBankApi.registerBankAccount(...)` and calls the third‑party API.

This decouples `PhonePe` from specific bank SDKs and lets you swap adapters (e.g., to `ICICIBankAdapter`) without changing client code.

---

## Abstract Factory Pattern (`Factory`)

**Intent**  
Provide an interface (`UIFactory`) for creating families of related objects (buttons and dropdowns) without specifying their concrete classes in client code.

**Problem it solves**

- You want to create platform‑specific UI components (Android vs iOS) that must be used together consistently.
- The client should not need to know or `new` Android/iOS widgets directly.

**Key classes and roles**

- **Abstract factory**
  - `UIFactory` – declares methods `createButton()` and `createDropdown()`.
- **Concrete factories**
  - `AndroidUIFactory` – creates `AndroidButton` and `AndroidDropDown`.
  - `iOSUIFactory` – creates `iOSButton` and `iOSDropDown`.
- **Abstract products**
  - `Button` – exposes `setText()` and `changeSize(int size)`.
  - `DropDown` – exposes `addItem()` and `click()`.
- **Concrete products**
  - `AndroidButton`, `iOSButton` – platform‑specific buttons.
  - `AndroidDropDown`, `iOSDropDown` – platform‑specific dropdowns.
- **Client and configuration**
  - `Flutter` – high‑level framework that chooses the appropriate `UIFactory` based on a platform string.
  - `Client` – obtains a `UIFactory` from `Flutter` and uses it to work with abstract `Button`/`DropDown`.

**How the flow works**

1. `Client` creates a `Flutter` object.
2. It calls `flutter.createUIFactory("Android")` (or `"iOS"`) to get a concrete `UIFactory`.
3. Using that `UIFactory`, it calls `createButton()` (and could create dropdowns) without referencing platform classes directly.
4. `UIFactory` returns appropriate concrete products (`AndroidButton`, etc.), but the client only sees the `Button` interface.

This keeps client code independent of platform details and makes it easy to add more platforms by adding new factories and product implementations.

---

## Builder Pattern – Teaching Example (`Builder`)

The `Builder` package demonstrates **multiple approaches** to constructing a complex `Student` object and highlights why the Builder pattern is useful.

**Problem it illustrates**

- You have many optional/required fields and non‑trivial validation (e.g., `age >= 0`, `0 <= psp <= 100`).
- Telescoping constructors or a large number of overloaded constructors become hard to read and error‑prone.
- You want **type safety**, **readability**, and **validation before object creation is finalized**.

**Key classes and roles**

- **Core model**
  - `Student` – the complex object with many fields and multiple construction approaches:
    - Plain construction and post‑set validation (approach 1 – commented in clients).
    - Telescoping constructors with different parameter sets (approach 2).
    - A `Map<String, Object>` constructor for dynamic input (approach 3).
    - A dedicated **Builder**‑based constructor `Student(StudentBuilder builder)` (approach 4).
- **Builder**
  - `StudentBuilder` – holds all fields with getters/setters, exposes `build()` which calls `new Student(this)`.
- **Clients**
  - `SalesClient`
  - `InstructorClient`
  - `NewStudent`

**How the builder approach works (approach 4)**

1. The client either directly uses `new StudentBuilder()` or calls `Student.getBuilder()` (a static factory returning a `StudentBuilder`).
2. It sets fields via fluent methods on `StudentBuilder`.
3. It calls `build()` which:
   - Performs validation inside the `Student` constructor.
   - Returns a fully‑validated `Student` instance.

This separates **construction logic and validation** from the `Student` usage, and improves clarity compared to many overloaded constructors.

---

## Builder Pattern – Production Style (`ProductionBuilder`)

The `ProductionBuilder` package shows a more idiomatic **inner Builder** implementation, similar to what you’d use in real projects.

**Key classes and roles**

- **Model with inner builder**
  - `Student` – immutable‑style object with many fields.
  - `Student.Builder` – static inner class with:
    - Fields mirroring `Student`.
    - Fluent setters that return `this`.
    - A `build()` method that creates a `Student` from the builder.
- **Client**
  - `Client` – demonstrates fluent usage of the inner builder.

**How the flow works**

1. `Client` calls `Student.getBuilder()` to obtain a `Student.Builder`.
2. It sets the desired properties using fluent setters.
3. It finishes with `.build()` which returns a constructed `Student`.

This style keeps the builder **encapsulated** inside the model class and is a common real‑world way to implement the Builder pattern.

---

## Prototype Pattern with Registry (`PrototypeRegistry`)

**Intent**  
Create new objects by cloning existing **prototype** instances instead of constructing them from scratch, and manage these prototypes in a central **registry**.

**Problem it solves**

- Creating new objects from scratch may be expensive or repetitive.
- You often need objects that are **similar to a “default” object** with small differences.
- You want a convenient way to manage and clone prototypes by key.

**Key classes and roles**

- **Prototypes**
  - `Student` – base prototype with a copy constructor and `clone()` method.
  - `CollegeStudent` – extends `Student`, adds `university` and `gradYear`, implements its own copy constructor and `clone()`.
  - `ProfessionalStudent` – extends `Student`, adds `companyName` and `salary`, also implements a copy constructor and `clone()`.
- **Registry**
  - `Registry<E>` – generic registry that stores prototypes in a `Map<String, E>` and returns them via `get(key)`.
- **Client**
  - `Client` – fills the registry with prototype instances and then clones them as needed.

**How the flow works**

1. `Client.fillRegistry(...)` creates several prototype objects:
   - A generic `Student` prototype for a specific batch.
   - A `CollegeStudent` prototype.
   - A `ProfessionalStudent` prototype.
2. It registers these prototypes in `Registry<Student>` under string keys.
3. When new instances are needed:
   - The client calls `registry.get(key).clone()` to obtain a copy.
   - It tweaks only the fields that differ (e.g., `name`, `companyName`, `gradYear`).

This illustrates the Prototype pattern plus a simple **registry** that centralizes prototype management.

---

## Singleton Pattern (`Singleton`)

**Intent**  
Ensure a class has **only one instance** and provide a global point of access to it.

This package shows several flavors of Singleton:

- **Lazy initialization (non‑thread‑safe)** – `MySingeObjectClass`
- **Lazy and thread‑safe (double‑checked locking)** – `MultiThreadedSingleton1`
- **Eager initialization** – `MultiThreadedSingleton2`

**Key classes and roles**

- `MySingeObjectClass`
  - Holds a private static `instance`.
  - Private constructor prevents external instantiation.
  - Public static `createInstance()` lazily creates and returns the single instance (not synchronized).
- `MultiThreadedSingleton1`
  - Uses a private static field and a static factory `createMultiThreadedSingleton1()`.
  - Applies **double‑checked locking** with `synchronized` to be safe in multithreaded contexts.
- `MultiThreadedSingleton2`
  - Uses **eager initialization**: a static `instance` created when the class is loaded.
- `Main`
  - Demonstrates obtaining the same instance of `MySingeObjectClass` multiple times.

**Trade‑offs highlighted**

- Lazy vs eager initialization (control over when the instance is created).
- Thread‑safety concerns and how double‑checked locking addresses them.
- Encapsulation of the constructor to enforce a single instance.

---

## Decorator Pattern (`Decorator`)

**Intent**  
Attach additional behavior or responsibilities to objects **dynamically**, without changing their class. Decorators wrap a base component and add features (e.g., extra cost and description items for an ice cream).

**Problem it solves**

- You want to build complex objects (an ice cream with multiple toppings) by combining features at runtime.
- You want to avoid a combinatorial explosion of subclasses like `OrangeConeWithVanillaAndChocolateSyrup`, etc.

**Key classes and roles**

- **Component interface**
  - `IceCream` – declares `getCost()` and `getDescription()`.
- **Concrete component**
  - `OrangeCone` – base ice cream container; can be used with or without a wrapped `IceCream`.
- **Decorators (wrappers)**
  - `VanillaScoop` – wraps an `IceCream`, adds cost and description for a vanilla scoop.
  - `ChocolateSyrup` – wraps an `IceCream`, adds cost and description for chocolate syrup.
- **Client**
  - `Main` – composes a complex ice cream by nesting decorators.

**How the flow works**

1. `Main` builds an `IceCream` like:
   - `new ChocolateSyrup(new VanillaScoop(new OrangeCone(new VanillaScoop(new OrangeCone()))))`
2. Each decorator (`VanillaScoop`, `ChocolateSyrup`) holds a reference to a base `IceCream`.
3. Calls to `getCost()` and `getDescription()`:
   - Delegate to the wrapped `IceCream`.
   - Then add their own extra cost or text.

This models how new features can be added dynamically by stacking decorators, while clients still depend only on the `IceCream` interface.

---

## Running the Examples

Each pattern has its own small `main` class to run:

- Adapter: run `Adapter.Main`
- Abstract Factory: run `Factory.Client`
- Builder (teaching): run `Builder.NewStudent`, `Builder.SalesClient`, or `Builder.InstructorClient`
- Builder (production): run `ProductionBuilder.Client`
- Prototype with Registry: run `PrototypeRegistry.Client`
- Singleton: run `Singleton.Main`
- Decorator: run `Decorator.Main`

You can run them directly from your IDE (IntelliJ, etc.). With Maven configured (`pom.xml` is present), you can also run specific examples using your IDE’s Maven run configurations or by setting appropriate main classes in your execution configuration.


