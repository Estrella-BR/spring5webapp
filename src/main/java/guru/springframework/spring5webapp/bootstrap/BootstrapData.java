package guru.springframework.spring5webapp.bootstrap;

import guru.springframework.spring5webapp.domain.Author;
import guru.springframework.spring5webapp.domain.Book;
import guru.springframework.spring5webapp.domain.Publisher;
import guru.springframework.spring5webapp.repositories.AuthorRepository;
import guru.springframework.spring5webapp.repositories.BookRepository;
import guru.springframework.spring5webapp.repositories.PublisherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;

    public BootstrapData(AuthorRepository authorRepository, BookRepository bookRepository, PublisherRepository publisherRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.publisherRepository = publisherRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Author aiden = new Author();
        aiden.setFirstName("Aiden");
        aiden.setLastName("Evans");

        Book ddd = new Book();
        ddd.setTitle("Domain Driven Desing");
        ddd.setIsbn("1234");

        Author lucas = new Author();
        lucas.setFirstName("Lucas");
        lucas.setLastName("Lowel");

        Book orv = new Book();
        orv.setTitle("Omniscient Readers Viewpoint");
        orv.setIsbn("4567");

        Publisher p = new Publisher();
        p.setAddress("Valencia");
        p.setCity("Burjassot");
        p.setState("ASD");
        p.setPublisherName("Pip");
        p.setZip("Idk");

        //Guardamos los objetos creados
        Author aidenSaved = authorRepository.save(aiden);
        Book dddSaved = bookRepository.save(ddd);
        Author lucasSaved = authorRepository.save(lucas);
        Book orvSaved = bookRepository.save(orv);
        Publisher pSaved = publisherRepository.save(p);

        //Asignamos los libros al autor
        aidenSaved.getBooks().add(dddSaved);
        lucasSaved.getBooks().add(orvSaved);

        //Asignar autor a libros
        dddSaved.getAuthors().add(aidenSaved);
        orvSaved.getAuthors().add(lucasSaved);
        //Asignamos editorial a libros
        dddSaved.setPublisher(pSaved);
        orvSaved.setPublisher(pSaved);

        //Como se añade la relacion, volvemos a guardar
        authorRepository.save(lucasSaved);
        authorRepository.save(aidenSaved);
        bookRepository.save(dddSaved);
        bookRepository.save(orvSaved);

        System.out.println("In bootstrap");
        System.out.println("Author count: " + authorRepository.count());
        System.out.println("Book count: " + bookRepository.count());
        System.out.println("Publisher count: " + publisherRepository.count());

    }
}

