TRIPSYNC - JAVA CONSOLE APPLICATION
===================================

Exactly five top-level Java classes:
1. TripSync.java          - Main class and shared in-memory booking data
2. CreateBooking.java     - Create operation
3. ReadViewBooking.java   - Read / View operations
4. UpdateBooking.java     - Update operation
5. DeleteBooking.java     - Delete label implemented as booking cancellation

The Booking model is a nested static class inside TripSync.java, so the
project contains exactly five top-level Java classes/files.

REQUIREMENTS
------------
- JDK 17 or later (the menu uses modern switch syntax).
- No external libraries required.

RUN
---
Open a terminal in this folder and run:

    javac *.java
    java TripSync

NOTES
-----
- Booking data is stored in an ArrayList in memory.
- Data is lost when the application exits.
- Since the stated TripSync requirement is "Cancel eligible bookings",
  DeleteBooking performs a soft delete by changing CONFIRMED to CANCELLED.
  The booking record remains available in View All Bookings.
- Cancellation is allowed only for CONFIRMED bookings whose travel date
  is today or in the future.
