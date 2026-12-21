import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // ==========================================
        // 1. Create Products
        // ==========================================

        Book book1 = new Book(
                "B101",
                "Java Mastery",
                500,
                "Tim"
        );

        Book book2 = new Book(
                "B102",
                "DSA in Java",
                800,
                "Karan"
        );

        Electronics laptop = new Electronics(
                "E101",
                "Laptop",
                75000,
                "ASUS"
        );

        Electronics keyboard = new Electronics(
                "E102",
                "Keyboard",
                1500,
                "Logitech"
        );


        // ==========================================
        // 2. Generic Repositories
        // ==========================================

        Repository<Book> bookRepository = new Repository<>();
        Repository<Electronics> electronicRepository = new Repository<>();

        bookRepository.add(book1);
        bookRepository.add(book2);

        electronicRepository.add(laptop);
        electronicRepository.add(keyboard);

        System.out.println("Book Repository:");
        StoreUtils.printAnything(bookRepository.getAll());

        System.out.println();

        System.out.println("Electronic Repository:");
        StoreUtils.printAnything(electronicRepository.getAll());

        System.out.println();


        // ==========================================
        // 3. Repository operations
        // ==========================================

        System.out.println("Find B101:");

        Product found = bookRepository.findById("B101");

        System.out.println(found);

        System.out.println();

        System.out.println("Book count:");
        System.out.println(bookRepository.size());

        System.out.println();

        System.out.println("Removing B102:");

        boolean removed = bookRepository.removeById("B102");

        System.out.println("Removed: " + removed);
        System.out.println("Book count: " + bookRepository.size());

        System.out.println();


        // ==========================================
        // 4. Create mixed Product list
        // ==========================================

        List<Product> products = new ArrayList<>();

        products.add(book1);
        products.add(book2);
        products.add(laptop);
        products.add(keyboard);


        // ==========================================
        // 5. Comparable
        // Natural ordering = price ascending
        // ==========================================

        Collections.sort(products);

        System.out.println("Natural ordering - Price ascending:");

        StoreUtils.printAnything(products);

        System.out.println();


        // ==========================================
        // 6. Comparator
        // Name ASC
        // Price DESC
        // ID ASC
        // ==========================================

        Comparator<Product> comparator =
                SortUtils.getMultiProductComparator();

        products.sort(comparator);

        System.out.println("Custom ordering:");

        StoreUtils.printAnything(products);

        System.out.println();


        // ==========================================
        // 7. PECS
        // Dog/Animal style relationship:
        //
        // List<Book> → Product destination
        // ==========================================

        List<Book> books = new ArrayList<>();

        books.add(book1);
        books.add(book2);

        List<Product> productDestination =
                new ArrayList<>();

        StoreUtils.copyProducts(
                books,
                productDestination
        );

        System.out.println("Copied books:");

        StoreUtils.printAnything(productDestination);

        System.out.println();


        // ==========================================
        // 8. Product → Object
        // ? super T
        // ==========================================

        List<Object> objectDestination =
                new ArrayList<>();

        StoreUtils.copyProducts(
                products,
                objectDestination
        );

        System.out.println("Copied to Object list:");

        StoreUtils.printAnything(objectDestination);

        System.out.println();


        // ==========================================
        // 9. Generic varargs
        // ==========================================

        List<Product> varargDestination =
                new ArrayList<>();

        StoreUtils.addProducts(
                varargDestination,
                book1,
                laptop,
                keyboard
        );

        System.out.println("Products added using varargs:");

        StoreUtils.printAnything(varargDestination);

        System.out.println();


        // ==========================================
        // 10. Generic Interface
        // Product → String
        // ==========================================

        Converter<Product, String> converter =
                new ConverterImpl<>(
                        product -> product.toString()
                );

        System.out.println("Converted product:");

        System.out.println(
                converter.convert(book1)
        );

        System.out.println();


        // ==========================================
        // 11. Generic Box
        // ==========================================

        Box<Book> bookBox =
                new Box<>(book1);

        System.out.println("Box value:");

        System.out.println(bookBox.getValue());

        System.out.println();


        // ==========================================
        // 12. Runtime type inspection
        // ==========================================

        Class<Book> bookType = Book.class;

        System.out.println(
                "Is box value a Book? "
                        + bookType.isInstance(bookBox.getValue())
        );

        System.out.println(
                "Is laptop a Book? "
                        + bookType.isInstance(laptop)
        );
    }
}