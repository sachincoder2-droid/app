package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2974b0 implements Iterator, TE0 {
    public final /* synthetic */ int O;
    public int P;
    public final Object Q;

    public /* synthetic */ C2974b0(Object obj, int i) {
        this.O = i;
        this.Q = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                return this.P < ((AbstractC3776e0) this.Q).d();
            case 1:
                return this.P < ((Object[]) this.Q).length;
            default:
                return this.P < ((C8263uj2) this.Q).g();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.P;
                this.P = i + 1;
                return ((AbstractC3776e0) this.Q).get(i);
            case 1:
                try {
                    Object[] objArr = (Object[]) this.Q;
                    int i2 = this.P;
                    this.P = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.P--;
                    throw new NoSuchElementException(e.getMessage());
                }
            default:
                int i3 = this.P;
                this.P = i3 + 1;
                return ((C8263uj2) this.Q).h(i3);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
