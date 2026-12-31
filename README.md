# Video Game Store API

Video Game store API that processes requests received from the customer side.

## Description of the Project
This application uses a SpringBoot architecture that connects to a database in MySQL Workbench. While running,
a user can register for a profile and browse products. Users with admin privileges can make updates to the database
while other roles are restricted.


## Features

- POST ("/register") - Registers new users.
- POST ("/login") - Authenticates a user and returns a JWT token.
- GET ("/products") - Retrieves products with various filters.
- GET ("/products/{id}) - Retrieves products by ID.
- POST ("/products") - Allows authorized users (Admin) to create products.
- PUT ("/products/{id}") - Allows authorized users (Admin) to update products.
- DELETE ("/products/{id}") - Allows authorized users (Admin) to delete products.
- GET ("/categories") - Retrieves all categories
- GET ("/categories/{id}) - Retrieves a category by ID.
- GET ("/categories/{categoryId}/products") - Retrieves products within a category.
- POST ("/categories") - Allows authorized users (Admin) to create a category.
- PUT ("/{categoryId}") - Allows authorized users (Admin) to update a category.
- DELETE ("/{categoryId}") - Allows authorized users (Admin) to delete a category.
- `BONUS` GET ("/profile") - Retrieves a user profile (once authenticated)
- `BONUS` PUT ("/profile") - Updates a user profile (once authenticated)


## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- As an admin, I want to update product categories so that the website accurately reflects what is available to the customers.
- As a user, I want to update my existing profile so that changes are saved to my profile.
- As a user, I want to view my profile so that I can verify the information is correct.
- As a shopper, I want product filters to return the correct results, so that I can find products that match my needs.
- As an administrator, I want stock changes to persist when I update a product, so that inventory remains accurate.
- As a user, I want to retrieve a category by ID, so that I can view its details.
- As an administrator, I want to create a product category, so that products can be organized in the store.
- As an admin, I want to delete product categories so that the website accurately reflects what is available to the customers.
- As a user, I want to see all available products organized by category so I can navigate the site easier.

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/ECommerceApplication.java`.
5. Right-click inside the file and choose Run 'ECommerceApplication.main()'.

### Data and configuration
- Data needed to run project: [`create_database_videogamestore.sql`](database/create_database_videogamestore.sql)

## Technologies Used

- Java 17
- IntelliJ IDEA

## Demo
![Main menu](images/menu.png)

![One feature in action](images/feature.png)
![Unit test](images/test_fail.png)

## A piece of code I am proud of

This piece of code I am especially proud of because it gave me a better understanding of Spring Security. I learned how
I can use an Authentication object to identify the logged-in user and then retrieve their profile info. This makes sure
only the authorized user can make changes to accounts while blocking others.

```java
@PutMapping("")
 @PreAuthorize("isAuthenticated()")
    public Profile update(Authentication authentication,@RequestBody Profile profile) {
        String username = authentication.getName();

        User user = userService.getByUserName(username);
        Profile existing = profileService.getProfileById(user.getId());
     if (existing == null){
         throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found");
     }
     return profileService.update(user.getId(), profile);

 }
```

## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- Fix Shopping Cart
- Fix Checkout
- Update front end visualization

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- [Spring Security 6 with Spring Boot 3 and JWT Tutorial](https://youtu.be/oQV2WGin0mc?is=LJmvOu4j5G2sbjd0)

## Author
- ***Latel Williams***

[GitHub Profile](github.com/Latelw)
# Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to Ray Maroun for the extensive resources provided for this capstone.
- Thank you to PGH Software Dorm for debugging and working through challenging concepts with me.
