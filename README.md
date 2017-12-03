# Design Linked List in Java

This integer list uses doubly linked nodes and two permanent boundary nodes. Even an empty list has a head linked to a tail, so inserting the first value and deleting the last value use the same pointer updates as edits in the middle.

Indices start at zero. An invalid get returns -1. An invalid insertion or deletion leaves the list unchanged. Inserting at the current size appends the value.

## Operations and Big O complexity

| Operation | Behavior | Worst-case time |
| --- | --- | --- |
| get(i) | Read the value at index i | O(n) |
| addAtHead(value), addAtTail(value) | Insert at either end | O(1) |
| addAtIndex(i, value) | Insert before index i, or append at the size | O(n) |
| deleteAtIndex(i) | Remove the node at index i | O(n) |

For a valid existing index i in a list of n elements, traversal takes O(1 + min(i, n − 1 − i)) time because it starts at the nearer end. Once the node is located, changing its links takes O(1) time. Appending by index and rejecting invalid indices also take O(1) time. The list uses O(n + 1) total space, and each operation uses O(1) additional space.

## Run

```sh
javac MyLinkedList.java
java MyLinkedList
```

The example builds 10, 20, 30 and reads index 1. It then deletes that node and reads index 1 again.

```text
20
30
```
