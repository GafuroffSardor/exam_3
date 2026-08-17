package vazifa1;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

public class MyArrayList<T> implements Iterable<T> {
        private Object[] elements;
        public int size = 0;


        public MyArrayList(int initialCapacity) {
            this.elements = new Object[initialCapacity];
        }

        public MyArrayList() {
            this(10);
        }

        public void grow() {
            int newCapacity = elements.length + elements.length / 2 + 1;
            elements = Arrays.copyOf(elements, newCapacity);
        }

        public boolean add(T element) {
            if (size == elements.length) {
                grow();
            }
            elements[size++] = element;
            return true;
        }

        public void remove(int index) {
            checkIndex(index);
            for (int i = 0; i < size - 1; i++) {
                elements[i] = elements[i + 1];
            }
            elements[size - 1] = null;
            size--;
        }

        public void remove(Object element) {
            for (int i = 0; i < size; i++) {
                if (elements[i].equals(element)) {
                    remove(i);
                    return;
                }
            }
        }

        public void checkIndex(int index) throws IndexOutOfBoundsException {

            if (index < 0 || index > size) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);

            }
        }

        public int size() {
            return size;
        }

        @SuppressWarnings("unchecked")
        public T get(int index) {
            checkIndex(index);
            return (T) elements[index];
        }

        @SuppressWarnings("unchecked")
        public T get(Object element) throws ElementNotFoundException {
            for (int i = 0; i < size; i++) {
                if (element.equals(elements[i])) {
                    return (T) elements[i];
                }
            }
            throw new ElementNotFoundException("Element not found");
        }

        @SuppressWarnings("unchecked")
        public T set(int index, T element) {
            checkIndex(index);
            T oldElement = (T) elements[index];
            elements[index] = element;
            return oldElement;
        }


    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(elements, size));
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        Iterable.super.forEach(action);
    }

    @Override
    public Spliterator<T> spliterator() {
        return Iterable.super.spliterator();
    }
}





