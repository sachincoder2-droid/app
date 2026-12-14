package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: o42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6477o42 {
    public final AbstractC2902ai1 a;
    public final boolean b;
    public final HI0 c;
    public final C5137j42 d;
    public boolean e;
    public C6477o42 f;
    public final int g;

    public C6477o42(AbstractC2902ai1 abstractC2902ai1, boolean z, HI0 hi0, C5137j42 c5137j42) {
        this.a = abstractC2902ai1;
        this.b = z;
        this.c = hi0;
        this.d = c5137j42;
        this.g = hi0.P;
    }

    public static /* synthetic */ List h(C6477o42 c6477o42, boolean z, int i) {
        boolean z2 = (i & 1) != 0 ? !c6477o42.b : false;
        if ((i & 2) != 0) {
            z = false;
        }
        return c6477o42.g(z2, z, false);
    }

    public final C6477o42 a(C6058mW1 c6058mW1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C5137j42 c5137j42 = new C5137j42();
        c5137j42.P = false;
        c5137j42.Q = false;
        interfaceC0139Bi0.k(c5137j42);
        C6477o42 c6477o42 = new C6477o42(new C6209n42(interfaceC0139Bi0), false, new HI0(true, this.g + (c6058mW1 != null ? 1000000000 : 2000000000)), c5137j42);
        c6477o42.e = true;
        c6477o42.f = this;
        return c6477o42;
    }

    public final void b(HI0 hi0, ArrayList arrayList, boolean z) {
        C8266uk1 c8266uk1U = hi0.u();
        int i = c8266uk1U.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1U.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if (hi1.E() && (z || !hi1.u0)) {
                    if (hi1.k0.f(8)) {
                        arrayList.add(Nh3.c(hi1, this.b));
                    } else {
                        b(hi1, arrayList, z);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final AbstractC0472En1 c() {
        if (this.e) {
            C6477o42 c6477o42J = j();
            if (c6477o42J != null) {
                return c6477o42J.c();
            }
            return null;
        }
        InterfaceC4458gY interfaceC4458gYF = Nh3.f(this.c);
        if (interfaceC4458gYF == null) {
            interfaceC4458gYF = this.a;
        }
        return S03.f(interfaceC4458gYF, 8);
    }

    public final void d(List list) {
        List listP = p(false, false);
        int size = listP.size();
        for (int i = 0; i < size; i++) {
            C6477o42 c6477o42 = (C6477o42) listP.get(i);
            if (c6477o42.m()) {
                list.add(c6477o42);
            } else if (!c6477o42.d.Q) {
                c6477o42.d(list);
            }
        }
    }

    public final C6298nP1 e() {
        AbstractC0472En1 abstractC0472En1C = c();
        if (abstractC0472En1C != null) {
            if (!abstractC0472En1C.Z0().a0) {
                abstractC0472En1C = null;
            }
            if (abstractC0472En1C != null) {
                return Sg3.f(abstractC0472En1C).P(abstractC0472En1C, true);
            }
        }
        return C6298nP1.e;
    }

    public final C6298nP1 f() {
        AbstractC0472En1 abstractC0472En1C = c();
        if (abstractC0472En1C != null) {
            if (!abstractC0472En1C.Z0().a0) {
                abstractC0472En1C = null;
            }
            if (abstractC0472En1C != null) {
                return Sg3.e(abstractC0472En1C);
            }
        }
        return C6298nP1.e;
    }

    public final List g(boolean z, boolean z2, boolean z3) {
        if (!z && this.d.Q) {
            return Q50.O;
        }
        if (!m()) {
            return p(z2, z3);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final C5137j42 i() {
        boolean zM = m();
        C5137j42 c5137j42 = this.d;
        if (!zM) {
            return c5137j42;
        }
        c5137j42.getClass();
        C5137j42 c5137j43 = new C5137j42();
        c5137j43.P = c5137j42.P;
        c5137j43.Q = c5137j42.Q;
        c5137j43.O.putAll(c5137j42.O);
        o(c5137j43);
        return c5137j43;
    }

    public final C6477o42 j() {
        HI0 hi0S;
        C6477o42 c6477o42 = this.f;
        if (c6477o42 != null) {
            return c6477o42;
        }
        HI0 hi0 = this.c;
        boolean z = this.b;
        if (!z) {
            hi0S = null;
            break;
        }
        hi0S = hi0.s();
        while (true) {
            if (hi0S == null) {
                hi0S = null;
                break;
            }
            C5137j42 c5137j42O = hi0S.o();
            boolean z2 = false;
            if (c5137j42O != null && c5137j42O.P) {
                z2 = true;
            }
            if (z2) {
                break;
            }
            hi0S = hi0S.s();
        }
        if (hi0S == null) {
            for (HI0 hi0S2 = hi0.s(); hi0S2 != null; hi0S2 = hi0S2.s()) {
                if (hi0S2.k0.f(8)) {
                    hi0S = hi0S2;
                }
            }
            hi0S = null;
        }
        if (hi0S == null) {
            return null;
        }
        return Nh3.c(hi0S, z);
    }

    public final List k() {
        return h(this, true, 4);
    }

    public final C5137j42 l() {
        return this.d;
    }

    public final boolean m() {
        return this.b && this.d.P;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public final boolean n() {
        if (this.e || !k().isEmpty()) {
            return false;
        }
        HI0 hi0S = this.c.s();
        while (hi0S != null) {
            C5137j42 c5137j42O = hi0S.o();
            if (Boolean.valueOf(c5137j42O != null && c5137j42O.P).booleanValue()) {
                if (hi0S == null) {
                    return true;
                }
                return false;
            }
            hi0S = hi0S.s();
        }
        hi0S = null;
        if (hi0S == null) {
            return true;
        }
        return false;
    }

    public final void o(C5137j42 c5137j42) {
        if (this.d.Q) {
            return;
        }
        List listP = p(false, false);
        int size = listP.size();
        for (int i = 0; i < size; i++) {
            C6477o42 c6477o42 = (C6477o42) listP.get(i);
            if (!c6477o42.m()) {
                for (Map.Entry entry : c6477o42.d.O.entrySet()) {
                    C8352v42 c8352v42 = (C8352v42) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = c5137j42.O;
                    Object objJ = c8352v42.b.j(linkedHashMap.get(c8352v42), value);
                    if (objJ != null) {
                        linkedHashMap.put(c8352v42, objJ);
                    }
                }
                c6477o42.o(c5137j42);
            }
        }
    }

    public final List p(boolean z, boolean z2) {
        if (this.e) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList();
        b(this.c, arrayList, z2);
        if (z) {
            C8352v42 c8352v42 = C7548s42.s;
            C5137j42 c5137j42 = this.d;
            C6058mW1 c6058mW1 = (C6058mW1) Mh3.c(c5137j42, c8352v42);
            if (c6058mW1 != null && c5137j42.P && (!arrayList.isEmpty())) {
                arrayList.add(a(c6058mW1, new C8006tm1(c6058mW1, 24)));
            }
            C8352v42 c8352v43 = C7548s42.a;
            LinkedHashMap linkedHashMap = c5137j42.O;
            if (linkedHashMap.containsKey(c8352v43) && (!arrayList.isEmpty()) && c5137j42.P) {
                Object obj = linkedHashMap.get(c8352v43);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                String str = list != null ? (String) AbstractC6552oM.K(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new BY0(str, 28)));
                }
            }
        }
        return arrayList;
    }
}
