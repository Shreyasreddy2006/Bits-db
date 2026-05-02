# Spring Boot CRUD Application: Authors and Books

## Project Overview

This Spring Boot application manages information for two related entities: **Authors** and **Books**. The application supports creating, reading, and updating records through JSP pages, while using Spring MVC, Spring Data JPA, Hibernate, and a relational database for persistence.

The project demonstrates:

- Entity relationship mapping using JPA annotations
- Repository layer using `JpaRepository`
- Service layer for business logic
- Controller layer for handling web requests
- JSP views using JSTL and Expression Language
- Database initialization with sample records
- Exception handling for integrity violations
- Unit testing using JUnit and Mockito

## Entity Relationship Design

The application uses the following two entities:

### Author

An author represents a person who writes books.

Attributes:

- `id`: Primary key
- `name`: Author name
- `email`: Unique email address
- `country`: Author's country
- `books`: List of books written by the author

### Book

A book represents a publication written by an author.

Attributes:

- `id`: Primary key
- `title`: Book title
- `isbn`: Unique ISBN number
- `genre`: Book genre
- `price`: Book price
- `author`: Author associated with the book

### Relationship

The relationship between the entities is:

- One `Author` can have many `Books`
- Each `Book` belongs to one `Author`

JPA relationship mapping:

```java
@OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
private List<Book> books;

@ManyToOne
@JoinColumn(name = "author_id", nullable = false)
private Author author;
```

## Database Design

JPA automatically creates the required tables using Hibernate.

### Tables

`authors`

- `id`
- `name`
- `email`
- `country`

`books`

- `id`
- `title`
- `isbn`
- `genre`
- `price`
- `author_id`

The `author_id` column in the `books` table is a foreign key referencing the `authors` table.

## Sample Data

The database is populated with sample data when the application starts.

Sample records include:

- 10 authors
- 10 books

This is done using either `data.sql` or a Spring Boot `CommandLineRunner`.

Example:

```java
@Bean
CommandLineRunner loadData(AuthorRepository authorRepository, BookRepository bookRepository) {
    return args -> {
        Author author = new Author("J. K. Rowling", "rowling@example.com", "United Kingdom");
        authorRepository.save(author);

        Book book = new Book("Harry Potter and the Philosopher's Stone", "9780747532699", "Fantasy", 499.00, author);
        bookRepository.save(book);
    };
}
```

## Create Operation

The create operation allows users to add new authors and books through JSP forms.

### JSP Form

A JSP page contains form fields for entering entity details.

Example fields for adding a book:

- Title
- ISBN
- Genre
- Price
- Author selection

### Controller Method

The controller receives the form data using `@ModelAttribute`, passes it to the service layer, and saves the record.

Example:

```java
@PostMapping("/books/save")
public String saveBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
    try {
        bookService.saveBook(book);
        redirectAttributes.addFlashAttribute("success", "Book added successfully");
    } catch (DataIntegrityViolationException ex) {
        redirectAttributes.addFlashAttribute("error", "Book ISBN must be unique");
    }
    return "redirect:/books";
}
```

### Exception Handling

Integrity violations such as duplicate email addresses or duplicate ISBN numbers are handled using `DataIntegrityViolationException`.

## Read Operation

The read operation displays all authors and books in JSP pages.

### Controller Method

The controller fetches data from the service layer and binds it to the model.

Example:

```java
@GetMapping("/books")
public String listBooks(Model model) {
    model.addAttribute("books", bookService.getAllBooks());
    return "books/list";
}
```

### JSP View

The JSP page uses JSTL to display records in a table.

Example:

```jsp
<c:forEach var="book" items="${books}">
    <tr>
        <td>${book.title}</td>
        <td>${book.isbn}</td>
        <td>${book.genre}</td>
        <td>${book.price}</td>
        <td>${book.author.name}</td>
    </tr>
</c:forEach>
```

## Custom Inner Join Query

The repository layer includes a custom query that performs an inner join between authors and books.

Example:

```java
@Query("SELECT b FROM Book b INNER JOIN b.author a")
List<Book> findBooksWithAuthors();
```

This query returns books along with their associated author information.

## Update Operation

The update operation allows users to edit existing author and book records.

### Edit Page

Each record in the list page contains an Edit button. Clicking the button opens a JSP form pre-filled with the existing data.

### Controller Methods

Example:

```java
@GetMapping("/books/edit/{id}")
public String editBook(@PathVariable Long id, Model model) {
    model.addAttribute("book", bookService.getBookById(id));
    model.addAttribute("authors", authorService.getAllAuthors());
    return "books/edit";
}

@PostMapping("/books/update")
public String updateBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
    bookService.saveBook(book);
    redirectAttributes.addFlashAttribute("success", "Book updated successfully");
    return "redirect:/books";
}
```

## Project Structure

Implemented project structure:

```text
library-crud
├── pom.xml
├── src/main/java/com/example/library
│   ├── LibraryApplication.java
│   ├── controller
│   │   ├── AuthorController.java
│   │   ├── BookController.java
│   │   └── HomeController.java
│   ├── entity
│   │   ├── Author.java
│   │   └── Book.java
│   ├── repository
│   │   ├── AuthorRepository.java
│   │   └── BookRepository.java
│   └── service
│       ├── AuthorService.java
│       ├── AuthorServiceImpl.java
│       ├── BookService.java
│       └── BookServiceImpl.java
├── src/main/resources
│   ├── application.properties
│   └── data.sql
├── src/main/webapp
│   ├── WEB-INF/views/authors
│   │   ├── edit.jsp
│   │   ├── form.jsp
│   │   └── list.jsp
│   ├── WEB-INF/views/books
│   │   ├── edit.jsp
│   │   ├── form.jsp
│   │   └── list.jsp
│   └── css/styles.css
└── src/test/java/com/example/library
    ├── repository/BookRepositoryTest.java
    └── service
        ├── AuthorServiceTest.java
        └── BookServiceTest.java
```

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- JSP
- JSTL
- H2 Database
- Maven
- JUnit
- Mockito

## Configuration

The included `application.properties` uses an in-memory H2 database:

```properties
spring.datasource.url=jdbc:h2:mem:librarydb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=true
spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp
```

The H2 console is available at `http://localhost:8080/h2-console`.

## Testing

Unit tests are written for repository and service methods.

### Repository Tests

Repository tests verify:

- Saving authors and books
- Fetching all records
- Updating existing records
- Custom inner join query

Example:

```java
@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void shouldReturnBooksWithAuthors() {
        List<Book> books = bookRepository.findBooksWithAuthors();
        assertNotNull(books);
    }
}
```

### Service Tests

Service tests use Mockito to mock repository dependencies.

Example:

```java
@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void shouldSaveBook() {
        Book book = new Book();
        book.setTitle("Test Book");

        when(bookRepository.save(book)).thenReturn(book);

        Book savedBook = bookService.saveBook(book);

        assertEquals("Test Book", savedBook.getTitle());
        verify(bookRepository).save(book);
    }
}
```

## Screenshots for PDF Submission

The PDF submission should include screenshots of the following pages:

1. Author list page
2. Add author form
3. Edit author form
4. Book list page
5. Add book form
6. Edit book form
7. Successful record creation
8. Successful record update
9. Database table showing sample records
10. Custom join query result page or console output

## Challenges Faced

### Challenge 1: Mapping One-to-Many Relationship

The main challenge was correctly mapping the relationship between authors and books. This was solved by using `@OneToMany` in the `Author` entity and `@ManyToOne` with `@JoinColumn` in the `Book` entity.

### Challenge 2: Handling Duplicate Values

Duplicate email addresses and ISBN numbers can cause database integrity errors. This was handled by adding unique constraints and catching `DataIntegrityViolationException` in the controller.

### Challenge 3: JSP Data Binding

Binding form data to entity objects required correct use of `@ModelAttribute` and matching JSP input names with entity field names.

### Challenge 4: Updating Existing Records

During update operations, the entity ID must be preserved. This was handled by including a hidden ID field in the JSP edit form.

Example:

```jsp
<input type="hidden" name="id" value="${book.id}" />
```

## How to Run the Application

1. Open the project folder.
2. Make sure Java 17 or later and Maven are installed.
3. Run the application:

```bash
mvn spring-boot:run
```

4. Open the application in a browser:

```text
http://localhost:8080
```

5. To run the tests:

```bash
mvn test
```

## Main Features

- Add new authors
- Add new books
- View all authors
- View all books
- Update author details
- Update book details
- Display books with author details using an inner join query
- Handle duplicate email and ISBN errors
- Populate database with 10 sample records in each table

## Conclusion

This project successfully implements a Spring Boot MVC application with two related entities, CRUD-style create, read, and update operations, database integration through JPA, JSP-based views, and unit testing. The application satisfies the assignment requirements and demonstrates layered application development using controller, service, repository, and entity classes.
