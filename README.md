Here is the same project formatted as a clean **Markdown file**:

---

# **Vehicle Registration System – Inheritance Project (Java)**

## 📌 **Project Overview**

You will design a simple vehicle registration system in Java using **OOP inheritance**.
The system should represent different types of vehicles that share common characteristics but also have unique features.

---

## 🧩 **1. Base Class: `Vehicle`**

### **Common Properties**

| Property        | Type   | Description                        |
| --------------- | ------ | ---------------------------------- |
| `brand`         | String | Manufacturer (e.g., Toyota, Honda) |
| `model`         | String | Vehicle model name                 |
| `year`          | int    | Production year                    |
| `licenseNumber` | String | Registration plate number          |

---

## 🧩 **2. Subclass: `Car` extends `Vehicle`**

### **Properties**

| Property        | Type    | Description                      |
| --------------- | ------- | -------------------------------- |
| `numberOfDoors` | int     | Number of doors                  |
| `isElectric`    | boolean | Indicates if the car is electric |

---

## 🧩 **3. Subclass: `Motorcycle` extends `Vehicle`**

### **Properties**

| Property         | Type    | Description              |
| ---------------- | ------- | ------------------------ |
| `engineCapacity` | int     | Engine size in CC        |
| `hasSidecar`     | boolean | Whether it has a sidecar |

---

## 🧩 **4. Required Behaviors (Methods)**

### **Methods to Include in All Classes**

| Method Name                  | Purpose                              |
| ---------------------------- | ------------------------------------ |
| `displayInfo()`              | Prints all properties of the object  |
| `calculateRegistrationFee()` | Calculates fee based on vehicle type |

---

## 💰 **Registration Fee Rules**

### **Cars**

* Base fee: **100**
* If electric: **50**
* If not electric: **base + 30**

### **Motorcycles**

* Base fee: **60**
* If engineCapacity > 500cc: **+20**

---

## 🧪 **Expected Program Flow**

1. Create a `Car` object
2. Create a `Motorcycle` object
3. Fill in their details
4. Call `displayInfo()` for both
5. Print the registration fee for each

---

## 📤 **Expected Output Example**

```
--- Car Information ---
Brand: Tesla
Model: Model 3
Year: 2022
License Number: ABC123
Number of Doors: 4
Electric: Yes
Registration Fee: 50

--- Motorcycle Information ---
Brand: Yamaha
Model: MT-07
Year: 2021
License Number: XYZ987
Engine Capacity: 689
Has Sidecar: No
Registration Fee: 80
```

---

## 📝 **Suggested Variable Names**

### **Vehicle**

* `brand`
* `model`
* `year`
* `licenseNumber`

### **Car**

* `numberOfDoors`
* `isElectric`

### **Motorcycle**

* `engineCapacity`
* `hasSidecar`

### **Methods**

* `displayInfo()`
* `calculateRegistrationFee()`

---
---

# **Advanced Features for Vehicle Registration System**

This Markdown file lists **only the new requirements and features** added to the basic Vehicle Registration System project.

---

## 🧩 **New Properties**

### **In Vehicle (Base Class)**

| Property   | Type   | Description                      |
| ---------- | ------ | -------------------------------- |
| `fuelType` | String | Petrol, Diesel, Electric, Hybrid |

### **In Car (Subclass)**

| Property     | Type    | Description                   |
| ------------ | ------- | ----------------------------- |
| `hasSunroof` | boolean | True if the car has a sunroof |

### **In Motorcycle (Subclass)**

| Property      | Type    | Description                     |
| ------------- | ------- | ------------------------------- |
| `isSportBike` | boolean | True if it’s a sport motorcycle |

---

## 🧩 **New Methods**

### **In Vehicle**

| Method Name             | Purpose                                              |
| ----------------------- | ---------------------------------------------------- |
| `calculateVehicleAge()` | Returns the age of the vehicle based on current year |

### **In Car**

| Method Name       | Purpose                                               |
| ----------------- | ----------------------------------------------------- |
| `applyDiscount()` | Returns discount based on fuel type or age of the car |

### **In Motorcycle**

| Method Name       | Purpose                                       |
| ----------------- | --------------------------------------------- |
| `applyDiscount()` | Returns discount if motorcycle age > 10 years |

---

## 💰 **Updated Registration Fee Rules**

### **Car**

* Base fee: 100
* Electric car discount: fee = 50
* Sunroof: +20
* Age > 5 years: -10 discount

### **Motorcycle**

* Base fee: 60
* Engine > 500cc: +20
* Sport bike: +15
* Age > 10 years: -10 discount

---

## 🧪 **Updated Program Flow**

1. Collect input for all new properties (`fuelType`, `hasSunroof`, `isSportBike`)
2. Calculate vehicle age using `calculateVehicleAge()`
3. Include discounts when calculating registration fee
4. Call `displayInfo()` to show full details including new properties, age, and final fee

---
---

# 🚀 Advanced Additions for Vehicle Registration System (Harder Version)

This document contains **new, more challenging features** added to the existing inheritance-based project.

---

## 🧩 1. New Class: `Owner`

### **Properties**
| Property | Type | Description |
|----------|-------|-------------|
| `ownerName` | String | Full name of the vehicle owner |
| `address` | String | Home address |
| `contactNumber` | String | 11-digit phone number |

### **Rules**
- Every **Vehicle must contain an Owner object**.
- Owner data must be displayed in the vehicle’s `displayInfo()`.

---

## 🧩 2. New Subclass: `CommercialVehicle` (extends Vehicle)

### **Properties**
| Property | Type | Description |
|----------|-------|-------------|
| `cargoCapacity` | double | Load capacity in kilograms |
| `businessPermitId` | String | Business permit number |

### **Registration Fee Rules**
- Base fee: `200`
- If `cargoCapacity > 1000kg`: add `50`
- If vehicle age > 8 years: add `20` maintenance tax

---

## 🧩 3. New Methods (Harder Requirements)

### **Method 1: `determineInspectionSchedule()`**
Each vehicle type overrides this.

| Vehicle Type | Inspection Schedule |
|--------------|---------------------|
| Car | Every 12 months |
| Motorcycle | Every 6 months |
| CommercialVehicle | Every 4 months |
| Vehicle (default) | Every 12 months |

---

### **Method 2: `validateRegistration()`**
Must return **true or false** based on conditions.

### **Validation Rules**
- Year must be **>= 1990**
- License number cannot be empty
- Contact number must be **11 digits**
- CommercialVehicle must have:
  - `businessPermitId` not empty

---

## 🧩 4. Polymorphic Processing Requirement

You must create:

```
ArrayList<Vehicle> vehicleList
```

All Cars, Motorcycles, and CommercialVehicles must be stored here.

Loop through the list and call:
- `displayInfo()`
- `calculateRegistrationFee()`
- `determineInspectionSchedule()`
- `validateRegistration()`

Polymorphism should automatically run the correct overridden methods.

---

## 🧩 5. New Difficulty Features

### **1. Use Constants**
Each class must define fee-related constants using `final static`.

Examples:
- `BASE_FEE_CAR = 100`
- `SURCHARGE_SUNROOF = 20`
- `SPORTBIKE_FEE = 15`
- `COMMERCIAL_BASE_FEE = 200`

---

### **2. Add Input Validation**
You must validate:
- Year (`>= 1990`)
- Engine capacity (`>= 0`)
- cargoCapacity (`>= 0`)
- Contact number (must be exactly **11 digits**)

---

### **3. Improved Menu System**
User menu must include:

1. Register Car  
2. Register Motorcycle  
3. Register Commercial Vehicle  
4. View All Registered Vehicles  
5. Exit  

---

## 🧩 6. Updated Output Requirements

Every `displayInfo()` must now include:
- Owner name  
- Owner address  
- Owner phone number  
- Fuel type  
- Vehicle age (from `calculateVehicleAge()`)  
- Inspection schedule  
- Registration validation status  
- Final registration fee  

---

## 🧩 7. New Properties Summary

### **Vehicle**
- `fuelType` (String)
- `owner` (Owner object)

### **Car**
- `hasSunroof` (boolean)

### **Motorcycle**
- `isSportBike` (boolean)

### **CommercialVehicle**
- `cargoCapacity` (double)
- `businessPermitId` (String)

---

## ✔ Concepts Required
- Inheritance  
- Method overriding  
- Polymorphism using `ArrayList<Vehicle>`  
- Composition (“Vehicle HAS an Owner”)  
- Encapsulation  
- Constants (`final static`)  
- Validation logic  
- Advanced fee computation  
- Inspection scheduling  

---
---

