package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class JN implements InterfaceC0555Fi0, InterfaceC0659Gi0, InterfaceC0763Hi0, InterfaceC0867Ii0, InterfaceC0971Ji0, InterfaceC0347Di0 {
    public final int O;
    public final boolean P;
    public Object Q;
    public BO1 R;
    public ArrayList S;

    public JN(Object obj, boolean z, int i) {
        this.O = i;
        this.P = z;
        this.Q = obj;
    }

    public final Object c(Boolean bool, Object obj, Object obj2, Object obj3, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(this.O);
        l(c7639sQ);
        int iE = c7639sQ.g(this) ? ZF2.e(2, 4) : ZF2.e(1, 4);
        Object obj4 = this.Q;
        ZF2.d(6, obj4);
        Object objG = ((InterfaceC0867Ii0) obj4).g(bool, obj, obj2, obj3, c7639sQ, Integer.valueOf(i | iE));
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(this, bool, obj, obj2, obj3, i, 2);
        }
        return objG;
    }

    @Override // defpackage.InterfaceC0971Ji0
    public final /* bridge */ /* synthetic */ Object d(String str, String str2, Integer num, Boolean bool, Boolean bool2, Object obj, Object obj2) {
        return h(str, str2, num, bool, bool2, (C7639sQ) obj, ((Number) obj2).intValue());
    }

    public final Object e(Object obj, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(this.O);
        l(c7639sQ);
        int iE = c7639sQ.g(this) ? ZF2.e(2, 1) : ZF2.e(1, 1);
        Object obj2 = this.Q;
        ZF2.d(3, obj2);
        Object objI = ((InterfaceC0659Gi0) obj2).i(obj, c7639sQ, Integer.valueOf(iE | i));
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(this, obj, i, 12);
        }
        return objI;
    }

    public final Object f(Object obj, Object obj2, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(this.O);
        l(c7639sQ);
        int iE = c7639sQ.g(this) ? ZF2.e(2, 2) : ZF2.e(1, 2);
        Object obj3 = this.Q;
        ZF2.d(4, obj3);
        Object objQ = ((InterfaceC0763Hi0) obj3).q(obj, obj2, c7639sQ, Integer.valueOf(iE | i));
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1(this, obj, obj2, i, 13);
        }
        return objQ;
    }

    @Override // defpackage.InterfaceC0867Ii0
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return c((Boolean) obj, obj2, obj3, obj4, (C7639sQ) obj5, ((Number) obj6).intValue());
    }

    public final Object h(String str, String str2, Integer num, Boolean bool, Boolean bool2, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(this.O);
        l(c7639sQ);
        int iE = c7639sQ.g(this) ? ZF2.e(2, 5) : ZF2.e(1, 5);
        Object obj = this.Q;
        ZF2.d(7, obj);
        Object objD = ((InterfaceC0971Ji0) obj).d(str, str2, num, bool, bool2, c7639sQ, Integer.valueOf(i | iE));
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5665l3(this, str, str2, num, bool, bool2, i, 5);
        }
        return objD;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final /* bridge */ /* synthetic */ Object i(Object obj, Object obj2, Object obj3) {
        return e(obj, (C7639sQ) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        int iIntValue = ((Number) obj2).intValue();
        c7639sQ.d0(this.O);
        l(c7639sQ);
        int iE = iIntValue | (c7639sQ.g(this) ? ZF2.e(2, 0) : ZF2.e(1, 0));
        Object obj3 = this.Q;
        ZF2.d(2, obj3);
        Object objJ = ((InterfaceC0555Fi0) obj3).j(c7639sQ, Integer.valueOf(iE));
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            ZF2.d(2, this);
            bo1V.d = this;
        }
        return objJ;
    }

    public final void l(C7639sQ c7639sQ) {
        BO1 bo1C;
        if (!this.P || (bo1C = c7639sQ.C()) == null) {
            return;
        }
        c7639sQ.getClass();
        bo1C.a |= 1;
        if (ZF2.n(this.R, bo1C)) {
            this.R = bo1C;
            return;
        }
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.S = arrayList2;
            arrayList2.add(bo1C);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (ZF2.n((BO1) arrayList.get(i), bo1C)) {
                arrayList.set(i, bo1C);
                return;
            }
        }
        arrayList.add(bo1C);
    }

    public final void m(HH0 hh0) {
        if (AbstractC2894ag3.b(this.Q, hh0)) {
            return;
        }
        boolean z = this.Q == null;
        this.Q = hh0;
        if (z || !this.P) {
            return;
        }
        BO1 bo1 = this.R;
        if (bo1 != null) {
            C8979xQ c8979xQ = bo1.b;
            if (c8979xQ != null) {
                c8979xQ.q(bo1, null);
            }
            this.R = null;
        }
        ArrayList arrayList = this.S;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                BO1 bo2 = (BO1) arrayList.get(i);
                C8979xQ c8979xQ2 = bo2.b;
                if (c8979xQ2 != null) {
                    c8979xQ2.q(bo2, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final /* bridge */ /* synthetic */ Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        return f(obj, obj2, (C7639sQ) obj3, ((Number) obj4).intValue());
    }
}
