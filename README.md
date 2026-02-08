# Shopping Cart Calculator (JavaBasics_Task_90_V0.1)

## 📖 Description
This project simulates a basic checkout system for an online store. It focuses on initializing an array with predefined item prices and performing a mathematical summation of its contents to determine the total cost.

## 📋 Requirements Compliance
**Initialize an array with 4 prices and calculate their sum.**

**Requirements:**
- Declare an `int[] itemPrices`.
- Use fast initialization syntax `{5, 7, 2, 9}`.
- Calculate the total sum of all 4 elements.
- Output the resulting sum to the console as a "total check".

## 🚀 Architectural Stack
- **Array Literals**: Efficiently defining constant data sets.
- **Data Accumulation**: Manually aggregating values stored in discrete memory locations within an array.

## 🏗️ Implementation Details
- **Static Summation**: Since the array size is fixed at 4, we directly access each index ($0$ to $3$) to compute the sum.
- **Data Integrity**: All values are integers, ensuring an exact total without floating-point rounding errors.

## 📋 Expected result
```text
Total amount to pay: 23 credits
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── ShoppingCart.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class ShoppingCart {
    public static void main(String[] args) {
        int[] itemPrices = {5, 7, 2, 9};
        int total = itemPrices[0] + itemPrices[1] + itemPrices[2] + itemPrices[3];
        System.out.println("Total amount to pay: " + total + " credits");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
