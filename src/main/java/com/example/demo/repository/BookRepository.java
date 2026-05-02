public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b JOIN b.author a")
    List<Book> fetchBooksWithAuthors();
}