# Campus Service and Resource Management System

A Java console application for managing campus service requests: room bookings, equipment loans and technical support. Each request follows a status workflow with validation and approval rules.

**Author:** Deaconu Mihai Alexandru

## Technologies and concepts

- Java (standard library only: `Scanner`, `ArrayList`)
- Abstract classes and inheritance
- Interfaces
- Method overriding and overloading
- Runtime polymorphism
- Non-static inner class
- Input validation and exception handling (`try-catch`)

## Class diagram

![Class diagram](CSRMS_class_diagram.png)

## How to compile and run

The source files are in the package `pp`, so the commands must be run from the folder that contains the `pp` folder.

Compile all the classes:

```
javac pp/*.java
```

Run the program:

```
java pp.Main
```

It can also be run from an IDE (for example Eclipse) by running `Main.java`.

## Main features

1. Create and add a new request (Room Booking, Equipment Loan or Technical Support)
2. Display all the requests
3. Display a request by ID
4. Search requests by requester name, request type, priority or status
5. Change the status of a request using a set of transition rules
6. Cancel a request (it only changes the status, the request is not deleted)
7. Display a summary with the total number of requests, the number in each status and the number of each type
0. Exit the application

## Input formats

| Field | Format |
|---|---|
| Date | `dd/mm/yyyy` |
| Time | `hh:mm` (24-hour format) |
| Priority | `LOW` / `MEDIUM` / `HIGH` |
| Urgency | `LOW` / `MEDIUM` / `HIGH` / `CRITICAL` |
| Duration (minutes) and loan days | greater than 0 |

Priorities and urgencies must be written in capital letters.

## Design decisions

### Status transitions

```
SUBMITTED    -> UNDER_REVIEW
UNDER_REVIEW -> APPROVED / REJECTED
APPROVED     -> COMPLETED
UNDER_REVIEW -> COMPLETED   (only for Technical Support)
```

Technical Support is not `Approvable`, so it cannot go to `APPROVED`. Every other status change is rejected with a message.

### Cancellation rule

A request can be cancelled only if its status is `SUBMITTED` or `UNDER_REVIEW`. After a decision has been made (`APPROVED` / `REJECTED`) or the request is `COMPLETED`, it is final. The status becomes `CANCELLED` and the request still appears in searches and in the summary.

### Approval rules

- **Room Booking:** can be approved only if the status is `UNDER_REVIEW` and the duration is at most 300 minutes (5 hours), a bit more than half of a working day.
- **Equipment Loan:** can be approved only if the status is `UNDER_REVIEW` and the loan is at most 21 days, the number of working days in a month.

The rules are implemented in the `canBeApproved()` method of each class.

### Room conflict

A new room booking is rejected if another booking has the same room, the same date and an overlapping time interval (one starts before the other ends). Bookings with status `REJECTED` or `CANCELLED` do not block the room.

### Why Approvable is an interface

Only Room Booking and Equipment Loan need approval, Technical Support does not. If the method was in the superclass, every request type would have it. With an interface, only the classes that need approval implement it, and each one has its own rule.

### Overriding and overloading

- **Overriding:** `getRequestType()`, `calculateEstimatedHours()` and `toString()` are implemented in every subclass with the same signature. The method is chosen at runtime by the real object, even if the reference is `ServiceRequest`.
- **Overloading:** `search(String name)` and `search(int id)` have the same name but different parameters. The method is chosen at compile time by the type of the argument.

### Inner class

`RequestValidator` is a non-static inner class of `RequestManager`. It uses the `requests` list of the manager directly to check that IDs are unique and that a room booking does not conflict with another booking.

## Known limitations

- Dates like `00/00/0000` are accepted, because only the format is checked.
- Room bookings that go past midnight are not checked.
- IDs can have gaps, because the ID is generated before the room booking is checked for conflicts.
