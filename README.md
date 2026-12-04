# PayNest Merchant Order Desk and Catalogue Engine
## Project Description
PayNest is a Java console application designed to demonstrate customer, product, order and payment management.

The application allows merchants to create customer orders, calculate totals accurately, print receipts and process simulated payments using different payment methods.

The project combines object-oriented programming, interfaces, polymorphism, validation and automated testing.

PayNest also incorporates a configurable payment routing engine that automatically selects suitable payment providers based on transaction amounts, bank support and provider availability. 
The application evaluates transaction risk and records routing decisions for auditability and traceability.

## Technologies Used
- Java 21
- Apache Maven
- JUnit 5
- BigDecimal for monetary calculations
- IntelliJ IDEA

## Project Structure
The application is organised into nine packages, each with clearly defined responsibilities.

### Domain —
com.paynestsystem.domain
- Customer — stores customer details.
- Product — represents products and prices.
- OrderItem — stores a purchased product and quantity.
- Order — manages order items and calculates totals.
- Transaction — represents a payment transaction containing an amount, bank identifier and timestamp.

### Service —
com.paynestsystem.service
- OrderService — creates orders, coordinates receipt printing and manages checkout. 
- ReceiptPrinter — displays formatted order receipts.

### Payment —
com.paynestsystem.payment
- PaymentMethod — interface defining common payment operations.
- CardPayment — simulates card payments.
- EftPayment — simulates electronic funds transfer payments.
- WalletPayment — simulates wallet payments using an available balance. Payments are declined when the amount exceeds the balance, while successful payments deduct the amount from the wallet.
- PaymentProcessor — processes payments through the selected payment method.

### Application —
com.paynestsystem.app
- PayNestApplication — demonstrates the ordering and checkout process.
- RoutingDemo — demonstrates intelligent payment routing, fallback behaviour, risk assessment and audit logging.

### Configuration —
com.paynestsystem.config
- RoutingConfig — stores configurable monetary thresholds,
  supported banks and provider preferences.

### Providers —
com.paynestsystem.providers
- PaymentProvider — defines common provider operations.
- BasePaymentProvider — implements shared provider behaviour.
- ProviderA — simulates external payment processor A.
- ProviderB — simulates external payment processor B.

### Rules —
com.paynestsystem.rules
- RoutingRule — defines the routing rule contract.
- AbstractRoutingRule — provides shared rule functionality.
- BankSupportRule — checks whether a bank is supported.
- AmountRoutingRule — determines amount-based provider preference.
- FallbackRule — determines fallback eligibility.

### Routing —
com.paynestsystem.routing
- RoutingEngine — defines the routing contract.
- DefaultRoutingEngine — coordinates routing decisions.
- RouteDecision — stores routing outcomes and decision reasons.
- DecisionLogger — records routing decisions for audit purposes.

### Risk —
com.paynestsystem.risk
- RiskEvaluator — defines the risk assessment contract.
- BasicRiskEvaluator — evaluates risk using configurable thresholds.
- RiskLevel — defines LOW, MEDIUM and HIGH risk classifications.

### Key Features
Order Management
Customers can have orders containing multiple products. Each item’s subtotal is calculated using its price and quantity, and the subtotals are added to determine the order total.

### Payment Architecture Diagram

```mermaid
classDiagram
class PaymentMethod {
<<interface>>
+processPayment(amount)
+getPaymentType()
}

class CardPayment
class EftPayment
class WalletPayment
class PaymentProcessor

PaymentMethod <|.. CardPayment
PaymentMethod <|.. EftPayment
PaymentMethod <|.. WalletPayment
PaymentProcessor --> PaymentMethod : uses
```

## Multiple Payment Methods
PayNest supports three simulated payment methods:

- Card
  Card Transaction Limit
  Card payments have a transaction limit of R10,000. Payments exceeding this limit are declined and return false.
- EFT
  EFT payments do not have this simulated transaction limit.
- Wallet
### Wallet Balance Protection
Wallet payments are declined when the available balance is insufficient. Declined payments do not deduct funds or change the wallet balance.
Successful payments deduct the transaction amount from the available balance.

All three implement the PaymentMethod interface.

### Wallet Balance Validation
Unlike Card and EFT payments, Wallet payments have an additional business rule.

- Each wallet has an available balance.
- Payments exceeding the available balance are declined and return false.
- Successful payments deduct the amount from the wallet balance.
- Wallet balances cannot be negative.
- A wallet with a zero balance is valid but cannot process a positive payment.
- This demonstrates how different payment methods can implement their own business rules while sharing the same PaymentMethod interface.

The PaymentProcessor accepts any implementation of this interface, demonstrating polymorphism without requiring separate checkout logic for each payment type.

## Checkout Integration
The checkout process retrieves the total from the existing Order class and passes it to the payment processor.

The application then displays whether payment processing succeeded or failed.

## Validation
The application validates customer, product and order information, including positive IDs, nonblank required fields and valid quantities.
### Shared Payment Validation:
Payment amount validation is centralised in the PaymentMethod interface through the ```validateAmount()``` default method.

This allows Card, EFT, Wallet and PaymentProcessor to reuse the same validation logic instead of repeating it in multiple classes. The method rejects null, zero and negative payment amounts.

Individual payment methods can still apply additional rules, such as the wallet’s insufficient-balance check.

Payment processing rejects null payment methods and amounts that are zero or negative.

## Monetary Accuracy
BigDecimal is used for order and payment calculations to avoid floating-point precision problems.

Receipts use South African Rand currency formatting.

## Design Decisions
Encapsulation: Domain fields are private, and the order’s item collection is exposed as an unmodifiable list.

Separation of responsibilities: Domain classes handle order data and calculations, service classes coordinate operations, and payment classes implement payment behaviour.

Polymorphism: Different payment methods can be processed through the same PaymentMethod interface.

Extensibility: Additional payment methods can be introduced by implementing PaymentMethod, without rewriting the existing order calculations.

## Why Use Interfaces Instead of a Single Mega-Method?
Using the PaymentMethod interface allows PayNest to support different payment methods without putting all the payment logic into one large method filled with if/else or switch statements.
Each payment class is responsible for its own behaviour, while PaymentProcessor works with them through a common interface. This makes the code easier to understand, test and maintain.
It also allows new payment methods to be added without changing the existing payment processor, making the application more flexible as it grows.

### How to Build and Test
Ensure Java 21 and Apache Maven are installed.

From the project root, run:

```bash
mvn clean test
```
*This command compiles the project and runs the JUnit tests when Maven dependencies are available.*

Test verification:
- The project was successfully built and tested using Apache Maven. All 47 automated tests passed with 0 failures, 0 errors and 0 skipped tests.
- The Maven build completed successfully.

### How to Run
From the project root:

```bash
mvn compile
java -cp target/classes com.paynestsystem.app.PayNestApplication
```
*Alternatively, open PayNestApplication.java in IntelliJ IDEA and run its main() method.*

The sample application creates an order and processes payment using the selected payment method.

## Example Output

The following is an example of the application output:
```text
======== PAYNEST RECEIPT ========
Order #: 1001
Customer: Nolwazi
Email: nolwazi.mrobongwane@umuzi.org
--------------------------------------
Laptop x 1 = R12 000,00
Mouse x 2 = R500,00
--------------------------------------
Total: R12 500,00
===================================
Processing EFT Payment for R12500.00
Payment successful via EFT Payment
Amount: R12500.00
Order #1001 has been processed successfully.
```

*Currency spacing and separators depend on the Java formatting configuration.*

## Demonstrating the Payment Methods
To demonstrate the application’s payment functionality:

- Open PayNestApplication.java in IntelliJ IDEA.
- Run the main() method to create a sample customer order and display its receipt.
- Locate the payment method selected in the checkout code.
- Select CardPayment and run the application. Confirm that the card payment is declined because the order total exceeds the R10 000 card transaction limit.
- Change the selected payment method to EftPayment and run the application again and confirm that the payment is processed successfully.
- Repeat the demonstration using WalletPayment.
- Verify that each payment method processes the same order total and displays the appropriate payment confirmation.
- The demonstration shows how different payment implementations can be used through the same interface without changing the existing order calculation logic.

*All payment methods are simulated; no real transactions take place.*

## Automated Testing
The project contains tests covering:

- Order item and grand total calculations
- Empty orders
- Invalid quantities and null references
- Decimal prices and large quantities
- Receipt content and currency formatting
- Card, EFT and Wallet payment processing
- Invalid payment methods and payment amounts
- OrderService checkout integration
- Insufficient wallet balance returning false during payment processing.
- Unsuccessful order checkout when the wallet cannot cover order total.
- Card payments exceeding the R10,000 transaction limit are declined.
- Declined wallet payments leave the wallet balance unchanged.

*Latest IntelliJ test result: 47 tests passed, 0 failed, 0 errors and 0 skiped. BUILD SUCCESS*

## Capstone 4 — Smart Rails Selection and Transaction Risk

### Overview

Capstone 4 extends PayNest with automated payment provider selection, configurable routing policies, transaction risk evaluation and explainable audit records.

Rather than manually selecting an external payment processor, PayNest evaluates each transaction and determines the appropriate provider based on defined business rules.

### Configurable Business Policies

RoutingConfig centralises business policies, allowing thresholds, provider preferences and supported banks to be changed without modifying the core monetary calculations.

| Bank | Provider A | Provider B |
|---|---|---|
| Capitec | Supported | Supported |
| FNB | Supported | Not supported |
| ABSA | Not supported | Supported |
| Standard Bank | Supported | Supported |

The provider configurations are fictional and intended for demonstration purposes.

### Amount-Based Routing

| Transaction Amount | Preferred Provider |
|---|---|
| R1,000 or less | Provider A |
| Above R1,000 | Provider B |

Provider preferences are configurable and remain subject to bank support and provider availability.

### Routing Rule Priority

Lower priority numbers are evaluated first.

| Priority | Rule | Responsibility |
|---|---|---|
| 10 | BankSupportRule | Establishes bank eligibility. |
| 20 | AmountRoutingRule | Determines the preferred provider. |
| 30 | FallbackRule | Considers an alternative provider when the preferred provider does not qualify. |

The rules are sorted by priority, with alphabetical rule names used as a secondary ordering criterion.

### Conflict Resolution and Fallback

- Bank eligibility is checked before amount-based provider selection under the configured rule order.
- The amount policy determines the preferred provider.
- A selected provider must support the bank and be available.
- If the preferred provider cannot qualify, eligible alternatives are considered according to the configured provider priority list.
- An unsupported bank returns no selected provider and fallbackUsed is false.
- If fallback is attempted but no eligible provider is available, no provider is selected and fallbackUsed is true.

This ensures routing decisions are deterministic and are not based on an arbitrary provider list order.

### Transaction Risk Evaluation

BasicRiskEvaluator assigns a risk classification using configurable monetary thresholds.

| Transaction Amount | Risk Level |
|---|---|
| Below R5,000 | LOW |
| R5,000 to below R20,000 | MEDIUM |
| R20,000 and above | HIGH |

Risk is evaluated independently of routing eligibility. These thresholds represent a simplified simulation policy and are not actual banking fraud criteria.

### Auditability and Decision Traces

RouteDecision records the selected provider, decision reason, applied rules and fallback status.

DecisionLogger displays these details alongside the transaction amount, bank and timestamp.

Example 1 — Normal routing:
- Transaction: R500.00, Capitec
- Selected provider: Provider A
- Applied rules: BankSupportRule, AmountRoutingRule
- Fallback used: false
- Risk level: LOW
- Reason: The amount policy prefers Provider A, the bank is supported and the provider is available.

Example 2 — Fallback routing:
- Transaction: R500.00, Capitec
- Provider A availability: false
- Selected provider: Provider B
- Applied rules: BankSupportRule, AmountRoutingRule, FallbackRule
- Fallback used: true
- Risk level: LOW
- Reason: The preferred provider is unavailable and Provider B qualifies as an alternative.

### Demonstrating Smart Payment Routing

Run the following commands from the project root:

```bash
mvn compile
java -cp target/classes com.paynestsystem.app.RoutingDemo
```

Alternatively, open RoutingDemo.java in IntelliJ IDEA and run its main() method.

| Scenario | Selected Provider | Risk Level | Fallback |
|---|---|---|---|
| R500, Capitec | Provider A | LOW | No |
| R500, Unknown Bank | None | LOW | No |
| R500, Provider A unavailable | Provider B | LOW | Yes |
| R25,000, Capitec | Provider B | HIGH | No |

### Capstone 4 Automated Testing

The additional tests verify:

- Low and high amount routing.
- Routing threshold boundary values.
- Unsupported bank rejection.
- Fallback when the preferred provider is unavailable.
- Fallback when the preferred provider does not support the bank.
- Graceful handling when both providers are unavailable.
- LOW, MEDIUM and HIGH risk classifications.
- Risk threshold boundary values.
- Provider availability and simulated payment processing.
- Transaction validation.

### Extensibility and Maintainability

The PaymentProvider interface allows additional providers to be introduced through a common contract. A future Provider C can extend BasePaymentProvider and reuse its shared processing behaviour.

Its supported banks and routing preferences can be configured through RoutingConfig, and the provider can be registered with the routing engine without changing the existing provider implementations.

Adding new types of routing rules may require extending the routing engine's rule handling.

Shared behaviour, configurable policies and separate routing and risk responsibilities improve maintainability and reduce code duplication.

All payment providers and risk policies are simulated. No real financial transactions are performed.

## Future Improvements
Potential enhancements include persistent order storage, inventory management, real payment gateway integrations, transaction references and more detailed payment status tracking.

Note: All payment methods are simulated. No real financial transactions are performed.
