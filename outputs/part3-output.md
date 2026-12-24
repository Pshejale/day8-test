
## Part 3: Movie ticket booking

### Q1. Why does Customer have no setter for phone?

The phone number is used to identify a customer.
Changing it after booking could cause problems when
finding tickets, comparing customers or retrieving
customer records.

### Q2. Why does ticketsFor count 2 tickets for Asha?
What would happen if we used ==?

The equals() method compares phone numbers rather
than object references. Both Asha objects have the
same phone number, so both tickets are counted.

If we used ==, the result would be 0 because the
Customer object passed to ticketsFor is a newly
created object with a different reference.

### Q3. Why should equals() and hashCode() be overridden together?

Equal objects must have the same hash code.
Collections such as HashSet and HashMap use hash
codes to locate objects. Without overriding hashCode(),
equal customers might be treated as different entries.

### Q4. Why is Ticket abstract?

Ticket represents a general ticket without a specific
type or price. Creating a Ticket directly would not
define whether it is Regular, Premium or Recliner.
Subclasses provide the specific type and price.

### Q5. Why is SeatAlreadyBookedException checked
but InvalidSeatException unchecked?

SeatAlreadyBookedException is checked because a seat
being occupied is an expected booking failure that
the caller should handle.

InvalidSeatException is unchecked because an invalid
seat number can indicate an invalid argument or a
programming error.

I would keep both as they are for this application.
In a user-facing application, invalid seat input
could also be treated as a recoverable error.

### Q6. What happens if the regular ticket price
increases to Rs 180?

Only the RegularTicket class needs to be changed.

StudentTicket uses super.price() and applies a 20%
discount, so its price automatically becomes:

180 - (180 * 20 / 100) = Rs 144.0

No changes are required in StudentTicket.
