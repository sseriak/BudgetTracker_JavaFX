Budget Tracker. 
A JavaFX desktop application for personal finance management with visual analytics and flexible categorization.
Features. 

Main Dashboard. 
View 1: Expenses Overview
  
PieChart: Visual breakdown of expenses by category. 
Account Balance: Current balance across all user accounts. 
Time Period Filter: View expenses by:  

- Last week. 
- Last month. 
- Custom date range (from/to). 
  
View 2: Annual Statistics. 
  
BarChart: Monthly expense dynamics over the year. 
Compare regular vs irregular expenses. 
View statistics for previous years. 
Toggle between views with Change View button. 
  
Transaction Management. 
Add Expense (- button). 
  
- Enter amount and date. 
- Select expense category. 
- Choose account for withdrawal. 
- Mark as regular (food, subscriptions, mobile) or irregular (theater, gadgets). 
- All data reflected in balance and charts. 
    
Add Income (+ button). 
  
- Enter amount and date. 
- Select income source. 
- Choose account for deposit. 
- Automatic balance update. 
  
Info Screen. 
Transaction History. 
  
Complete transaction table. 
Filter by:  
  
- Category. 
- Transaction type (expense/income). 
- Date range. 
- Specific account. 
  
Sort by:  
  
- Date. 
- Amount. 
- Category. 
  

Setup Screen. 
Account Management. 
  
- Add/remove accounts. 
- Set initial balance. 
- Edit account details. 
  
Category Management. 
  
- Add/remove expense categories
- Customize categories for personal needs
- Categories used in expense selection and charts

Technologies

- Java
- JavaFX
- FXML
- Maven

Installation & Running. 
Clone the repository. 
git clone https://lv-gitlab.intern.th-ab.de/s240797/budgettracker.git


Java 23+
JavaFX SDK 17+
Maven


Screenshots

- Main view ![Main](screenshots/BudgetTracker_Main.png)
- Main view - pick date ![Main](screenshots/BudgetTracker_Main_Pick-date.png)
- Main view - add expense ![Main](screenshots/BudgetTracker_Main_Add-expense.png)
- Main view - add income ![Main](screenshots/BudgetTracker_Main_Add-income.png)
- Main view - change view ![Main](screenshots/BudgetTracker_Main_Change-view.png)
- Info view - filter incomes ![Info](screenshots/BudgetTracker_Info_Filter-incomes.png)
- Info view - filter expenses ![Info](screenshots/BudgetTracker_Info_Filter-expenses.png)
- Info view - delete transaction ![Info](screenshots/BudgetTracker_Info_Delete-transaciton.png)
- Setup view - edit account ![Setup](screenshots/BudgetTracker_Setup_Change-account.png)
- Setup view - add exprense category ![Setup](screenshots/BudgetTracker_Setup_Add-expense-category.png)

Key Features

- 📊 Visual expense analytics with charts
- 🔄 Regular vs irregular expense tracking
- 📅 Flexible date filtering
- 🏷️ Customizable categories
- 📈 Year-over-year comparison

Future Improvements

- Budget limits and alerts
- Data export (CSV/PDF)
- Recurring transaction automation
- Currency conversion
- Mobile app sync

License. 
MIT License