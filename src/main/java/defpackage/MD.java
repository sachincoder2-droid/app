package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class MD extends B22 {
    public final C2053Tt S;
    public final /* synthetic */ AtomicReferenceArray T;

    public MD(long j, MD md, C2053Tt c2053Tt, int i) {
        super(j, md, i);
        this.S = c2053Tt;
        this.T = new AtomicReferenceArray(AbstractC2261Vt.b * 2);
    }

    @Override // defpackage.B22
    public final int g() {
        return AbstractC2261Vt.b;
    }

    @Override // defpackage.B22
    public final void h(int i, PU pu) {
        C2053Tt c2053Tt;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        C6288nN c6288nNJ;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        C6288nN c6288nNJ2;
        int i2 = AbstractC2261Vt.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object obj = this.T.get(i * 2);
        while (true) {
            Object objL = l(i);
            boolean z2 = objL instanceof XP2;
            c2053Tt = this.S;
            if (z2 || (objL instanceof YP2)) {
                if (k(i, objL, z ? AbstractC2261Vt.j : AbstractC2261Vt.k)) {
                    n(i, null);
                    m(i, !z);
                    if (!z || (interfaceC0139Bi0 = c2053Tt.P) == null || (c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, obj, null)) == null) {
                        return;
                    }
                    AbstractC6327nW2.d(pu, c6288nNJ);
                    return;
                }
            } else {
                if (objL == AbstractC2261Vt.j || objL == AbstractC2261Vt.k) {
                    break;
                }
                if (objL != AbstractC2261Vt.g && objL != AbstractC2261Vt.f) {
                    if (objL == AbstractC2261Vt.i || objL == AbstractC2261Vt.d || objL == AbstractC2261Vt.l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objL).toString());
                }
            }
        }
        n(i, null);
        if (!z || (interfaceC0139Bi1 = c2053Tt.P) == null || (c6288nNJ2 = AbstractC4088f83.j(interfaceC0139Bi1, obj, null)) == null) {
            return;
        }
        AbstractC6327nW2.d(pu, c6288nNJ2);
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.T;
        int i2 = (i * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
            if (atomicReferenceArray.get(i2) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object l(int i) {
        return this.T.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            this.S.L((this.Q * ((long) AbstractC2261Vt.b)) + ((long) i));
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.T.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.T.set((i * 2) + 1, obj);
    }
}
