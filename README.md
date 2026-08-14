# Java Super Constructor

A simple Java program demonstrating how the `super()` constructor is used to call a parent class constructor.

## 📌 Topics Covered

* `super()` constructor
* Constructor inheritance
* Parent class constructor
* Child class constructor
* `this` keyword
* Inheritance

## 📂 Project Structure

```text id="wq7b1k"
java-super-constructor/
│
├── SuperConstructor.java
└── README.md
```

## 💻 Program

The `SuperConstructor.java` program demonstrates how a child class can use `super()` to call the constructor of its parent class.

## 🔹 What is `super()`?

`super()` is used inside a child class constructor to call the constructor of its immediate parent class.

### Example

```java id="0v0q5u"
Dog(String name, String breed) {

    super(name);

    this.breed = breed;
}
```

Here, `super(name)` calls the constructor of the `Animal` class.

## 🔗 Constructor Flow

When this object is created:

```java id="t1s9xc"
Dog dog = new Dog("Buddy", "Golden Retriever");
```

The following happens:

```text id="ex8qzv"
Dog constructor
      ↓
super(name)
      ↓
Animal constructor
      ↓
name is initialized
```

## 🔑 Important Points

* `super()` calls the parent constructor.
* It must be the first statement inside the child constructor.
* It is useful when the parent class needs constructor parameters.
* If a child constructor does not explicitly call `super()`, Java attempts to call the parent's no-argument constructor.

## ▶️ How to Run

### Compile

```bash id="x0w7pl"
javac SuperConstructor.java
```

### Run

```bash id="z4r1ko"
java SuperConstructor
```

## 🖥️ Sample Output

```text id="v4v7rj"
Animal Name: Buddy
Animal Name: Buddy
Breed: Golden Retriever
```

## 🎯 Purpose

This project is designed for Java beginners to understand how constructors work with inheritance and how `super()` is used to initialize parent class data.

## 👨‍💻 Author
K.Leelasri

## 📄 License

This project is for educational purposes.
# -java-super-constructor
