# Product Vision

## Problem
### Lack of Long-Term Planning
Why does this problem exist?
Banking apps show your income and expenditure. When reviewing your expenditure, you only see transactions, but sometimes you can't remember - or don't even know - how much you spent on which items.
What are the consequences?
As people tend to want a better life and to consume more of the goods they see regularly in adverts or are recommended by friends, they may quickly exhaust their available funds and find themselves without money for the things that really matter - or, worse still, end up taking out a loan.
### Limitations of Paper-Based Budgeting
It is difficult to amend the structure.
It is not possible to recalculate data automatically.
It is difficult to search for past transactions.
Generating analytics requires manual work.
Data can easily be lost or damaged.
### Limitations of General-Purpose Spreadsheets
The user must design the structure themselves.
Formulas may contain errors.
The structure may vary across different periods.
Entering transactions is awkward on a mobile phone.
There are no built-in financial rules or constraints.
It is difficult to manage multiple accounts and transfers between them.
Analytics require manual configuration.
### Limitations of Note-Taking Applications
Notes aren't the most convenient text format - you first need to come up with some sort of template - but apart from text, they offer no other practical benefits. There isn't enough structure to allow for further analysis of the budget.
### Limitations of Banking Applications
Data is spread across different banks.
One bank's app does not provide the full picture.
Categories may be inaccurate or not flexible enough.
The user has no control over the budget model.
Long-term planning is limited.
It is not possible to account for cash or transactions from other sources.

## Target User
### Application User
A single person who manually records transactions and wants to plan a personal budget.
### Instance Administrator
In the initial release, the application user and the instance administrator may be the same person.

## Primary Use Cases
The user can record income and expenses.
The user can review balances across accounts.
The user can review total income and expenses.
The user can review the remaining monthly budget.
The user can review spending by category.
The user can create and edit budgets for different time periods and categories.
The user can compare actual expenditure with planned expenditure.

## Deployment Model
The application is deployed on a private infrastructure.
The user interacts with the application via a web client.
The administrator is responsible for deployment and support.
In the first release, the application serves a single user.

## Non-goals for the Initial Release
The initial release does not include user-to-user communication.
There is no synchronisation with banking apps.
There is no interaction with other users' budgets.
The application does not provide personalised financial or investment advice.
The initial release does not include receipt scanning or automatic extraction of receipt items.

## Success Criteria
The user records income and expenditure.
The user can view balances across their accounts and their total net balance.
The user can plan a monthly budget by category.
The user can compare actual expenditure with planned expenditure.
The user can analyse data for specific time periods, presented clearly in graph form.
Financial data persists across user sessions and application restarts.

## Engineering Criteria
The application can be deployed by following the provided deployment instructions.
All automated tests pass in the continuous integration pipeline.
Critical business rules are covered by automated tests.
Up-to-date architectural documentation is available.

## Possible Future Evolution
Support for multiple users.
Shared household budget.
Invitation to an instance.
Shared and private accounts.
Role-based permissions.
Joint financial goals.
Shared expense splitting.
Access rights for the budget and budget-related operations.
The option to hide certain expenses (if the budget is managed jointly and the expense was for a gift).
Report generation and export.

## Main Risk
Risk:
The project scope may become too broad, increasing the risk that development will be abandoned.
Mitigation:
Strict non-goals.
Small releases.
Removal of non-essential features.
Limiting the number of parallel development streams.

Risk:
Lack of time.
Mitigation:
Leave a buffer.
Reduce the scope.
Postpone tasks without feeling like a failure.
Limit work in progress.
Maintain a steady pace.

Risk:
Loss or corruption of financial data.
Mitigation:
Automated backups.
Documented restore procedure.
Periodic restore tests.
Versioned database migrations.
Migration tests.
Monitoring of backup failures.

Risk:
Application security and data privacy.
Mitigation:
Threat modelling.
Least privilege.
Secure secret storage.
Authentication and authorisation.
Dependency scanning.
Input validation.
Secure transport.
Security testing.
Audit logs.
Regular updates.

Risk:
Architectural complexity may grow faster than the product requires.
Mitigation:
Modular monolith first.
Architecture decision records.
Explicit module boundaries.
Avoiding premature abstraction.
Introducing distributed components only for a demonstrated need.
Periodic architecture review.

Risk:
The user may stop recording transactions because manual entry requires too much time or effort.
Mitigation:
The initial release should provide a quick transaction entry flow with sensible defaults, recently used categories and optional details. Data completeness should be checked through periodic account reconciliation rather than assumed from daily activity.