# Design Notes

## Why ArrayList Instead of Array?

Arrays in Java have a fixed size decided at creation time. For a system like LearnTrack where the number of students, courses, and enrollments is not known in advance, a fixed-size array would require us to either pick an arbitrarily large size (wasteful) or implement manual resizing logic (complex and error-prone).

'ArrayList' grows dynamically as elements are added. It provides clean methods like 'add()', 'remove()', and 'size()' without any manual bookkeeping. Since all three repositories in this project ('StudentRepository', 'CourseRepository', 'EnrollmentRepository') hold an unknown number of objects at runtime, 'ArrayList' is the natural choice.

---

## Where Static Members Are Used and Why

Static members belong to the **class**, not to any instance. They are shared across all objects of that class.

In 'IdGenerator', the counters 'studentIdCounter', 'courseIdCounter', and 'enrollmentIdCounter' are 'static' because there must be exactly one counter per entity type across the entire application — not one counter per 'IdGenerator' instance. If they were instance fields, each call to 'new IdGenerator()' would reset the count. The methods ('getNextStudentId()', etc.) are also 'static' so callers can invoke them directly without creating an object: 'IdGenerator.getNextStudentId()'.

---

## Where Inheritance Is Used and What Was Gained

Both 'Student' and 'Trainer' extend 'Person'.

'Person' holds the common identity fields ('id', 'firstName', 'lastName', 'email') and the base 'getDisplayName()' method. Without inheritance, every time we added a new kind of person (Trainer, Admin, etc.) we would have to copy those four fields and their getters/setters into each class.

By inheriting from 'Person':
- Code duplication is eliminated.
- The 'super(...)' constructor call wires up the shared fields cleanly.
- Each subclass only defines what is *different* about itself ('batch'/'active' for 'Student', 'specialization' for 'Trainer').
- 'getDisplayName()' is **overridden** in each subclass to add role-specific context, demonstrating polymorphism — callers can treat any 'Person' uniformly while each subclass provides its own behaviour.
