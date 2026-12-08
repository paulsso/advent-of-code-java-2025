package aoc.collections;

import java.util.ArrayList;

/**
 * An extension of ArrayList that acts as a factory for a bidirectional iterator.
 */
public class BidirectionalArrayList<E> extends ArrayList<E> {

    private static final long serialVersionUID = 1L;

    /**
     * Factory method to instantiate the custom iterator, starting at index 0.
     *
     * @return A new instance of a bidirectional iterator bound to this list.
     */
    public BidirectionalIterator<E> bidirectionalIterator() {
        return bidirectionalIterator(0);
    }

    /**
     * Factory method to instantiate the custom iterator at a given index.
     * The first call to next() or previous() moves away from this index.
     *
     * @param startIndex the index the iterator starts on
     * @return A new instance of a bidirectional iterator bound to this list.
     */
    public BidirectionalIterator<E> bidirectionalIterator(int startIndex) {
        return new CustomBiDirIterator(startIndex);
    }

    /**
     * Private inner class encapsulating the iteration state.
     * It holds an implicit reference to the enclosing aoc.collections.BidirectionalArrayList instance.
     */
    private class CustomBiDirIterator implements BidirectionalIterator<E> {

        // Internal state mapping to the traversal position
        private int cursor;

        CustomBiDirIterator(int initialCursor) {
            CustomBiDirIterator.this.cursor = initialCursor;
        }

        @Override
        public boolean hasNext() {
            return cursor < BidirectionalArrayList.this.size() - 1 && BidirectionalArrayList.this.size() > 0;
        }

        @Override
        public E next() {
            E e;
            if ( hasNext() ) {
                ++cursor;
                e = BidirectionalArrayList.this.get(cursor);
            } else if ( cursor == BidirectionalArrayList.this.size() - 1 ) {
                cursor = 0;
                e = BidirectionalArrayList.this.get(cursor);
            }
            else {
                throw new ArrayIndexOutOfBoundsException("The array is empty");
            }

            return e;
        }

        @Override
        public boolean hasPrevious() {
            return cursor > 0 && BidirectionalArrayList.this.size() > 0;
        }

        @Override
        public E previous() {
            E e;
            if ( hasPrevious() ) {
                --cursor;
                e = BidirectionalArrayList.this.get(cursor);
            } else if ( cursor == 0 ) {
                cursor = BidirectionalArrayList.this.size() - 1;
                e = BidirectionalArrayList.this.get(cursor);
            }
            else {
                throw new ArrayIndexOutOfBoundsException("The array is empty");
            }
            return e;
        }
    }
}
