package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: z53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9430z53 extends AbstractC8214uZ2 {
    public final L53 P;
    public AbstractC8214uZ2 Q;

    public C9430z53(Q53 q53) {
        super(2);
        this.P = new L53(q53);
        this.Q = b();
    }

    @Override // defpackage.AbstractC8214uZ2
    public final byte a() {
        AbstractC8214uZ2 abstractC8214uZ2 = this.Q;
        if (abstractC8214uZ2 == null) {
            throw new NoSuchElementException();
        }
        byte bA = abstractC8214uZ2.a();
        if (!this.Q.hasNext()) {
            this.Q = b();
        }
        return bA;
    }

    public final J23 b() {
        L53 l53 = this.P;
        if (l53.hasNext()) {
            return new J23(l53.next());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Q != null;
    }
}
