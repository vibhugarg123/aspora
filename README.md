# Aspora: Machine Coding Round

## Objective

The purpose of this document is to serve as a comprehensive guide for designing and implementing a machine coding round problem. The goal is to evaluate the candidate's ability to design and implement a robust, modular, and scalable software solution for a real-world problem.

---

## Problem Statement

*Design and implement a **Transaction Management System (TMS)** for a fintech application to handle financial transactions efficiently.*

---

## Functional Requirements

**High Priority (Must-Have)**

1. **Account to account Transfer**
    - Implement the ability to move funds from one account to another.
    - This is the core functionality and should be the first feature to focus on.
    - While building also consider what if tomorrow you get Cash Transfer (deposit and withdrawal) as one of the new types
2. **Validation Rules**
    - **Balance Sufficiency:** Ensure sufficient balance exists for any withdrawal or transfer.
    - **Transaction Limits:** Enforce transaction amount limits based on predefined constraints.
    - These rules ensure system integrity and prevent invalid transactions.
3. **Status Lifecycle**
    - Basic lifecycle management of a transaction
    - Each transaction should have a **status** field with clear transitions: For example (feel free to add more status).
        - `Pending` → `Completed` (successfully processed)
        - `Pending` → `Failed` (validation errors or system issues)
4. **Balance Management**
    - Ensure account balances are updated accurately and prevent race conditions in concurrent transactions.
    - Candidates should prioritize thread-safe mechanisms, e.g., synchronized blocks or locks.

---

**Medium Priority (Good to Have)**

1. **Error Logging**
    - Log invalid transactions with sufficient context (e.g., reason for failure, account IDs, timestamps).
    - Helps with debugging and can be implemented in parallel with validations.

---

### Non-Functional Requirements

1. **[MUST HAVE] Extensibility:**
    - New transaction types and validation rules should be added without modifying existing code extensively.
2. **[MUST HAVE] Maintainability:**
    - Follow clean coding practices, ensuring the code is readable, modular, and well-documented.
3. **[GOOD TO HAVE] Performance:**
    - Optimize for low latency and high throughput, ensuring minimal response times even under heavy loads.
4. **[GOOD TO HAVE] Scalability:**
    - The system should scale seamlessly to handle a high volume of concurrent transactions.

---

## Expectations

Candidates are expected to:

1. **Design a Modular Architecture:**
    - *Propose and implement a well-structured architecture that separates concerns and adheres to OOP principles.*
2. **Implement Core Features:**
    - *Build components that fulfill the functional requirements listed above.*
3. **Ensure Code Quality:**
    - *Write clean, maintainable, and well-documented code.*
4. **Handle Errors Gracefully:**
    - *Implement robust error handling mechanisms to provide meaningful feedback for invalid or failed transactions.*
5. **Adopt Design Patterns:**
    - *Use appropriate design patterns to enhance system flexibility and maintainability.*
6. **Consider Edge Cases:**
    - Account for scenarios such as invalid inputs, concurrency issues, and other exceptional conditions.

---

## **Instructions**

1. Candidates can choose any programming language they are comfortable with.
2. Deliverables include:
    - Source code with clear instructions for setup and execution.
    - A brief document explaining the design and architecture of the solution.
3. Submission must be made within the stipulated deadline.

---

### Approach ( Can be followed )

- Start with **Transaction Types (Transfers)** and ensure end-to-end flow.
- Add **Validation Rules** to enforce system constraints.
- Implement **Status Tracking** to manage transaction states.
- Build basic **Balance Management** with concurrency control.