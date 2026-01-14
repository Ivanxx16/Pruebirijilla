public class RouteManager<T extends Package<?>> implements IContainer<T> {

    private Node<T> head;
    private Node<T> tail;
    private Node<T> current;

    public RouteManager() {
        head = null;
        tail = null;
        current = null;
    }

    public void add(T element) {
        Node<T> newNode = new Node<>(element);
        if (head == null) {
            head = newNode;
            tail = newNode;
            current = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public boolean remove(T element) {
        if (head == null) {
            return false;
        }

        Node<T> temp = head;
        while (temp != null) {
            if (temp.data.equals(element)) {
                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                } else {
                    head = temp.next;
                }

                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                } else {
                    tail = temp.prev;
                }

                if (current == temp) {
                    current = (temp.next != null) ? temp.next : temp.prev;
                }

                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public T get(String id) {
        Node<T> temp = head;
        while (temp != null) {
            if (temp.data.getId().equals(id)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public void moveNext() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Movido a siguiente punto");
        }
    }

    public void movePrev() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Retorno a punto previo");
        }
    }

    public T getCurrent() {
        return current != null ? current.data : null;
    }
}