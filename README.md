# Java coursework

Two small Java programs from my Computer Science studies (PJAIT, 2025–2026).
Plain Java, no dependencies. Requires JDK 17 or newer.

## shipflow — shipment order processing

Models three kinds of shipment orders and prices them.

- `ShipmentOrder` is an abstract class with a `final` **template method**, `processOrder()`:
  validate → base price → additional fee → insurance → business discount. The order of the steps
  is fixed in one place; subclasses only fill in the steps that differ.
- `DomesticCourierShipment`, `PickupPointShipment` and `InternationalShipment` supply their own
  validation rules and fees.
- `SummaryPrintable` is an interface for the one-line summary printed after processing.
- Invalid orders (empty order number, non-positive distance, rule violations of a specific
  shipment type) are rejected before any price is calculated.

```bash
cd shipflow
javac -d out src/*.java
java -cp out Main
```

```
Processed order DOM-100 (Domestic courier) - final price: 227.91 PLN
Order: DOM-100 | Customer: Anna Kowalska | Type: Domestic courier | Last price: 227.91 PLN
```

## thread-benchmark — `Thread` subclass vs `Runnable`

Measures how long it takes from creating a task object to the first instruction of `run()`,
for a class that extends `Thread` and for a `Runnable` passed to a `Thread`.

- 5,000 warm-up iterations first, so the JIT compiler has optimised the code before measuring.
- 50,000 measured iterations of each variant, interleaved; the program prints the two averages
  in nanoseconds.

```bash
cd thread-benchmark
javac -d out src/*.java
java -cp out Main
```

```
Average ExtThread time (ns): 20531.9954
Average RunTask time (ns): 23080.81686
```

The numbers vary from run to run and between machines. On my laptop the two variants are within
roughly 10–15% of each other, which is what you would expect: both end up starting a platform
thread, and that cost dominates.
