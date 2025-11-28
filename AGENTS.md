# AGENTS.md - AI Coding Agent Guidelines

## 🎯 Purpose

This file defines **mandatory rules** for AI coding agents (Claude Code, GitHub Copilot, etc.) working on this Bonita Test project.

## ⚠️ Critical Rules

### 1. ALWAYS Compile Before Completion

```bash
# MANDATORY before marking any task as complete
mvn clean compile
mvn test-compile
```

**Never** claim a task is complete without successful compilation.

### 2. Follow Context Files Order

Read in this exact order:
1. `context-ai/00-overview.mdc` - Project structure and roles
2. `context-ai/01-architecture.mdc` - Technical stack
3. `context-ai/02-testing-guidelines.mdc` - Testing patterns
4. `context-ai/03-bonita-specifics.mdc` - Bonita-specific rules

### 3. Test Class Requirements

Every integration test class **MUST**:
- End with `IT.java` suffix (e.g., `MyProcessIT.java`)
- Extend `AbstractProcessTest`
- Use `@TestInstance(TestInstance.Lifecycle.PER_CLASS)`
- Have a corresponding `.bar` file in `src/test/resources/processes/`

### 4. Code Style

- **Java 17** features are allowed
- Use **AssertJ** for assertions, not JUnit assertions
- Follow **given/when/then** pattern in test methods
- Add JavaDoc for public methods
- Use meaningful test method names: `should_XXX_when_YYY()`

### 5. Bonita Test Toolkit API

**Always check** the official documentation before using API methods:
- [Process Testing](https://documentation.bonitasoft.com/test-toolkit/latest/process-testing-overview)
- [Quick Start](https://documentation.bonitasoft.com/test-toolkit/latest/quick-start)

### 6. Error Handling

- Never catch generic `Exception`
- Log meaningful error messages
- Clean up resources in `@AfterEach` or `@AfterAll`

### 7. Configuration

- Runtime URL configured via `bonita.url` property (default: `http://localhost:8080/bonita`)
- Technical user credentials via `bonita.tech.user` / `bonita.tech.password`
- Never hardcode sensitive data

## 🔄 Development Workflow

```bash
# 1. Write test
# 2. Compile
mvn clean compile

# 3. Run specific test
mvn test -Dtest=MyProcessIT

# 4. Run all tests
mvn clean verify

# 5. Check reports
ls -la target/test-reports/
```

## 📋 Checklist Before Commit

- [ ] All context-ai/ files reviewed for relevant changes
- [ ] Code compiles without errors: `mvn clean compile`
- [ ] Tests compile: `mvn test-compile`
- [ ] All tests pass: `mvn verify`
- [ ] No hardcoded credentials or URLs
- [ ] JavaDoc added for new public methods
- [ ] Test follows naming convention

## 🚫 Common Mistakes to Avoid

1. **Don't** use JUnit 4 annotations (`@Before`, `@Test(expected=...)`)
2. **Don't** create test classes without `IT` suffix
3. **Don't** forget to deploy process before testing
4. **Don't** skip error handling in cleanup methods
5. **Don't** use `Thread.sleep()` for waiting - use Test Toolkit wait methods

## 📚 References

- Context files in `context-ai/`
- [Bonita Test Toolkit Documentation](https://documentation.bonitasoft.com/test-toolkit/latest/)
- Main project documentation in `README.md`
