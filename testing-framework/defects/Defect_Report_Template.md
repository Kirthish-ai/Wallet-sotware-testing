# Defect Report - Expense Tracker Application

## Project Information
- **Project Name:** Expense Tracker
- **Application Version:** 1.0.0
- **Test Environment:** QA
- **Test Date:** December 8, 2024
- **Tester:** Automation Team

---

## Defect Summary

| Defect ID | Module | Severity | Status | Priority |
|-----------|--------|----------|--------|----------|
| DEF-001 | Login | Medium | Open | High |
| DEF-002 | Dashboard | Low | Fixed | Medium |
| DEF-003 | Add Expense | High | Open | High |

---

## Detailed Defect Reports

### Defect ID: DEF-001
**Title:** Login fails with special characters in password

**Module:** Login

**Severity:** Medium

**Priority:** High

**Status:** Open

**Reported By:** Automation Team

**Reported Date:** 2024-12-08

**Environment:** QA - Chrome Browser v120

**Description:**
When attempting to login with a password containing special characters (e.g., @, #, $), the login request fails with a 400 Bad Request error.

**Steps to Reproduce:**
1. Navigate to login page (http://localhost:3000)
2. Enter valid email: kirthishshetty@gmail.com
3. Enter password with special characters: Test@123#
4. Click Login button
5. Observe the error

**Expected Result:**
- User should be successfully authenticated
- User should be redirected to dashboard
- JWT token should be generated and stored

**Actual Result:**
- Login fails with "Invalid credentials" error
- User remains on login page
- Error message: "Authentication failed"

**Screenshots:**
- Attached: login_error_special_chars.png

**Logs:**
```
2024-12-08 10:30:45 ERROR - POST /api/login - Status: 400
Error: Password validation failed
```

**Impact:**
Users with passwords containing special characters cannot access the application.

**Workaround:**
Change password to use only alphanumeric characters.

**Assigned To:** Development Team

**Notes:**
- Issue only occurs with passwords containing multiple special characters
- Single special character passwords work correctly

---

### Defect ID: DEF-002
**Title:** Dashboard statistics not updating after expense deletion

**Module:** Dashboard

**Severity:** Low

**Priority:** Medium

**Status:** Fixed

**Reported By:** Automation Team

**Reported Date:** 2024-12-07

**Resolved Date:** 2024-12-08

**Environment:** QA - Chrome Browser v120

**Description:**
After deleting an expense from the expenses list, the dashboard statistics (total expenses, expense count) do not update in real-time without a page refresh.

**Steps to Reproduce:**
1. Login to the application
2. Navigate to Dashboard and note the total expenses
3. Navigate to Expenses list
4. Delete an expense
5. Navigate back to Dashboard
6. Observe the statistics

**Expected Result:**
Dashboard should display updated statistics reflecting the deleted expense.

**Actual Result:**
Dashboard shows old statistics. Statistics update only after manual page refresh.

**Screenshots:**
- Attached: dashboard_stale_data.png

**Root Cause:**
Dashboard component not re-fetching data after navigation from expenses page.

**Fix Description:**
Added useEffect hook to refetch dashboard data on component mount.

**Verification:**
- Tested in QA environment
- Statistics now update correctly
- No regression issues found

**Assigned To:** Development Team

**Closed By:** QA Team

---

### Defect ID: DEF-003
**Title:** Negative amounts accepted in Add Expense form

**Module:** Add Expense

**Severity:** High

**Priority:** High

**Status:** Open

**Reported By:** Automation Team

**Reported Date:** 2024-12-08

**Environment:** QA - Chrome Browser v120, Firefox v119

**Description:**
The Add Expense form accepts negative values for the amount field, which creates invalid expense records.

**Steps to Reproduce:**
1. Login to application
2. Navigate to Add Expense page
3. Fill in expense details:
   - Title: "Test Expense"
   - Amount: -100.00 (negative value)
   - Category: "Food"
   - Date: "2024-12-08"
   - Description: "Test"
4. Click Submit button
5. Observe that expense is created

**Expected Result:**
- Form should validate and reject negative amounts
- Error message should display: "Amount must be a positive number"
- Expense should not be created

**Actual Result:**
- Negative amount is accepted
- Expense is created with negative amount
- No validation error displayed

**Screenshots:**
- Attached: negative_amount_accepted.png
- Attached: expense_list_negative.png

**Impact:**
- Data integrity issue
- Incorrect financial calculations
- Misleading reports and statistics

**Suggested Fix:**
Add client-side and server-side validation:
```javascript
// Client-side validation
if (amount <= 0) {
  setError("Amount must be greater than zero");
  return;
}

// Server-side validation
if (!amount || amount <= 0) {
  return res.status(400).json({ error: "Invalid amount" });
}
```

**Test Cases Affected:**
- TC-003: Add Expense with valid data
- TC-015: Form validation testing

**Assigned To:** Development Team

**Notes:**
- Same issue exists in Update Expense form
- Recommend adding similar validation for all numeric input fields

---

## Defect Statistics

### By Severity
- **Critical:** 0
- **High:** 1
- **Medium:** 1
- **Low:** 1

### By Status
- **Open:** 2
- **In Progress:** 0
- **Fixed:** 1
- **Closed:** 0
- **Reopen:** 0

### By Module
- **Login:** 1
- **Dashboard:** 1
- **Add Expense:** 1
- **Update Expense:** 0
- **Delete Expense:** 0

---

## Recommendations

1. **Input Validation Enhancement:**
   - Implement comprehensive client-side and server-side validation
   - Add validation for all user input fields
   - Display clear, user-friendly error messages

2. **Real-time Data Updates:**
   - Implement WebSocket or polling mechanism for real-time updates
   - Ensure all components refresh data appropriately

3. **Security Improvements:**
   - Enhance password handling for special characters
   - Implement proper input sanitization
   - Add rate limiting for API endpoints

4. **Testing Coverage:**
   - Add more negative test cases
   - Implement boundary value testing
   - Increase unit test coverage for validation logic

---

## Sign-off

**Prepared By:** Automation Team  
**Date:** December 8, 2024  
**Reviewed By:** QA Lead  
**Approved By:** Project Manager

---

## Appendix

### Defect Severity Definitions
- **Critical:** System crash, data loss, security vulnerability
- **High:** Major functionality not working, no workaround available
- **Medium:** Functionality issue with workaround available
- **Low:** Minor issue, cosmetic problem, enhancement request

### Defect Priority Definitions
- **High:** Must be fixed immediately
- **Medium:** Should be fixed in next release
- **Low:** Can be fixed when time permits
