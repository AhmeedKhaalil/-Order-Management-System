# ShopEase -- Order Management System

## Overview

ShopEase is a Java-based console application for managing an online
store. It demonstrates Object-Oriented Programming (OOP) concepts
through product management, customer orders, and payment processing.

## Features

-   View the available product catalog.
-   Create customer orders.
-   Add products to and remove products from orders.
-   View individual order details and all orders.
-   Process payments using Cash on Delivery, Card, and Wallet.
-   Ship and deliver orders.
-   Cancel orders and handle refunds where supported.

## Technologies

-   Java
-   Object-Oriented Programming (OOP)

## Java Version

-   Java JDK: **\[Enter the Java version used, for example JDK 17\]**

## Project Structure

The source files belong to the `shopease` package and are expected to be
organized as follows:

``` text
ShopEase/
├── src/
│   └── shopease/
│       ├── Main.java
│       ├── Product.java
│       ├── RegularProduct.java
│       ├── BulkProduct.java
│       ├── FragileProduct.java
│       ├── Order.java
│       ├── OrderItem.java
│       ├── Store.java
│       ├── PaymentMethod.java
│       ├── CashOnDelivery.java
│       ├── CardPayment.java
│       ├── WalletPayment.java
│       └── OrderStatus.java
├── README.md
└── sample-run.txt
```

## How to Compile

Open a terminal in the project root directory (the directory containing
`src`) and run:

``` bash
javac -d out src/shopease/*.java
```

## How to Run

After compiling successfully, run:

``` bash
java -cp out shopease.Main
```

## Known Issues / Limitations

-   Add any features that are incomplete or not working here.
-   If there are no known issues, write: `None`.

## Sample Run

A sample program session is provided in `sample-run.txt`. It
demonstrates the required payment methods, a declined payment, a
cancellation with a refund, and at least three different error messages.
