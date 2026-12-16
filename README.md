# CS 320 - Software Testing, Automation, and Quality Assurance

## Project Overview

This repository showcases my work in software testing and quality assurance using Java and JUnit. It includes the Contact Service from Project One and my Summary and Reflections Report from Project Two.

## How can I ensure that my code, program, or software is functional and secure?

I approach software quality by translating requirements into repeatable unit tests, validating user input, and testing both expected behavior and invalid inputs. In my Contact Service project, I tested unique contact IDs, character limits, phone number validation, and contact updates. I also verified that rejected updates preserve existing data. Automated regression tests and code reviews can help identify problems before software is released. However, passing unit tests alone does not guarantee that software is secure. Security testing, authorization checks, and continued validation would also be necessary in a production application.

## How do I interpret user needs and incorporate them into a program?

I use customer requirements as the foundation for both development and testing. For example, the Contact Service required unique, non-editable IDs and specific limits for names, phone numbers, and addresses. I incorporated these requirements into the program through input validation and service methods, then created JUnit tests to verify that the software behaved as expected. I also tested boundary conditions and invalid values to consider how users might interact with the application beyond the expected scenarios.

## How do I approach designing software?

I approach software design by breaking larger problems into smaller, manageable components. In Project One, I separated the contact model from the service responsible for storing and managing contacts. This made it easier to test individual components and identify the source of a failure. I used reusable validation methods, focused test cases, and fresh test data to improve maintainability. My goal is to develop reliable software that meets requirements while remaining easy to understand, test, and update.

## Author

Nicholas Bucks

