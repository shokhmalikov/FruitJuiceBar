# Fresh Juice Bar

Java console application for ordering fresh juice with customisations.

## Product type

Fresh juice.

## Main features

- Choose a juice from the menu: Orange, Mango, Strawberry, Watermelon, Apple.
- Set the quantity for each juice.
- Customise each juice:
  - Size: Small (-$0.50), Medium (+$0.00), Large (+$1.00)
  - Ice: No Ice, Normal Ice (+$0.20), Extra Ice (+$0.40)
  - Sweetness: Low, Normal (+$0.30), High (+$0.50)
- Options inside one category are mutually exclusive (one size, one ice level, one sweetness level per juice).
- After every customisation step the user sees the updated price and subtotal.
- Undo the last customisation.
- Several juices can be added to one order.
- Order summary with the total price.
- Payment imitation: Cash, Card or Online. A receipt is printed after payment.
- Input validation: wrong numbers or menu options are rejected and the user is asked again.

## Design patterns

### Creational: Factory Method

Classes: `JuiceFactory` (abstract) and `OrangeJuiceFactory`, `MangoJuiceFactory`, `StrawberryJuiceFactory`, `WatermelonJuiceFactory`, `AppleJuiceFactory`.

Each factory creates one type of juice through `createJuice()`. The rest of the program gets a `Juice` object and does not need to know the concrete class. To add a new juice we only add a new juice class and a new factory.

### Structural: Decorator

Classes: `JuiceDecorator` (abstract) and `SizeDecorator`, `IceDecorator`, `SweetnessDecorator`.

A decorator wraps a `Juice` and changes its name, description and price. Customisations can be stacked on top of each other at runtime, so we do not need a separate class for every combination (for example "Large Mango with Extra Ice and High Sweetness").

### Behavioural: Command

Classes: `CustomizationCommand` (interface), `AddCustomizationCommand`, `CustomizationHistory`.

Every customisation is a command with `execute()` and `undo()`. `CustomizationHistory` keeps executed commands in a stack, so the last customisation can be undone by restoring the previous juice.

## OOP principles

- **Encapsulation**: fields are `private` / `protected`, access goes through getters and setters with validation (`OrderItem`, `Payment`, `Order`).
- **Inheritance**: concrete juices extend `Juice`, decorators extend `JuiceDecorator`, factories extend `JuiceFactory`.
- **Abstraction**: abstract classes `Juice`, `JuiceFactory`, `JuiceDecorator` and the interface `CustomizationCommand`.
- **Polymorphism**: a `Juice` variable can hold a plain juice or any decorator; `getPrice()` and `getName()` return the right result for the actual object.

## Project structure

```
src/
  Main.java              console UI, entry point
  Juice/                 Juice and concrete juices
  JuiceFactory/          Factory Method
  Decorator/             Decorator classes
  Decorator/Enums/       JuiceSize, IceLevel, SweetnessLevel
  Customization/         Order, OrderItem, Command classes, validation
  Payment/               Payment, PaymentMethod, CheckoutService
  resources/             README, class diagram, git log screenshots
```

## How to run

Open the project in IntelliJ IDEA and run `Main.main()`.

Or from the terminal, in the project folder:

```bash
javac -d out $(find src -name "*.java")
```

```bash
java -cp out Main
```

## Team

| Git username  | Student ID |
|---------------|------------|
| Shakhrizoda22 | 00024582   |
| Hosnya        | 00022611   |
| shokhmalikov  | 00021152   |

## Notes and assumptions

- Only one order is handled at a time. After checkout the user goes back to the main menu and can start a new order.
- All menu choices are entered as numbers.
- Prices are in US dollars.
- Undo removes only the last customisation step (sweetness, if all three steps were done).
- Payment is simulated: it always succeeds, no real payment is made.
