@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private double price;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

    // getters & setters
}