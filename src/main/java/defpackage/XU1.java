package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class XU1 implements ListIterator, TE0 {
    public final /* synthetic */ int O = 0;
    public final Object P;
    public final /* synthetic */ Object Q;

    public XU1(C6333nY0 c6333nY0, int i) {
        this.Q = c6333nY0;
        this.P = ((List) c6333nY0.P).listIterator(AbstractC6552oM.z(i, c6333nY0));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.O) {
            case 0:
                ListIterator listIterator = (ListIterator) this.P;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                return ((ListIterator) this.P).hasPrevious();
            case 1:
                return ((ListIterator) this.P).hasPrevious();
            default:
                return ((C5230jQ1) this.P).O < ((C3196bo2) this.Q).R - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.O) {
            case 0:
                return ((ListIterator) this.P).hasNext();
            case 1:
                return ((ListIterator) this.P).hasNext();
            default:
                return ((C5230jQ1) this.P).O >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                return ((ListIterator) this.P).previous();
            case 1:
                return ((ListIterator) this.P).previous();
            default:
                C5230jQ1 c5230jQ1 = (C5230jQ1) this.P;
                int i = c5230jQ1.O + 1;
                C3196bo2 c3196bo2 = (C3196bo2) this.Q;
                I63.b(i, c3196bo2.R);
                c5230jQ1.O = i;
                return c3196bo2.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.O) {
            case 0:
                return AbstractC6820pM.f((YU1) this.Q) - ((ListIterator) this.P).previousIndex();
            case 1:
                return AbstractC6820pM.f((C6333nY0) this.Q) - ((ListIterator) this.P).previousIndex();
            default:
                return ((C5230jQ1) this.P).O + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.O) {
            case 0:
                return ((ListIterator) this.P).next();
            case 1:
                return ((ListIterator) this.P).next();
            default:
                C5230jQ1 c5230jQ1 = (C5230jQ1) this.P;
                int i = c5230jQ1.O;
                C3196bo2 c3196bo2 = (C3196bo2) this.Q;
                I63.b(i, c3196bo2.R);
                c5230jQ1.O = i - 1;
                return c3196bo2.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.O) {
            case 0:
                return AbstractC6820pM.f((YU1) this.Q) - ((ListIterator) this.P).nextIndex();
            case 1:
                return AbstractC6820pM.f((C6333nY0) this.Q) - ((ListIterator) this.P).nextIndex();
            default:
                return ((C5230jQ1) this.P).O;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                ((ListIterator) this.P).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.O) {
            case 0:
                ((ListIterator) this.P).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }
    }

    public XU1(YU1 yu1, int i) {
        this.Q = yu1;
        this.P = yu1.O.listIterator(AbstractC6552oM.z(i, yu1));
    }

    public XU1(C5230jQ1 c5230jQ1, C3196bo2 c3196bo2) {
        this.P = c5230jQ1;
        this.Q = c3196bo2;
    }
}
