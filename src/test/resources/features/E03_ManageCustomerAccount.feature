Feature: E03 Manage Customer Account
  As a Customer, I want to register and manage my prepaid Customer Account,
  so that I can use the Charging Network

  Background:
    Given the following Customers are registered:
      | customerId | name         | email                |
      | C1         | Anna Berger  | anna.berger@mail.at  |
      | C2         | Ben Huber    | ben.huber@mail.at    |
      | C3         | Clara Wagner | clara.wagner@mail.at |
      | C4         | David Gruber | david.gruber@mail.at |
      | C5         | Eva Bauer    | eva.bauer@mail.at    |

  # Step task: Manage Customer Account

  # C01 Register, C02 Read Customer Account
  Scenario: Register and read Customers
    Then there are 5 Customers
    And the Customer "C3" has the name "Clara Wagner" and the e-mail address "clara.wagner@mail.at"

  # C03 Update Customer Account
  Scenario: Update a Customer Account
    When the Customer "C2" changes the name to "Benjamin Huber" and the e-mail address to "benjamin.huber@mail.at"
    Then the Customer "C2" has the name "Benjamin Huber" and the e-mail address "benjamin.huber@mail.at"

  # C04 Delete Customer Account
  Scenario: Delete a Customer Account
    When the Customer "C5" deletes the Customer Account
    Then there are 4 Customers
