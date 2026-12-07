Feature: E01 Manage Charging Network
  As the Owner, I want to manage my Charging Stations, Charge Points and Station Prices,
  so that the System always shows my real Charging Network

  Background:
    Given the Owner creates the following Charging Stations:
      | name          | address                                   |
      | Vienna Center | Stephansplatz 1, 1010 Wien                |
      | Vienna West   | Mariahilfer Strasse 120, 1070 Wien        |
      | Vienna North  | Floridsdorfer Hauptstrasse 5, 1210 Wien   |
      | Vienna South  | Favoritenstrasse 200, 1100 Wien           |
      | Purkersdorf   | Wiener Strasse 10, 3002 Purkersdorf       |
      | St. Poelten   | Rathausplatz 1, 3100 St. Poelten          |
      | Linz          | Hauptplatz 1, 4020 Linz                   |
      | Graz          | Hauptplatz 1, 8010 Graz                   |
      | Salzburg      | Residenzplatz 1, 5020 Salzburg            |
      | Innsbruck     | Maria-Theresien-Strasse 1, 6020 Innsbruck |

  # Step task: Manage Charging Stations

  # O01 Create Charging Station, O02 Read Charging Stations
  Scenario: Create and read Charging Stations
    Then there are 10 Charging Stations
    And the Charging Station "Graz" has the address "Hauptplatz 1, 8010 Graz"

  # O03 Update Charging Station
  Scenario: Update a Charging Station
    When the Owner updates the Charging Station "Purkersdorf" to the name "Purkersdorf Center" and the address "Hauptplatz 3, 3002 Purkersdorf"
    Then the Charging Station "Purkersdorf Center" has the address "Hauptplatz 3, 3002 Purkersdorf"

  # O04 Delete Charging Station
  Scenario: Delete a Charging Station
    When the Owner deletes the Charging Station "Innsbruck"
    Then there are 9 Charging Stations

  # Step task: Manage Charge Points

  # O05 Update Charging Station with Charge Point
  Scenario: Add Charge Points to the Charging Stations
    When the Owner adds the following Charge Points:
      | station       | chargePoint | chargingMode |
      | Vienna Center | VC-1        | AC           |
      | Vienna Center | VC-2        | AC           |
      | Vienna Center | VC-3        | DC           |
      | Vienna Center | VC-4        | DC           |
      | Vienna Center | VC-5        | DC           |
      | Vienna West   | VW-1        | AC           |
      | Vienna West   | VW-2        | DC           |
      | Vienna North  | VN-1        | AC           |
      | Vienna North  | VN-2        | AC           |
      | Vienna North  | VN-3        | DC           |
      | Vienna South  | VS-1        | AC           |
      | Vienna South  | VS-2        | DC           |
      | Vienna South  | VS-3        | DC           |
      | Vienna South  | VS-4        | DC           |
      | Purkersdorf   | PU-1        | AC           |
      | Purkersdorf   | PU-2        | DC           |
      | St. Poelten   | SP-1        | AC           |
      | St. Poelten   | SP-2        | AC           |
      | St. Poelten   | SP-3        | DC           |
      | Linz          | LI-1        | AC           |
      | Linz          | LI-2        | AC           |
      | Linz          | LI-3        | DC           |
      | Linz          | LI-4        | DC           |
      | Graz          | GR-1        | AC           |
      | Graz          | GR-2        | AC           |
      | Graz          | GR-3        | DC           |
      | Graz          | GR-4        | DC           |
      | Graz          | GR-5        | DC           |
      | Salzburg      | SA-1        | AC           |
      | Salzburg      | SA-2        | DC           |
      | Salzburg      | SA-3        | DC           |
      | Innsbruck     | IN-1        | AC           |
      | Innsbruck     | IN-2        | DC           |
    Then the Charging Stations have the following number of Charge Points:
      | station       | chargePoints |
      | Vienna Center | 5            |
      | Vienna West   | 2            |
      | Vienna North  | 3            |
      | Vienna South  | 4            |
      | Purkersdorf   | 2            |
      | St. Poelten   | 3            |
      | Linz          | 4            |
      | Graz          | 5            |
      | Salzburg      | 3            |
      | Innsbruck     | 2            |

  # O06 Set Charging Mode (AC / DC)
  Scenario: Change the Charging Mode of a Charge Point
    Given the Owner adds the following Charge Points:
      | station | chargePoint | chargingMode |
      | Linz    | LI-1        | AC           |
      | Linz    | LI-2        | AC           |
    When the Owner sets the Charging Mode of Charge Point "LI-1" at "Linz" to "DC"
    Then the Charge Point "LI-1" at "Linz" has the Charging Mode "DC"
    And the Charge Point "LI-2" at "Linz" has the Charging Mode "AC"

  # O07 Set Operating Status
  Scenario: Set a Charge Point to Out of Order
    Given the Owner adds the following Charge Points:
      | station | chargePoint | chargingMode |
      | Graz    | GR-1        | AC           |
      | Graz    | GR-2        | AC           |
      | Graz    | GR-3        | DC           |
      | Graz    | GR-4        | DC           |
      | Graz    | GR-5        | DC           |
    When the Owner sets the Charge Point "GR-3" at "Graz" to "OUT_OF_ORDER"
    Then the Charge Point "GR-3" at "Graz" is "OUT_OF_ORDER"
    And the Charge Point "GR-1" at "Graz" is "AVAILABLE"

  # O08 Remove Charge Point
  Scenario: Remove a Charge Point
    Given the Owner adds the following Charge Points:
      | station     | chargePoint | chargingMode |
      | Vienna West | VW-1        | AC           |
      | Vienna West | VW-2        | DC           |
    When the Owner removes the Charge Point "VW-2" from "Vienna West"
    Then the Charging Station "Vienna West" has 1 Charge Point

  # Step task: Set Station Prices

  # O09 Set Energy Price AC and DC
  Scenario: Set Energy Prices in EUR per kWh
    When the Owner sets the following Energy Prices:
      | station       | AC   | DC   |
      | Vienna Center | 0.45 | 0.65 |
      | Vienna West   | 0.44 | 0.64 |
      | Vienna North  | 0.42 | 0.62 |
      | Vienna South  | 0.42 | 0.62 |
      | Purkersdorf   | 0.39 | 0.59 |
      | St. Poelten   | 0.38 | 0.58 |
      | Linz          | 0.40 | 0.60 |
      | Graz          | 0.41 | 0.61 |
      | Salzburg      | 0.43 | 0.63 |
      | Innsbruck     | 0.43 | 0.63 |
    Then the Energy Prices of "Vienna Center" are 0.45 for AC and 0.65 for DC

  # O10 Set Parking Price AC and DC
  Scenario: Set Parking Prices in EUR per minute
    When the Owner sets the following Parking Prices:
      | station       | AC   | DC   |
      | Vienna Center | 0.05 | 0.10 |
      | Vienna West   | 0.05 | 0.10 |
      | Vienna North  | 0.04 | 0.09 |
      | Vienna South  | 0.04 | 0.09 |
      | Purkersdorf   | 0.03 | 0.08 |
      | St. Poelten   | 0.03 | 0.08 |
      | Linz          | 0.04 | 0.09 |
      | Graz          | 0.04 | 0.09 |
      | Salzburg      | 0.05 | 0.10 |
      | Innsbruck     | 0.05 | 0.10 |
    Then the Parking Prices of "Linz" are 0.04 for AC and 0.09 for DC
