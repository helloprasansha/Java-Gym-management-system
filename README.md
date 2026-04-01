# Gym Membership Management System

A Java-based application for managing gym memberships, including regular and premium member types with different features and benefits.

## Features

- **Member Management**: Create and manage gym members with personal details
- **Membership Types**:
  - **Regular Members**: Basic membership with attendance tracking and upgrade eligibility
  - **Premium Members**: Enhanced membership with personal trainers, premium charges, and payment tracking
- **Attendance Tracking**: Mark attendance and accumulate loyalty points
- **Payment Management**: Handle payments, discounts, and due amounts for premium members

## Project Structure

- `GymMember.java` - Abstract base class for all gym members
- `RegularMember.java` - Regular membership implementation
- `PremiumMember.java` - Premium membership implementation
- `GymGUI.java` - Main application class (currently basic implementation)

## Technologies Used

- Java
- Object-Oriented Programming (Inheritance, Polymorphism)

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Java IDE (Eclipse, IntelliJ IDEA, or VS Code with Java extensions)

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/gym-membership-system.git
   ```

2. Navigate to the project directory:
   ```bash
   cd gym-membership-system
   ```

3. Compile the Java files:
   ```bash
   javac *.java
   ```

4. Run the application:
   ```bash
   java GymGUI
   ```

## Usage

The application currently demonstrates creating a regular member and adding it to the member list. Future enhancements will include:

- Graphical User Interface (GUI) for member management
- Database integration for persistent storage
- Advanced reporting and analytics

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Author

Prasansha Bhattarai