# **Stock Portfolio Tracker**

## *Introduction*
The **Stock Portfolio Tracker** is a desktop application designed for *retail traders* and *finance enthusiasts*.
This application provides the user with the essential tools to analyze and track their investments and manage their
portfolio and watchlist.


## *Target Users*
The primary users of this application are *individual investors*, ranging from beginners to experts, who require
a simple platform to manage their stock portfolios.

## **Personal Interest**
As a statistics student with an interest in *finance*, this project represents a perfect mix of my passions.
Developing this application allows me to apply my programming skills and also deepens my understanding of financial markets.


*User Stories*:
- **Portfolio Management**: As a user, I want to *add* a stock to my portfolio by specifying its symbol, purchase price, and the number of shares.
- **Watchlist Feature**: As a user, I want to *add stocks to a watchlist* to monitor potential investments.
- **Performance Tracking**: As a user, I want to *view* the *current value* and *performance* of my stocks.
- **Flexible Portfolio**: As a user, I want to *remove* stocks from my portfolio or watchlist.
- **Financial Overview**: As a user, I want to see the *overall value* of my portfolio.
- **Market Updates**: As a user, I want to *manually update* stock prices.
- **Data Continuity**: As a user, when I want to quit the application, I want to be reminded to *save* my watchlist/portfolio for future access.
- **Retrieve Data**: As a user, I want to be given the option to *load* my watchlist/portfolio form file when I start the application.


## **Instructions for Grader**

- You can generate the first user story "adding multiple Stocks to a Portfolio" by clicking the "Add to Portfolio" button. A dialog will appear asking for the stock symbol, current price, purchase price, and quantity. Fill in the details and press OK to add the stock to the Portfolio list.

- You can generate the second user story "adding multiple Stocks to a Watchlist" by clicking the "Add to Watchlist" button. A dialog will prompt for the stock symbol and current price. Fill in the details and press OK to add the stock to the Watchlist list.

- You can generate the fourth user story "removing stocks from my "portfolio" or "watchlist" by clicking the "Remove from Portfolio" or "remove from Watchlist" button. A dialog will prompt for the stock symbol and the quantity if it's for Portfolio, for watchlist only stock symbol will be prompted"

- You can locate my visual component, which is a background image, covering the entire window of the Stock Portfolio Management application. This background enhances the user interface's appearance and does not obstruct the view of any functional elements.

- You can save the state of the application by clicking the "Save" button located at the bottom of the application window. This action saves the current state of both the Portfolio and the Watchlist to a file.

- You can reload the state of the application by clicking the "Load" button also located at the bottom of the application window. This action will load the previously saved state of both the Portfolio and the Watchlist from the file.

## **Phase 4 : Task 3**

Having reviewed the UML design of the project, I observed significant coupling between the classes Stock, Portfolio, and Watchlist. Such tight coupling implies that modifications in one class could lead to extensive changes across others, potentially increasing the risk of bugs.
To mitigate this, refactoring towards a design that enhances cohesion while reducing coupling is essential. Introducing an abstract class or interface, such as FinancialInstrument, could encapsulate common attributes and behaviors of different financial entities. This change would allow Stock, Bond, ETF, and other potential financial instruments to inherit from this base class or implement this interface, fostering a more flexible and extensible system architecture.

Additionally, both Portfolio and Watchlist classes could be refactored to operate on FinancialInstrument types rather than just Stock. This modification would not only simplify the management of different financial entities within these collections but also enhance the application's scalability and readiness for future extensions, like integrating other financial instruments or features.
For example, creating a SortableCollection interface or abstract class could generalize the sorting functionality, which Portfolio and Watchlist could implement or extend. This would offload specific responsibilities like alphabetical or price-based sorting from Watchlist, making the system more cohesive.
By adopting such a refactoring strategy, the application would be better structured to accommodate growth, facilitate the addition of new financial instrument types, and improve maintainability and robustness of the codebase.


## Sample of Logged Events
    Mon Apr 08 07:52:34 PDT 2024
    Added 10 NVDA stocks with current price 100.0 and purchase price of 80.0 to Portfolio
    Mon Apr 08 07:52:45 PDT 2024
    Added AMD stock with current price of 200.0 to Watchlist
    Mon Apr 08 07:53:04 PDT 2024
    Added 8 META stocks with current price 300.0 and purchase price of 150.0 to Portfolio
    Mon Apr 08 07:53:11 PDT 2024
    removed 4 META stocks from Portfolio
    Mon Apr 08 07:53:15 PDT 2024
    removed AMD from Watchlist
    Mon Apr 08 07:53:21 PDT 2024
    removed 2 NVDA stocks from Portfolio

*Bibliography*
- Background image: https://dribbble.com/shots/1410960-WPAW-1-Underdark/attachments/205781