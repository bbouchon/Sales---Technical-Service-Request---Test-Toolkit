# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## AI Agent Context Files

**IMPORTANT:** This project follows strict coding standards and architectural principles defined in dedicated AI context files:

- **[AGENTS.md](AGENTS.md)** - Main entry point for all AI coding agents with mandatory compilation checks
- **[context-ai/](context-ai/)** - Detailed context files that **MUST** be followed:
  - `00-overview.mdc` - Project overview, team roles, and documentation references
  - `01-architecture.mdc` - Technology stack and communication flow
  - `02-testing-guidelines.mdc` - Testing best practices and patterns
  - `03-bonita-specifics.mdc` - Bonita Test Toolkit specific guidelines

**Before making any changes**, review the relevant context files to ensure compliance with project standards.

## Quick Start for AI Agents

1. **Read AGENTS.md first** - Contains mandatory checks and compilation requirements
2. **Review context-ai/** files - Understand project architecture and standards
3. **Run tests before committing** - `mvn clean verify`
4. **Follow naming conventions** - Defined in `02-testing-guidelines.mdc`

## Project Type

This is a **Bonita Process Integration Test Project** using:
- Bonita Test Toolkit 3.1.x
- JUnit 5
- Maven 3.8+
- Java 17

## Key Commands

```bash
# Run all tests
mvn clean verify

# Run specific test
mvn test -Dtest=MyFirstProcessIT

# Run with custom Bonita URL
mvn verify -Dbonita.url=http://localhost:8080/bonita

# Generate reports
mvn verify # Reports in target/test-reports/
```

## Important Notes

- Tests communicate with Bonita Runtime via HTTP
- Target only non-production environments
- Process .bar files must be in `src/test/resources/processes/`
- Each test class should extend `AbstractProcessTest`

## Documentation References

- [Bonita Test Toolkit Official Docs](https://documentation.bonitasoft.com/test-toolkit/latest/process-testing-overview)
- [Quick Start Guide](https://documentation.bonitasoft.com/test-toolkit/latest/quick-start)
