package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class J23 extends AbstractC8214uZ2 {
    public int P;
    public final int Q;
    public final /* synthetic */ X23 R;

    public J23(X23 x23) {
        super(2);
        this.R = x23;
        this.P = 0;
        this.Q = x23.g();
    }

    @Override // defpackage.AbstractC8214uZ2
    public final byte a() {
        int i = this.P;
        if (i >= this.Q) {
            throw new NoSuchElementException();
        }
        this.P = i + 1;
        return this.R.e(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P < this.Q;
    }
}
