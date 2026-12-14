package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: tM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7894tM2 implements InterfaceC1657Py {
    public final Set O;
    public final TI2 R;
    public final InterfaceC1657Py S;
    public final C8162uM2 U;
    public final HashMap P = new HashMap();
    public final HashMap Q = new HashMap();
    public final C2311Wf1 T = new C2311Wf1(this, 1);

    public C7894tM2(InterfaceC1657Py interfaceC1657Py, HashSet hashSet, TI2 ti2, O2 o2) {
        this.S = interfaceC1657Py;
        this.R = ti2;
        this.O = hashSet;
        this.U = new C8162uM2(interfaceC1657Py.k(), o2);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.Q.put((NI2) it.next(), Boolean.FALSE);
        }
    }

    public static void o(C8555vp2 c8555vp2, SX sx, C6750p52 c6750p52) {
        c8555vp2.e();
        try {
            AbstractC3672db3.d();
            c8555vp2.b();
            c8555vp2.m.f(sx, new RunnableC7216qp2(c8555vp2, 1));
        } catch (RX unused) {
            Iterator it = c6750p52.e.iterator();
            while (it.hasNext()) {
                ((InterfaceC6214n52) it.next()).a();
            }
        }
    }

    public static SX p(NI2 ni2) {
        List listB = ni2 instanceof C9653zw0 ? ni2.l.b() : Collections.unmodifiableList(ni2.l.f.a);
        Re3.f(null, listB.size() <= 1);
        if (listB.size() == 1) {
            return (SX) listB.get(0);
        }
        return null;
    }

    @Override // defpackage.InterfaceC1657Py
    public final void d(NI2 ni2) {
        SX sxP;
        AbstractC3672db3.d();
        C8555vp2 c8555vp2Q = q(ni2);
        c8555vp2Q.e();
        if (r(ni2) && (sxP = p(ni2)) != null) {
            o(c8555vp2Q, sxP, ni2.l);
        }
    }

    @Override // defpackage.InterfaceC1657Py
    public final void e(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.InterfaceC1657Py
    public final void f(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.InterfaceC1657Py
    public final boolean g() {
        return false;
    }

    @Override // defpackage.InterfaceC1657Py
    public final InterfaceC1449Ny h() {
        return this.S.h();
    }

    @Override // defpackage.InterfaceC1657Py
    public final void i(NI2 ni2) {
        AbstractC3672db3.d();
        if (r(ni2)) {
            return;
        }
        this.Q.put(ni2, Boolean.TRUE);
        SX sxP = p(ni2);
        if (sxP != null) {
            o(q(ni2), sxP, ni2.l);
        }
    }

    @Override // defpackage.InterfaceC1657Py
    public final InterfaceC0168Bp1 j() {
        return this.S.j();
    }

    @Override // defpackage.InterfaceC1657Py
    public final InterfaceC0202By k() {
        return this.U;
    }

    @Override // defpackage.InterfaceC1657Py
    public final void l(NI2 ni2) {
        AbstractC3672db3.d();
        if (r(ni2)) {
            this.Q.put(ni2, Boolean.FALSE);
            C8555vp2 c8555vp2Q = q(ni2);
            AbstractC3672db3.d();
            c8555vp2Q.b();
            c8555vp2Q.d();
        }
    }

    @Override // defpackage.InterfaceC1657Py
    public final void n(NI2 ni2) {
        AbstractC3672db3.d();
        if (r(ni2)) {
            C8555vp2 c8555vp2Q = q(ni2);
            SX sxP = p(ni2);
            if (sxP != null) {
                o(c8555vp2Q, sxP, ni2.l);
                return;
            }
            AbstractC3672db3.d();
            c8555vp2Q.b();
            c8555vp2Q.d();
        }
    }

    public final C8555vp2 q(NI2 ni2) {
        C8555vp2 c8555vp2 = (C8555vp2) this.P.get(ni2);
        Objects.requireNonNull(c8555vp2);
        return c8555vp2;
    }

    public final boolean r(NI2 ni2) {
        Boolean bool = (Boolean) this.Q.get(ni2);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }
}
