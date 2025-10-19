# Testing Strategy for Spring Modulith Application

## Overview
This document outlines the testing strategy for the Spring Modulith application, which consists of several modules:
- Order
- Payment
- Inventory
- Email
- Exception
- Eventpublication
- Eventaction

## Testing Approach

### Unit Tests
Unit tests verify the functionality of individual components in isolation, using mocks for dependencies.

Target classes:
- Service classes in each module
- Repository implementations
- Event handlers
- Utility classes

### Integration Tests
Integration tests verify the interaction between components within a module or between modules. We use Spring Modulith's `@ApplicationModuleTest` to test these interactions.

Types of integration tests:
1. **Module-specific tests** - Test functionality within a single module
2. **Cross-module tests** - Test interactions between modules, especially via events

### Testing Patterns for Spring Modulith

1. **Direct API Testing**
   - Test public APIs of modules directly

2. **Event Publication Testing**
   - Publish events using `ApplicationEventPublisher` 
   - Verify events are received by handlers
   - Use `Scenario` to wait for specific events

3. **Module Boundary Testing**
   - Use `@ApplicationModuleTest` with appropriate bootstrap modes:
     - `DIRECT_DEPENDENCIES` - For testing a module with its direct dependencies
     - `ALL_DEPENDENCIES` - For testing a module with all its transitive dependencies
     - `STANDALONE` - For testing a module in isolation

## Test Implementation Plan

### Email Module
- Test email sending functionality
- Test event listeners for EmailDto events

### Eventaction Module
- Test action handling
- Test event listeners

### Eventpublication Module
- Extend existing tests for event publishing
- Test event completion logic

### Exception Module
- Test exception handling
- Test custom ModulithException

### Inventory Module
- Test InventoryService implementation
- Test repository interactions
- Test integration with Order module

### Order Module
- Complete OrderIntegrationTest
- Complete OrderInventoryIntegrationTest
- Test OrderService and OrderEventService

### Payment Module
- Test PaymentEventService
- Test payment processing
- Test integration with Order module

## Test Execution
All tests should be run as part of the CI/CD pipeline to ensure code quality and prevent regressions.
