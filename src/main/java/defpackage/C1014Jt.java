package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1014Jt extends AbstractC4044f0 {
    public final /* synthetic */ int Q = 1;
    public final Object R;

    public C1014Jt(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.R = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.Q) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.O;
                this.O = i + 1;
                return ((Object[]) this.R)[i];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.O++;
                return this.R;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.Q) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i = this.O - 1;
                this.O = i;
                return ((Object[]) this.R)[i];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.O--;
                return this.R;
        }
    }

    public C1014Jt(Object obj, int i) {
        super(i, 1);
        this.R = obj;
    }
}
