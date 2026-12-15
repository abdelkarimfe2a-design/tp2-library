UC-07 – Register a return

Goal

Record the return of a borrowed copy and close the corresponding loan.

Actors

- Primary actor: Librarian.
- Stakeholders: The member and the library.

Level and scope

User goal; Library System.

Preconditions

The librarian is authenticated.
The copy has an active loan.

Trigger

A member brings back a borrowed copy to the library.

Main success scenario

1. The librarian identifies the returned copy.
2. The system retrieves the corresponding loan.
3. The system closes the loan.
4. The system checks whether the return is late.
5. The system checks whether the copy is reserved.
6. The system marks the copy as available.
7. The system records the return successfully.

Alternative flows

5a. The copy is reserved:

- The system keeps the copy aside.
- The system notifies the member who reserved it.

Exceptions

4a. The return is late:

- The system activates the extension point "late return".
- The use case "Suspend the member" is executed.

Postconditions

Success: The loan is closed and the returned copy is either available or kept aside if reserved.

Minimal guarantee: The loan is not closed without recording the return.

Special requirements

None specified.

Open issues

The exact notification method for the member remains to be defined.