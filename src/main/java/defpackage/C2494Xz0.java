package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: Xz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2494Xz0 implements Iterable, TE0 {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ C2494Xz0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                return new B30((Iterator) ((InterfaceC0035Ai0) this.P).a());
            default:
                return ((X42) this.P).iterator();
        }
    }
}
