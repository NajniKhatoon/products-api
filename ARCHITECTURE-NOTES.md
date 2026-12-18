# Layer audit

A — Pass. No controller references or calls a repository.

B — Pass. No service uses HTTP classes such as ResponseEntity or HttpStatus.

C — Fixed. Business logic was moved from CustomerController to CustomerService.

D — Pass. Exceptions are thrown in the service and handled by GlobalExceptionHandler.

E — Pass. Services depend on repository interfaces rather than implementation classes.

F — Pass. Constructor injection is used throughout the application.

G — Pass. Spring beans do not store per-request data in instance fields.

# Architecture rationale

The application uses a three-layer architecture in `uk.ac.westminster.products_api`. `ProductController` handles HTTP only and delegates every call. `ProductService` holds the business rules, such as searching by name and checking a product exists before deleting it. `ProductRepository` is the interface behind which `InMemoryProductRepository` stores the data. `GlobalExceptionHandler` turns `ProductNotFoundException` into a 404 response.

`ProductService` receives a `ProductRepository` through its constructor, never a concrete class, so coupling between the business rules and storage is low. Each class has one job: the controller never touches storage, and the service uses no HTTP classes, which gives high cohesion. The code contains two patterns: Dependency Injection and Repository.

`ProductServiceTest` replaces the repository with a Mockito mock and checks the service's behaviour, including the not-found and never-delete cases. The layer audit above records checks A to G, with one fix: business logic moved from `CustomerController` to `CustomerService`. Figure [n], the class diagram, shows the service pointing at the interface.

Storage is in-memory by design, to keep the focus on object-oriented design. The cost is that data is lost on restart and cannot be shared across several instances. Moving to a database would need a new `ProductRepository` implementation, but no change to `ProductService`.

# Still to do

1. Make POST return 201 and DELETE return 204 (`@ResponseStatus` on `ProductController`), so the code matches the `@Operation` descriptions — by 20 Dec 2026.
2. Draw the sequence diagram for POST /products and save the source and image in `docs/diagrams` — by 21 Dec 2026.
3. Update the class diagram (service, repository interface, exception handler, arrows) and add Swagger screenshots in `docs/images`; rename the `" docs"` folder (leading space) to `docs` — by 22 Dec 2026.