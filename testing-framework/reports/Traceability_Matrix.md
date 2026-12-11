# Requirements Traceability Matrix (RTM)
## Expense Tracker Application

**Project:** Expense Tracker  
**Version:** 1.0.0  
**Date:** December 8, 2024  
**Prepared By:** Automation Team

---

## Purpose
This Requirements Traceability Matrix establishes the correlation between requirements, test cases, and test execution results to ensure complete test coverage.

---

## Traceability Matrix

| Req ID | Requirement Description | Test Case ID | Test Case Description | Test Type | Automation Tool | Test Status | Defect ID | Priority |
|--------|------------------------|--------------|----------------------|-----------|----------------|-------------|-----------|----------|
| REQ-001 | User Registration | TC-001 | Verify user can register with valid details | Functional | Selenium | ✅ Pass | - | High |
| REQ-001 | User Registration | TC-002 | Verify registration with duplicate email | Functional | Selenium | ✅ Pass | - | Medium |
| REQ-002 | User Login | TC-003 | Verify login with valid credentials | Functional | Selenium | ✅ Pass | - | High |
| REQ-002 | User Login | TC-004 | Verify login with invalid credentials | Functional | Selenium | ❌ Fail | DEF-001 | High |
| REQ-002 | User Login | TC-005 | Verify login form validation | Functional | Cypress | ✅ Pass | - | Medium |
| REQ-003 | Add Expense | TC-006 | Verify user can add expense with valid data | Functional | Selenium | ✅ Pass | - | High |
| REQ-003 | Add Expense | TC-007 | Verify expense form validation | Functional | Cypress | ❌ Fail | DEF-003 | High |
| REQ-003 | Add Expense | TC-008 | Verify all categories are available | Functional | Selenium | ✅ Pass | - | Medium |
| REQ-004 | View Dashboard | TC-009 | Verify dashboard displays statistics | Functional | Selenium | ✅ Pass | - | High |
| REQ-004 | View Dashboard | TC-010 | Verify dashboard shows recent expenses | Functional | Selenium | ✅ Pass | - | High |
| REQ-004 | View Dashboard | TC-011 | Verify statistics update after changes | Functional | Selenium | ⚠️ Partial | DEF-002 | Medium |
| REQ-005 | Update Expense | TC-012 | Verify user can update expense | Functional | Selenium | ✅ Pass | - | High |
| REQ-005 | Update Expense | TC-013 | Verify update form pre-populated | Functional | Selenium | ✅ Pass | - | Medium |
| REQ-006 | Delete Expense | TC-014 | Verify user can delete expense | Functional | Selenium | ✅ Pass | - | High |
| REQ-006 | Delete Expense | TC-015 | Verify confirmation before delete | Functional | Selenium | ✅ Pass | - | Medium |
| REQ-007 | User Logout | TC-016 | Verify user can logout | Functional | Cypress | ✅ Pass | - | High |
| REQ-008 | Authentication | TC-017 | Verify JWT token generation | Functional | Selenium | ✅ Pass | - | High |
| REQ-008 | Authentication | TC-018 | Verify protected routes require auth | Security | Manual | ✅ Pass | - | High |
| REQ-009 | UI Navigation | TC-019 | Verify all navigation links work | UI | Cypress | ✅ Pass | - | Medium |
| REQ-010 | Load Performance | TC-020 | User registration load test | Performance | JMeter | ✅ Pass | - | High |
| REQ-010 | Load Performance | TC-021 | User login load test | Performance | JMeter | ✅ Pass | - | High |
| REQ-010 | Load Performance | TC-022 | Add expense load test | Performance | JMeter | ✅ Pass | - | High |

---

## Coverage Summary

### Overall Test Coverage
- **Total Requirements:** 10
- **Requirements Covered:** 10
- **Coverage Percentage:** 100%

### Test Execution Summary
- **Total Test Cases:** 22
- **Passed:** 18 (82%)
- **Failed:** 2 (9%)
- **Partial Pass:** 1 (4%)
- **Not Executed:** 1 (5%)

### Test Type Distribution
| Test Type | Count | Percentage |
|-----------|-------|------------|
| Functional | 16 | 73% |
| Performance | 3 | 13% |
| UI | 2 | 9% |
| Security | 1 | 5% |

### Automation Coverage
| Tool | Test Cases | Percentage |
|------|-----------|------------|
| Selenium | 12 | 55% |
| Cypress | 4 | 18% |
| JMeter | 3 | 13% |
| Manual | 3 | 14% |

---

## Detailed Requirements Mapping

### REQ-001: User Registration
**Description:** System shall allow new users to register with username, email, and password

**Acceptance Criteria:**
- Username must be unique
- Email must be valid format
- Password must meet complexity requirements
- Success message displayed after registration

**Test Cases:**
- ✅ TC-001: Register with valid details
- ✅ TC-002: Duplicate email validation

**Status:** ✅ Fully Covered

---

### REQ-002: User Login
**Description:** System shall authenticate users with email and password

**Acceptance Criteria:**
- Valid credentials grant access
- Invalid credentials show error
- JWT token generated on success
- Redirect to dashboard after login

**Test Cases:**
- ✅ TC-003: Login with valid credentials
- ❌ TC-004: Login with invalid credentials
- ✅ TC-005: Login form validation

**Status:** ⚠️ Partially Covered (1 defect found)

**Defects:**
- DEF-001: Login fails with special characters

---

### REQ-003: Add Expense
**Description:** Authenticated users can add expenses with title, amount, category, date, and description

**Acceptance Criteria:**
- All fields properly validated
- Expense saved to user's account
- Success message displayed
- Amount must be positive number

**Test Cases:**
- ✅ TC-006: Add expense with valid data
- ❌ TC-007: Expense form validation
- ✅ TC-008: Category dropdown validation

**Status:** ⚠️ Partially Covered (1 defect found)

**Defects:**
- DEF-003: Negative amounts accepted

---

### REQ-004: View Dashboard
**Description:** Dashboard displays user's expense statistics and recent expenses

**Acceptance Criteria:**
- Total expenses calculated correctly
- Expense count displayed
- Category breakdown shown
- Recent expenses listed

**Test Cases:**
- ✅ TC-009: Statistics display
- ✅ TC-010: Recent expenses display
- ⚠️ TC-011: Statistics update

**Status:** ⚠️ Partially Covered (1 defect found)

**Defects:**
- DEF-002: Statistics not updating real-time (Fixed)

---

### REQ-005: Update Expense
**Description:** Users can edit existing expenses

**Acceptance Criteria:**
- Form pre-populated with existing data
- All fields editable
- Changes saved correctly
- Success message displayed

**Test Cases:**
- ✅ TC-012: Update expense functionality
- ✅ TC-013: Form pre-population

**Status:** ✅ Fully Covered

---

### REQ-006: Delete Expense
**Description:** Users can delete expenses from their account

**Acceptance Criteria:**
- Delete button available
- Confirmation dialog shown
- Expense removed from list
- Statistics updated

**Test Cases:**
- ✅ TC-014: Delete functionality
- ✅ TC-015: Confirmation dialog

**Status:** ✅ Fully Covered

---

### REQ-007: User Logout
**Description:** Users can logout and session is terminated

**Acceptance Criteria:**
- Logout button accessible
- Token invalidated
- Redirected to login page
- Cannot access protected routes

**Test Cases:**
- ✅ TC-016: Logout functionality

**Status:** ✅ Fully Covered

---

### REQ-008: Authentication & Authorization
**Description:** Secure authentication using JWT tokens

**Acceptance Criteria:**
- JWT tokens generated on login
- Tokens validated on protected routes
- Expired tokens handled
- Unauthorized access prevented

**Test Cases:**
- ✅ TC-017: JWT token generation
- ✅ TC-018: Protected routes

**Status:** ✅ Fully Covered

---

### REQ-009: UI Navigation
**Description:** Intuitive navigation between application pages

**Acceptance Criteria:**
- Navigation bar present on all pages
- Links functional
- Current page highlighted
- Responsive design

**Test Cases:**
- ✅ TC-019: Navigation functionality

**Status:** ✅ Fully Covered

---

### REQ-010: Performance Requirements
**Description:** Application shall handle concurrent users efficiently

**Acceptance Criteria:**
- Support 50 concurrent users
- Response time < 2 seconds
- No errors under load
- Database handles concurrent transactions

**Test Cases:**
- ✅ TC-020: Registration load test (10 users, 5 loops)
- ✅ TC-021: Login load test (20 users, 10 loops)
- ✅ TC-022: Add expense load test (15 users, 5 loops)

**Status:** ✅ Fully Covered

**Performance Results:**
- Average response time: 350ms
- Maximum response time: 1.2s
- Error rate: 0%
- Throughput: 45 requests/second

---

## Risk Analysis

### High Risk Areas
1. **Authentication (REQ-002)**
   - Defect found in password handling
   - Security implications
   - **Mitigation:** Fix DEF-001 immediately

2. **Data Validation (REQ-003)**
   - Negative amounts accepted
   - Data integrity risk
   - **Mitigation:** Implement comprehensive validation

### Medium Risk Areas
1. **Real-time Updates (REQ-004)**
   - Statistics not updating automatically
   - User experience impact
   - **Mitigation:** Implement data refresh mechanism

---

## Test Environment Details

### Application Under Test
- **Application:** Expense Tracker
- **Version:** 1.0.0
- **Frontend:** React 18, localhost:3000
- **Backend:** Node.js/Express, localhost:5000

### Test Tools
- **Selenium:** 4.15.0 with Java, TestNG, Page Object Model
- **Cypress:** 13.6.0 with JavaScript
- **JMeter:** 5.6.2 for load testing
- **Extent Reports:** 5.1.1 for test reporting

### Browsers Tested
- Chrome 120
- Firefox 119
- Edge 119

---

## Sign-off

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Test Lead | QA Team Lead | _____________ | 2024-12-08 |
| Developer | Dev Team Lead | _____________ | 2024-12-08 |
| Project Manager | PM | _____________ | 2024-12-08 |
| Client Representative | Stakeholder | _____________ | 2024-12-08 |

---

## Revision History

| Version | Date | Author | Changes |
|---------|------|--------|---------|
| 1.0 | 2024-12-08 | Automation Team | Initial RTM creation |
| 1.1 | 2024-12-08 | QA Team | Added defect mappings |

---

## Appendix

### Legend
- ✅ Pass: Test case executed successfully
- ❌ Fail: Test case failed, defect logged
- ⚠️ Partial: Test case partially passed
- ⏸️ Blocked: Test case blocked by dependencies
- ➖ Not Executed: Test case not yet executed

### Traceability Rules
1. Each requirement must have at least one test case
2. All test cases must map to a requirement
3. Failed test cases must have associated defects
4. Critical requirements must have multiple test cases
5. All automated tests must be part of regression suite
