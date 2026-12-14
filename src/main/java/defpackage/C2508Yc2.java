package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: Yc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2508Yc2 implements Iterable, TE0 {
    public int P;
    public int R;
    public int S;
    public boolean T;
    public int U;
    public HashMap W;
    public C1495Oj1 X;
    public int[] O = new int[0];
    public Object[] Q = new Object[0];
    public ArrayList V = new ArrayList();

    public final int d(C5695l9 c5695l9) {
        if (!(!this.T)) {
            AbstractC5255jW2.c("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c5695l9.a()) {
            return c5695l9.a;
        }
        Se3.d("Anchor refers to a group that was removed");
        throw null;
    }

    public final void e() {
        this.W = new HashMap();
    }

    public final C2404Xc2 f() {
        if (this.T) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.S++;
        return new C2404Xc2(this);
    }

    public final C2878ad2 h() {
        if (!(!this.T)) {
            AbstractC5255jW2.c("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (!(this.S <= 0)) {
            AbstractC5255jW2.c("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.T = true;
        this.U++;
        return new C2878ad2(this);
    }

    public final boolean i(C5695l9 c5695l9) {
        if (c5695l9.a()) {
            int iE = AbstractC9264yU0.E(c5695l9.a, this.P, this.V);
            if (iE >= 0 && AbstractC2894ag3.b(this.V.get(iE), c5695l9)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C3457cn0(this, 0, this.P);
    }
}
