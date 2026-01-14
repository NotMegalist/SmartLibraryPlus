package app;

import dao.BookDao;
import dao.LoanDao;
import dao.StudentDao;
import entity.Book;
import entity.Loan;
import entity.Student;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookDao bookDao = new BookDao();
        StudentDao studentDao = new StudentDao();
        LoanDao loanDao = new LoanDao();

        while (true) {
            System.out.println("\n--- SMART LIBRARY PLUS ---");
            System.out.println("1 - Kitap Ekle");
            System.out.println("2 - Kitapları Listele");
            System.out.println("3 - Öğrenci Ekle");
            System.out.println("4 - Öğrencileri Listele");
            System.out.println("5 - Kitap Ödünç Ver");
            System.out.println("6 - Ödünç Listesini Görüntüle");
            System.out.println("7 - Kitap Geri Teslim Al");
            System.out.println("0 - Çıkış");
            System.out.print("Seçiminiz: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Buffer temizleme

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    System.out.print("Kitap Adı: ");
                    String title = scanner.nextLine();
                    System.out.print("Yazar: ");
                    String author = scanner.nextLine();
                    System.out.print("Yıl: ");
                    int year = scanner.nextInt();
                    Book newBook = new Book(title, author, year);
                    bookDao.save(newBook);
                    System.out.println("Kitap eklendi!");
                    break;

                case 2:
                    List<Book> books = bookDao.getAll();
                    for (Book b : books) {
                        System.out.println(b);
                    }
                    break;

                case 3:
                    System.out.print("Öğrenci Adı: ");
                    String name = scanner.nextLine();
                    System.out.print("Bölüm: ");
                    String dept = scanner.nextLine();
                    Student newStudent = new Student(name, dept);
                    studentDao.save(newStudent);
                    System.out.println("Öğrenci eklendi!");
                    break;

                case 4:
                    List<Student> students = studentDao.getAll();
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 5: // Ödünç Verme İşlemi
                    System.out.print("Öğrenci ID: ");
                    Long sId = scanner.nextLong();
                    System.out.print("Kitap ID: ");
                    Long bId = scanner.nextLong();

                    Book bookToBorrow = bookDao.getById(bId);
                    Student studentBorrowing = studentDao.getById(sId);

                    if (bookToBorrow != null && studentBorrowing != null) {
                        if (bookToBorrow.getStatus() == Book.Status.AVAILABLE) {
                            Loan newLoan = new Loan(studentBorrowing, bookToBorrow, LocalDate.now());
                            loanDao.save(newLoan); // Önce Loan kaydet

                            bookToBorrow.setStatus(Book.Status.BORROWED);
                            bookDao.update(bookToBorrow); // Kitap durumunu güncelle
                            System.out.println("Kitap ödünç verildi!");
                        } else {
                            System.out.println("HATA: Kitap zaten ödünçte!");
                        }
                    } else {
                        System.out.println("HATA: Öğrenci veya Kitap bulunamadı.");
                    }
                    break;

                case 6:
                    List<Loan> loans = loanDao.getAll();
                    for (Loan l : loans) {
                        System.out.println("Ödünç ID: " + l.getId() +
                                " | Öğrenci: " + l.getStudent().getName() +
                                " | Kitap: " + l.getBook().getTitle() +
                                " | Tarih: " + l.getBorrowDate() +
                                " | İade: " + (l.getReturnDate() != null ? l.getReturnDate() : "Teslim Edilmedi"));
                    }
                    break;

                case 7: // İade Alma İşlemi
                    System.out.print("Teslim Alınacak Kitap ID: ");
                    Long returnBookId = scanner.nextLong();

                    // Mantık: Kitap ID'sinden aktif Loan'ı bulmak gerek.
                    // Basitlik adına tüm loanları gezip o kitaba ait ve returnDate'i null olanı buluyoruz.
                    List<Loan> activeLoans = loanDao.getAll();
                    Loan targetLoan = null;

                    for(Loan l : activeLoans) {
                        if(l.getBook().getId().equals(returnBookId) && l.getReturnDate() == null) {
                            targetLoan = l;
                            break;
                        }
                    }

                    if (targetLoan != null) {
                        targetLoan.setReturnDate(LocalDate.now());
                        loanDao.update(targetLoan);

                        Book returnedBook = targetLoan.getBook();
                        returnedBook.setStatus(Book.Status.AVAILABLE);
                        bookDao.update(returnedBook);
                        System.out.println("Kitap başarıyla teslim alındı.");
                    } else {
                        System.out.println("Bu kitaba ait aktif bir ödünç kaydı bulunamadı.");
                    }
                    break;
            }
        }
    }
}