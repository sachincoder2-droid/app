package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: q13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6999q13 extends C3250c13 implements ListIterator {
    public final /* synthetic */ C7802t13 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6999q13(C7802t13 c7802t13) {
        super(c7802t13);
        this.S = c7802t13;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C7802t13 c7802t13 = this.S;
        boolean zIsEmpty = c7802t13.isEmpty();
        a();
        ((ListIterator) this.P).add(obj);
        c7802t13.T.R++;
        if (zIsEmpty) {
            c7802t13.d();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.P).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.P).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.P).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.P).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.P).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6999q13(C7802t13 c7802t13, int i) {
        super(c7802t13, ((List) c7802t13.P).listIterator(i));
        this.S = c7802t13;
    }
}
