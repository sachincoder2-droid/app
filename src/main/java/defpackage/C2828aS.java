package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: aS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2828aS implements X42 {
    public final AtomicReference a;

    public C2828aS(X42 x42) {
        this.a = new AtomicReference(x42);
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        X42 x42 = (X42) this.a.getAndSet(null);
        if (x42 != null) {
            return x42.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
