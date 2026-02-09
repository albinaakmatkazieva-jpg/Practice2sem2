import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("*** Unique Integers ***");
        List<Integer> nums = Arrays.asList(1, 2, 2, 3, 4, 4, 4, 5);
        HashSet<Integer> unique = new HashSet<>(nums);
        System.out.println("Unique values: "+ unique);
        System.out.println("");

        System.out.println("*** Check Membership ***");
        HashSet<String> allowedUsers = new HashSet<>();
        allowedUsers.add("Altynai");
        allowedUsers.add("Adel");
        allowedUsers.add("Brian");
        allowedUsers.add("Oliver");
        System.out.println("Input name to check: ");
        String input = scanner.next();
        if (allowedUsers.contains(input)){
            System.out.println("Access granted");
        }else{
            System.out.println("Access denied");
        }
        System.out.println("");

        System.out.println("*** Set Size & Emptiness ***");
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);
        System.out.println(set);
        System.out.println("Size: " + set.size());
        set.clear();
        System.out.println("Empty: " + set.isEmpty());
        System.out.println("");

        System.out.println("*** Remove Elements ***");
        HashSet<String> names = new HashSet<>();
        names.add("Aiperi");
        names.add("Kanykei");
        names.add("Myskal");
        names.add("Saikal");
        names.add("Malike");
        System.out.println("Before: " + names);
        boolean removed = names.remove("Aiperi");
        System.out.println("Remove Aiperi? "+ removed);
        System.out.println("After: "+ names);
        System.out.println("");

        System.out.println("*** Bulk Add (addAll) ***");
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        set1.add(1);
        set1.add(2);
        set1.add(3);

        set2.add(4);
        set2.add(5);
        set2.add(6);

        set1.addAll(set2);
        System.out.println(set1);
        System.out.println("");

        System.out.println("*** Bulk Remove (removeAll) ***");
        HashSet<Integer> seta = new HashSet<>();
        HashSet<Integer> setb = new HashSet<>();

        seta.add(1);
        seta.add(2);
        seta.add(3);
        seta.add(4);

        setb.add(2);
        setb.add(3);
        setb.add(5);
        setb.add(6);

        System.out.println(seta);
        System.out.println(setb);
        seta.removeAll(setb);
        System.out.println(seta);
        System.out.println("");

        System.out.println("*** Retain Common (retainAll) ***");
        HashSet<Integer> setx = new HashSet<>();
        HashSet<Integer> sety = new HashSet<>();

        setx.add(1);
        setx.add(2);
        setx.add(3);
        setx.add(4);

        sety.add(2);
        sety.add(3);
        sety.add(5);
        sety.add(6);

        System.out.println(setx);
        System.out.println(sety);
        setx.retainAll(sety);
        System.out.println(setx);
        System.out.println("");

        System.out.println("*** Contains All (containsAll) ***");
        HashSet<Integer> setc = new HashSet<>();
        HashSet<Integer> setd = new HashSet<>();

        setc.add(1);
        setc.add(2);
        setc.add(3);
        setc.add(4);

        setd.add(2);
        setd.add(3);
        setd.add(1);
        setd.add(4);

        if(setc.containsAll(setd)){
            System.out.println("Set A contains all elements from Set B");
        }else{
            System.out.println("Set A does not contain all elements from Set B");
        }
        System.out.println("");

        System.out.println("*** Deduplicate Words ***");
        System.out.println("Enter a sentence: ");
        String sent = scanner.next();
        String [] words = sent.split(" ");
        HashSet<String> uWords = new HashSet<>(Arrays.asList());

        for (String word : words){
            uWords.add(word);
        }
        System.out.println(" Unique words: ");
        for (String word : uWords){
            System.out.println(word + " ");
        }
        System.out.println("");

        System.out.println("*** Case-Insensitive Unique Words ***");
        List<String> words2 = Arrays.asList("Apple", "apple", "APPLE", "Banana", "BANANA", "banana", "Kiwi");
        HashSet<String> normalized =new HashSet<>();
        for (String w : words2){
            normalized.add(w.toLowerCase());
        }
        System.out.println("Unique (case-insensitive): " +normalized);
        System.out.println("");

        System.out.println("*** Basic Offer/Peek/Poll ***");
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(10);
        q.offer(20);
        q.offer(30);
        System.out.println("peek: "+q.peek());
        while (!q.isEmpty()){
            System.out.println("poll: " + q.poll());
        }
        System.out.println("");

        System.out.println("*** Stack Behavior ***");
        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");
        while( !stack.isEmpty()){
            System.out.println("pop: " +stack.pop());
        }
        System.out.println("");

        System.out.println("*** Add First/Last ***");
        ArrayDeque<Integer> d1 = new ArrayDeque<>();
        d1.addLast(2);
        d1.addLast(3);
        d1.addFirst(1);
        d1.addLast(4);
        d1.addFirst(0);
        System.out.println("Deque order: ");
        for (int x : d1){
            System.out.print(x+" ");
        }
        System.out.println("");

        System.out.println("*** Offer First/Last Return Value ***");
        ArrayDeque<Integer> d2 = new ArrayDeque<>();
        boolean r1 = d2.offerFirst(100);
        boolean r2 = d2.offerLast(200);
        boolean r3 = d2.offerFirst(50);
        System.out.println("OfferFirst(100): "+ r1);
        System.out.println("OfferLast(200): "+ r2);
        System.out.println("OfferFirst(50): "+ r3);
        System.out.println("Deque: " + d2);
        System.out.println("");

        System.out.println("*** Peek Variants ***");
        ArrayDeque<String> d3 = new ArrayDeque<>();
        d3.add("A");
        d3.add("B");
        d3.add("C");
        System.out.println("Peek: " +d3.peek());
        System.out.println("PeekFirst: " +d3.peekFirst());
        System.out.println("PeekLast: " +d3.peekLast());
        d3.clear();
        System.out.println("After Clear -> Peek: " +d3.peek());
        System.out.println("After Clear -> PeekFirst: " +d3.peekFirst());
        System.out.println("After Clear -> PeekLast: " +d3.peekLast());
        System.out.println("");

        System.out.println("*** Poll Variants ***");
        ArrayDeque<Integer> d4 = new ArrayDeque<>();
        d4.add(1);
        d4.add(2);
        d4.add(3);
        d4.add(4);
        System.out.println("Poll: " + d4.poll());
        System.out.println("PollFirst: " + d4.pollFirst());
        System.out.println("PollLast: " + d4.pollLast());
        System.out.println("PollLast: " + d4.pollLast());
        System.out.println("Poll on empty: " + d4.poll());
        System.out.println("");

        System.out.println("*** Remove First/Last Occurrence ***");
        ArrayDeque<String> d5 = new ArrayDeque(Arrays.asList("a", "b", "c", "b","a"));
        System.out.println("Start: "+d5);
        d5.removeFirstOccurrence("b");
        System.out.println("After removal first occurrence(b): "+d5);
        d5.removeLastOccurrence("a");
        System.out.println("After removal last occurrence(a): "+d5);
        System.out.println("");

        System.out.println("*** IsEmpty & Size ***");
        ArrayDeque<Integer> d6 = new ArrayDeque<>();
        System.out.println("Size: " + d6.size() + "is empty"+ d6.isEmpty());
        d6.add(7);
        System.out.println("After add -> size: " + d6.size() + "is empty"+ d6.isEmpty());
        d6.add(8);
        System.out.println("After add -> size: " + d6.size() + "is empty"+ d6.isEmpty());
        d6.poll();
        System.out.println("After poll -> size: " + d6.size() + "is empty"+ d6.isEmpty());
        d6.poll();
        System.out.println("After poll -> size: " + d6.size() + "is empty"+ d6.isEmpty());
        System.out.println("");

        System.out.println("*** Clear Deque ***");
        ArrayDeque<String> d7 = new ArrayDeque<>();
        d7.add("X");
        d7.add("Y");
        d7.add("Z");
        System.out.println("Before clear: " + d7);
        d7.clear();
        System.out.println("After clear: " + d7);
        System.out.println("peek after clear: " + d7.peek());
        System.out.println("isEmpty after clear: " + d7.isEmpty());
        System.out.println("");

        System.out.println("*** Palindrome check (Deque) ***");
        String s = "madam";
        ArrayDeque<Character> chars = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            chars.addLast(s.charAt(i));
        }
        boolean palindrome = true;
        while (chars.size() > 1) {
            char front = chars.pollFirst();
            char back = chars.pollLast();
            if (front != back) {
                palindrome = false;
                break;
            }
        }
        System.out.println(s + " palindrome? " + palindrome);
        System.out.println("");

        System.out.println("*** Task Scheduler System ***");
        ArrayDeque<String> tasks = new ArrayDeque<>();
        String task1 = "Send report";
        boolean high1 = true;
        if (high1) tasks.addFirst(task1); else tasks.addLast(task1);
        String task2 = "Reply to emails";
        boolean high2 = false;
        if (high2) tasks.addFirst(task2); else tasks.addLast(task2);
        String task3 = "Fix urgent bug";
        boolean high3 = true;
        if (high3) tasks.addFirst(task3); else tasks.addLast(task3);
        String task4 = "Team meeting notes";
        boolean high4 = false;
        if (high4) tasks.addFirst(task4); else tasks.addLast(task4);
        System.out.println("Tasks in deque (front -> back): " + tasks);
        while (!tasks.isEmpty()) {
            String next = tasks.pollFirst(); // process from front
            System.out.println("Processing: " + next + " | remaining: " + tasks);
        }
        System.out.println("All tasks processed.");
    }
}
