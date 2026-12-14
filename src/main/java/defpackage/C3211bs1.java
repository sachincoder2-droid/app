package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: bs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3211bs1 implements InterfaceC4518gk2 {
    public final C7551s50 a;
    public final N60 b;
    public final DU1 c;
    public final EU1 d;
    public final InterfaceC0555Fi0 e;
    public final InterfaceC0659Gi0 f;
    public final WU g;
    public final InterfaceC0035Ai0 h;
    public final InterfaceC0035Ai0 i;
    public final InterfaceC0139Bi0 j;
    public final QU k;
    public final Object l;
    public final HashMap m;
    public final HashMap n;
    public final HashMap o;
    public volatile long p;
    public volatile String q;
    public volatile double r;

    public C3211bs1(C7551s50 c7551s50, DU1 du1, C7194qk0 c7194qk0, C6762p8 c6762p8, C6995q1 c6995q1, C3639dU c3639dU) {
        C7345rJ1 c7345rJ1 = C7345rJ1.a;
        K52 k52 = K52.q0;
        C0653Gg2 c0653Gg2 = C0653Gg2.i0;
        C0800Hr1 c0800Hr1 = C0800Hr1.W;
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        this.a = c7551s50;
        this.b = c7345rJ1;
        this.c = du1;
        this.d = c7194qk0;
        this.e = c6762p8;
        this.f = c6995q1;
        this.g = c3639dU;
        this.h = k52;
        this.i = c0800Hr1;
        this.j = c0653Gg2;
        this.k = executorC8203uX;
        this.l = new Object();
        this.m = new HashMap();
        this.n = new HashMap();
        this.o = new HashMap();
        this.q = "";
        this.r = 1.0d;
    }

    public static final VX b(C3211bs1 c3211bs1, C6932pl2 c6932pl2) {
        VX vxC;
        synchronized (c3211bs1.l) {
            vxC = (VX) c3211bs1.m.get(c6932pl2.a);
            if (vxC == null) {
                vxC = AbstractC5030if3.c(c3211bs1.g, null, new C1423Nr1(c3211bs1, c6932pl2, null), 3);
                c3211bs1.m.put(c6932pl2.a, vxC);
            }
        }
        return vxC;
    }

    public static final void c(C3211bs1 c3211bs1, String str, long j) {
        if (j <= 0) {
            PU1.g("TTS hunter-ondevice unavailable (", str, ")", c3211bs1.j);
            return;
        }
        boolean z = !AbstractC2894ag3.b(c3211bs1.j(), str);
        c3211bs1.p = ((Number) c3211bs1.i.a()).longValue() + j;
        c3211bs1.q = str;
        if (z) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = c3211bs1.j;
            StringBuilder sbL = AbstractC0094Ax.l("TTS hunter-ondevice standing down for ", j / ((long) 1000), "s (", str);
            sbL.append(") - cached lines still play");
            interfaceC0139Bi0.k(sbL.toString());
        }
    }

    public static final C3447ck2 d(C3211bs1 c3211bs1, String str, String str2) {
        C3447ck2 c3447ck2 = (C3447ck2) c3211bs1.e.j(str, str2);
        if (c3447ck2 != null) {
            return c3447ck2;
        }
        ArrayList arrayListI = AbstractC8271ul2.i(str);
        if (arrayListI.size() < 2) {
            return null;
        }
        return c3211bs1.i(str2, arrayListI);
    }

    public static final C3982ek2 e(C3211bs1 c3211bs1, String str) {
        c3211bs1.getClass();
        c3211bs1.j.k("TTS hunter-ondevice unavailable (" + str + ")");
        return new C3982ek2(str);
    }

    public static final boolean f(C3211bs1 c3211bs1, String str) {
        synchronized (c3211bs1.l) {
            Long l = (Long) c3211bs1.n.get(str);
            if (l == null) {
                return false;
            }
            if (((Number) c3211bs1.i.a()).longValue() < l.longValue()) {
                return true;
            }
            c3211bs1.n.remove(str);
            return false;
        }
    }

    public static final VX g(C3211bs1 c3211bs1, String str, S60 s60, String str2, InterfaceC0035Ai0 interfaceC0035Ai0) {
        VX vxC;
        synchronized (c3211bs1.l) {
            vxC = (VX) c3211bs1.o.get(str);
            if (vxC == null) {
                vxC = AbstractC5030if3.c(c3211bs1.g, null, new C2567Yr1(interfaceC0035Ai0, c3211bs1, s60, new Object(), str, str2, null), 3);
                c3211bs1.o.put(str, vxC);
            }
        }
        return vxC;
    }

    public static final C1112Kr1 h(C3211bs1 c3211bs1, String str) {
        c3211bs1.getClass();
        c3211bs1.j.k("TTS hunter-ondevice unavailable (" + str + ")");
        return new C1112Kr1(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC4518gk2
    public final Object a(String str, InterfaceC4174fU interfaceC4174fU) {
        C2671Zr1 c2671Zr1;
        if (interfaceC4174fU instanceof C2671Zr1) {
            c2671Zr1 = (C2671Zr1) interfaceC4174fU;
            int i = c2671Zr1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2671Zr1.T = i - Integer.MIN_VALUE;
            } else {
                c2671Zr1 = new C2671Zr1(this, interfaceC4174fU);
            }
        } else {
            c2671Zr1 = new C2671Zr1(this, interfaceC4174fU);
        }
        Object objH = c2671Zr1.R;
        XU xu = XU.O;
        int i2 = c2671Zr1.T;
        if (i2 == 0) {
            Gg3.i(objH);
            C0881Il2 c0881Il2 = C5592kl2.c;
            C5592kl2 c5592kl2D = B53.d(str);
            c2671Zr1.T = 1;
            objH = AbstractC5030if3.h(this.k, new C1839Rr1(this, c5592kl2D, EZ0.l0, 4000L, null), c2671Zr1);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        InterfaceC1215Lr1 interfaceC1215Lr1 = (InterfaceC1215Lr1) objH;
        if (interfaceC1215Lr1 instanceof C0904Ir1) {
            return ((C0904Ir1) interfaceC1215Lr1).a;
        }
        if (AbstractC2894ag3.b(interfaceC1215Lr1, C1008Jr1.a)) {
            return new C3982ek2("no voice pack on this phone");
        }
        if (interfaceC1215Lr1 instanceof C1112Kr1) {
            return new C3982ek2(((C1112Kr1) interfaceC1215Lr1).a);
        }
        throw new C6288nN();
    }

    public final C3447ck2 i(String str, List list) {
        int size = list.size();
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.e;
        int length = 0;
        if (size == 1) {
            return (C3447ck2) interfaceC0555Fi0.j(list.get(0), str);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3447ck2 c3447ck2 = (C3447ck2) interfaceC0555Fi0.j((String) it.next(), str);
            if (c3447ck2 == null) {
                return null;
            }
            arrayList.add(c3447ck2);
        }
        int i = ((C3447ck2) arrayList.get(0)).b;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((C3447ck2) it2.next()).b != i) {
                    return null;
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            length += ((C3447ck2) it3.next()).a.length;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            byteArrayOutputStream.write(((C3447ck2) it4.next()).a);
        }
        return new C3447ck2(byteArrayOutputStream.toByteArray(), i);
    }

    public final String j() {
        if (((Number) this.i.a()).longValue() < this.p) {
            return this.q;
        }
        return null;
    }
}
