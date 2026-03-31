package my.practice;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Main {
    static void main() {
        List<Book> books = BookArray.books;
        List<String> after2015 = books.stream()
                .filter(b -> b.getDate() >= 2015)
                .map(b -> b.getTitle().toUpperCase())
                .sorted(Comparator.comparing(String::toUpperCase))
                .limit(3)
                .toList();
        System.out.println(after2015);


        List<Book> taggedBooks = BookArray.booksWithTags;
        List<String> task2 = taggedBooks.stream()
                .flatMap(b -> b.getTags().stream())
                .distinct()
                .sorted(Comparator.comparing(String::toUpperCase))
                .toList();
        System.out.println(task2);


        Map<String, Long> tagFrequency  = taggedBooks.stream()
                .flatMap(b -> b.getTags().stream())
                .collect(Collectors.groupingBy(String::toUpperCase, Collectors.counting()));
        System.out.println(tagFrequency);


        List<String> sortedBykey = tagFrequency
                .entrySet()
                .stream()
                .map(Map.Entry::getKey)
                .sorted(Comparator
                        .<String,String>comparing(String::toUpperCase, Comparator.naturalOrder()))
                .toList();
        System.out.println(sortedBykey);


        List<String> topTags = tagFrequency
                .entrySet()
                .stream()
                .sorted(Comparator.<Map.Entry<String,Long>,Long>
                                comparing(Map.Entry::getValue, Comparator.reverseOrder())
                        .thenComparing(Map.Entry::getKey, Comparator.naturalOrder()))
                .limit(10)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(topTags);

        List<Sale> saleList = SaleArray.saleList;
        Map<String, Integer> saleMap = saleList
                .stream()
                .collect(Collectors.toMap(Sale::getProductName, Sale::getSum, Integer::sum));
        System.out.println(saleMap);

        Comparator<String> comprator = (k1, k2) -> {
            int result = saleMap.get(k1).compareTo(saleMap.get(k2));
            if (result == 0) {
                result = k1.compareTo(k2);
            }
            return result;
        };
        TreeMap<String, Integer> sortedTreeSaleMap = new TreeMap<>(comprator);
        sortedTreeSaleMap.putAll(saleMap);
        System.out.println(sortedTreeSaleMap + "\n\n\n\n\n\n\n\n\n\n");
        Map<String, Long> emailToTransactions = saleList
                .stream()
                .collect(Collectors.groupingBy(Sale::getCustomerEmail, Collectors.counting()));
        emailToTransactions.forEach((k, v) -> {
            if(v > 1) System.out.println(k);
        });

        List<Result> resultList = List.of(new Success(), new Failure(),
                new Success(), new Failure(), new Success(), new Success());
        long successes = resultList.stream().filter(r -> r instanceof Success).count();
        long failures = resultList.stream().filter(r -> r instanceof Failure).count();
        System.out.println(successes + "   " +  failures);
        List<String> failMessages = resultList.stream().filter( r -> r instanceof Failure).map(Result::result).toList();
        System.out.println(failMessages);

        Map<Boolean, List<Book>> recentVsOld = BookArray.books
                .stream()
                .collect(Collectors.partitioningBy(b -> b.getDate() > 2015));
        recentVsOld.forEach((k, v) -> {
            if(k == true) System.out.println("Recent: " + v);
            else System.out.println("Old: " + v);
        });


    }
}
