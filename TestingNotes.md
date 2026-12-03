
# Tutorial 8 — Testing Notes

- DigitalProductTest verifies price validation and discount boundaries, while ProductServiceTest checks product operations and missing-product exceptions.

- ProductServiceTest uses Mockito to mock ProductRepository, allowing the service to be tested independently of the in-memory storage implementation.

- ProductService achieved 100% line coverage and 100% method coverage, with no uncovered executable lines reported. However, other classes such as PhysicalProduct and ProductController have lower coverage, so additional tests could improve overall test coverage.
