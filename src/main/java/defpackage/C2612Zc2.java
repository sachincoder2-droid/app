package defpackage;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: Zc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2612Zc2 implements Iterable, TE0 {
    public final C2508Yc2 O;
    public final int P;
    public final int Q;

    public C2612Zc2(C2508Yc2 c2508Yc2, int i, int i2) {
        this.O = c2508Yc2;
        this.P = i;
        this.Q = i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i;
        ArrayList arrayList;
        int iE;
        C2508Yc2 c2508Yc2 = this.O;
        if (c2508Yc2.U != this.Q) {
            throw new ConcurrentModificationException();
        }
        HashMap map = c2508Yc2.W;
        C5695l9 c5695l9 = null;
        int i2 = this.P;
        if (map != null) {
            if (!(!c2508Yc2.T)) {
                AbstractC5255jW2.c("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i2 >= 0 && i2 < (i = c2508Yc2.P) && (iE = AbstractC9264yU0.E(i2, i, (arrayList = c2508Yc2.V))) >= 0) {
                c5695l9 = (C5695l9) arrayList.get(iE);
            }
            if (c5695l9 != null) {
            }
        }
        return new C3457cn0(c2508Yc2, i2 + 1, AbstractC9264yU0.s(i2, c2508Yc2.O) + i2);
    }
}
