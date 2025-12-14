//Часть 1: Односвязный список

class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList<T> {
    protected Node<T> head;
    private int size;

    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    //добавление в начало
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    //добавление в конец
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    //удаление первого
    public void removeFirst() {
        if (head == null) return;

        head = head.next;
        size--;
    }

    //удаление последнего
    public void removeLast() {
        if (head == null) return;

        if (head.next == null) {
            head = null;
        } else {
            Node<T> current = head;
            while (current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }
        size--;
    }

    //удаление элемента по значению
    public void remove(T data) {
        if (head == null) return;

        if (head.data.equals(data)) {
            removeFirst();
            return;
        }

        Node<T> current = head;
        while (current.next != null && !current.next.data.equals(data)) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
            size--;
        }
    }

    //проверка наличия элемента
    public boolean contains(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    //возврат размера списка
    public int size() {
        return size;
    }

    //проверка на пустоту
    public boolean isEmpty() {
        return size == 0;
    }

    //вывод всех элементов
    public void display() {
        Node<T> current = head;
        System.out.print("SinglyLinkedList: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    //очистка списка
    public void clear() {
        head = null;
        size = 0;
    }
}

//Часть 2: Двусвязный список

class DoublyNode<T> {
    T data;
    DoublyNode<T> prev;
    DoublyNode<T> next;

    DoublyNode(T data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class DoublyLinkedList<T> extends SinglyLinkedList<T> {
    private DoublyNode<T> head;
    private DoublyNode<T> tail;
    private int size;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public void addFirst(T data) {
        DoublyNode<T> newNode = new DoublyNode<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    @Override
    public void addLast(T data) {
        DoublyNode<T> newNode = new DoublyNode<>(data);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    @Override
    public void removeFirst() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    @Override
    public void removeLast() {
        if (tail == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }

    @Override
    public void remove(T data) {
        if (head == null) return;

        if (head.data.equals(data)) {
            removeFirst();
            return;
        }

        if (tail.data.equals(data)) {
            removeLast();
            return;
        }

        DoublyNode<T> current = head;
        while (current != null && !current.data.equals(data)) {
            current = current.next;
        }

        if (current != null) {
            current.prev.next = current.next;
            if (current.next != null) {
                current.next.prev = current.prev;
            }
            size--;
        }
    }

    @Override
    public boolean contains(T data) {
        DoublyNode<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void display() {
        DoublyNode<T> current = head;
        System.out.print("DoublyLinkedList: null <- ");
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println(" -> null");
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    //вставка элемента по индексу
    public void add(int index, T data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Неверный индекс: " + index);
        }

        if (index == 0) {
            addFirst(data);
        } else if (index == size) {
            addLast(data);
        } else {
            DoublyNode<T> newNode = new DoublyNode<>(data);
            DoublyNode<T> current = head;

            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }

            newNode.next = current.next;
            newNode.prev = current;
            current.next.prev = newNode;
            current.next = newNode;

            size++;
        }
    }

    //удаление элемента по индексу
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Неверный иднекс: " + index);
        }

        if (index == 0) {
            removeFirst();
        } else if (index == size - 1) {
            removeLast();
        } else {
            DoublyNode<T> current = head;

            for (int i = 0; i < index; i++) {
                current = current.next;
            }

            current.prev.next = current.next;
            current.next.prev = current.prev;

            size--;
        }
    }

    //получение элемента по индексу
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Неверный иднекс " + index);
        }

        DoublyNode<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    //вывод элементов в обратном порядке
    public void displayReverse() {
        DoublyNode<T> current = tail;
        System.out.print("DoublyLinkedList (ревёрснутый): null <- ");
        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null) {
                System.out.print(" <-> ");
            }
            current = current.prev;
        }
        System.out.println(" -> null");
    }

    //получение первого элемента
    public T getFirst() {
        if (head == null) {
            throw new IllegalStateException("Список пуст");
        }
        return head.data;
    }

    //получение последнего элемента
    public T getLast() {
        if (tail == null) {
            throw new IllegalStateException("Список пуст");
        }
        return tail.data;
    }
}

// Часть 3: Циклический список: односвязный

class CircularLinkedList<T> extends SinglyLinkedList<T> {
    private Node<T> tail;
    private int size;

    public CircularLinkedList() {
        this.tail = null;
        this.size = 0;
    }

    @Override
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);

        if (tail == null) {
            newNode.next = newNode;
            tail = newNode;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
        }
        size++;
    }

    @Override
    public void addLast(T data) {
        addFirst(data);
        tail = tail.next;
    }

    @Override
    public void removeFirst() {
        if (tail == null) return;

        if (tail.next == tail) {
            tail = null;
        } else {
            tail.next = tail.next.next;
        }
        size--;
    }

    @Override
    public void removeLast() {
        if (tail == null) return;

        if (tail.next == tail) {
            tail = null;
        } else {
            Node<T> current = tail.next;
            while (current.next != tail) {
                current = current.next;
            }
            current.next = tail.next;
            tail = current;
        }
        size--;
    }

    @Override
    public void remove(T data) {
        if (tail == null) return;

        if (tail.next == tail && tail.data.equals(data)) {
            tail = null;
            size--;
            return;
        }

        Node<T> current = tail;
        while (current.next != tail && !current.next.data.equals(data)) {
            current = current.next;
        }

        if (current.next.data.equals(data)) {
            if (current.next == tail) {
                tail = current;
            }
            current.next = current.next.next;
            size--;
        }
    }

    @Override
    public boolean contains(T data) {
        if (tail == null) return false;

        Node<T> current = tail.next;
        do {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        } while (current != tail.next);

        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void display() {
        if (tail == null) {
            System.out.println("CircularLinkedList: пустой");
            return;
        }

        Node<T> current = tail.next;
        System.out.print("CircularLinkedList: ");
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != tail.next);
        System.out.println("(вернуться к началу)");
    }

    @Override
    public void clear() {
        tail = null;
        size = 0;
    }

    //циклический сдвиг списка
    public void rotate() {
        if (tail != null) {
            tail = tail.next;
        }
    }

    //проверка наличия цикла
    public boolean findCycle() {
        return tail != null;
    }

    //поиск элемента с учетом циклической природы
    public Node<T> find(T data) {
        if (tail == null) return null;

        Node<T> current = tail.next;
        do {
            if (current.data.equals(data)) {
                return current;
            }
            current = current.next;
        } while (current != tail.next);

        return null;
    }

    //разделение списка на два равных циклических списка
    public CircularLinkedList<T>[] splitIntoTwo() {
        @SuppressWarnings("непроверяемое")
        CircularLinkedList<T>[] result = new CircularLinkedList[2];
        result[0] = new CircularLinkedList<>();
        result[1] = new CircularLinkedList<>();

        if (size < 2) {
            if (size == 1) {
                result[0].addLast(tail.next.data);
            }
            return result;
        }

        int mid = size / 2;
        Node<T> current = tail.next;

        //первая половина
        for (int i = 0; i < mid; i++) {
            result[0].addLast(current.data);
            current = current.next;
        }

        //вторая половина
        for (int i = mid; i < size; i++) {
            result[1].addLast(current.data);
            current = current.next;
        }

        return result;
    }
}


public class Main {
    public static void main(String[] args) {
        System.out.println("SinglyLinkedList");
        SinglyLinkedList<Integer> singlyList = new SinglyLinkedList<>();
        singlyList.addFirst(22);
        singlyList.addFirst(141);
        singlyList.addFirst(42);
        singlyList.addLast(139);
        singlyList.addLast(58);
        singlyList.display();
        System.out.println("Размер: " + singlyList.size());
        System.out.println("Проверка наличия элемента 22: " + singlyList.contains(22));
        singlyList.remove(42);
        singlyList.display();

        System.out.println("\nDoublyLinkedList");
        DoublyLinkedList<String> doublyList = new DoublyLinkedList<>();
        doublyList.addFirst("C");
        doublyList.addFirst("B");
        doublyList.addFirst("A");
        doublyList.addLast("D");
        doublyList.addLast("E");
        doublyList.display();
        doublyList.displayReverse();
        doublyList.add(2, "X");
        doublyList.display();
        System.out.println("Элемент с индексом 3: " + doublyList.get(3));
        doublyList.remove(2);
        doublyList.display();
        System.out.println("ПЕрвый: " + doublyList.getFirst());
        System.out.println("Последний: " + doublyList.getLast());

        System.out.println("\nCircularLinkedList");
        CircularLinkedList<Character> circularList = new CircularLinkedList<>();
        circularList.addLast('A');
        circularList.addLast('B');
        circularList.addLast('C');
        circularList.addLast('D');
        circularList.addLast('E');
        circularList.display();
        System.out.println("Ищем цикл: " + circularList.findCycle());
        System.out.println("Ищем 'C': " + (circularList.find('C') != null));

        System.out.println("После сдвига:");
        circularList.rotate();
        circularList.display();

        System.out.println("\nРазделение списка на два равных циклических списка:");
        CircularLinkedList<Character>[] splitLists = circularList.splitIntoTwo();
        System.out.println("Первая половина:");
        splitLists[0].display();
        System.out.println("Вторая половина:");
        splitLists[1].display();
    }
}