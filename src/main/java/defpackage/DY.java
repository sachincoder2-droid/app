package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class DY implements Iterator, TE0 {
    public int O = -1;
    public int P;
    public int Q;
    public ZB0 R;
    public int S;
    public final /* synthetic */ EY T;

    public DY(EY ey) {
        this.T = ey;
        int i = AbstractC9316yf3.i(ey.b, 0, ey.a.length());
        this.P = i;
        this.Q = i;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void a() {
        C5911ly1 c5911ly1;
        int i = this.Q;
        if (i < 0) {
            this.O = 0;
            this.R = null;
            return;
        }
        EY ey = this.T;
        int i2 = ey.c;
        if (i2 > 0) {
            int i3 = this.S + 1;
            this.S = i3;
            if (i3 >= i2) {
                this.R = new ZB0(this.P, AbstractC5868ln2.G(ey.a), 1);
                this.Q = -1;
            } else if (i > ey.a.length() && (c5911ly1 = (C5911ly1) ey.d.j(ey.a, Integer.valueOf(this.Q))) != null) {
                int iIntValue = ((Number) c5911ly1.O).intValue();
                int iIntValue2 = ((Number) c5911ly1.P).intValue();
                this.R = AbstractC9316yf3.o(this.P, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.P = i4;
                this.Q = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.R = new ZB0(this.P, AbstractC5868ln2.G(ey.a), 1);
                this.Q = -1;
            }
        } else if (i > ey.a.length()) {
            this.R = new ZB0(this.P, AbstractC5868ln2.G(ey.a), 1);
            this.Q = -1;
        } else {
            int iIntValue3 = ((Number) c5911ly1.O).intValue();
            int iIntValue4 = ((Number) c5911ly1.P).intValue();
            this.R = AbstractC9316yf3.o(this.P, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.P = i5;
            this.Q = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.O = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.O == -1) {
            a();
        }
        return this.O == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.O == -1) {
            a();
        }
        if (this.O == 0) {
            throw new NoSuchElementException();
        }
        ZB0 zb0 = this.R;
        this.R = null;
        this.O = -1;
        return zb0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
