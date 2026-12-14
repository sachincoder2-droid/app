package defpackage;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class F63 {
    public static final C3948ed2 a = new C3948ed2();
    public static final C4216fd2 b = new C4216fd2();

    public static final void a(C1192Ll1 c1192Ll1, JX1 jx1, JN jn, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1579360880);
        AbstractC4242fi3.b(new JM1[]{AbstractC8980xQ0.a.a(c1192Ll1), AndroidCompositionLocals_androidKt.getLocalLifecycleOwner().a(c1192Ll1), AndroidCompositionLocals_androidKt.e.a(c1192Ll1)}, ZF2.f(-52928304, c7639sQ, new C1295Ml1(jx1, jn, i, 0)), c7639sQ, 56);
        BO1 bo1V = c7639sQ.v();
        if (bo1V == null) {
            return;
        }
        bo1V.d = new C7259r01(c1192Ll1, jx1, jn, i, 7);
    }

    public static C7747so2 b() {
        return new C7747so2(null);
    }

    public static final void c(JX1 jx1, JN jn, C7639sQ c7639sQ, int i) {
        C1563Pa1 c1563Pa1;
        c7639sQ.d0(1211832233);
        c7639sQ.c0(1729797275);
        InterfaceC4413gM2 interfaceC4413gM2A = AbstractC8980xQ0.a(c7639sQ);
        if (interfaceC4413gM2A == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        boolean z = interfaceC4413gM2A instanceof InterfaceC2350Wp0;
        P63 p63D = z ? ((InterfaceC2350Wp0) interfaceC4413gM2A).d() : C7391rV.P;
        c7639sQ.c0(-1566358618);
        C7335rH c7335rHA = DQ1.a(C5869lo.class);
        if (z) {
            c1563Pa1 = new C1563Pa1(interfaceC4413gM2A.e(), ((InterfaceC2350Wp0) interfaceC4413gM2A).c(), p63D);
        } else {
            c1563Pa1 = new C1563Pa1(interfaceC4413gM2A.e(), z ? ((InterfaceC2350Wp0) interfaceC4413gM2A).c() : OX.a, z ? ((InterfaceC2350Wp0) interfaceC4413gM2A).d() : C7391rV.P);
        }
        AbstractC2807aM2 abstractC2807aM2J = c1563Pa1.j(c7335rHA);
        c7639sQ.r(false);
        c7639sQ.r(false);
        C5869lo c5869lo = (C5869lo) abstractC2807aM2J;
        c5869lo.d = new WeakReference(jx1);
        jx1.e(c5869lo.c, jn, c7639sQ, (i & 112) | 520);
        BO1 bo1V = c7639sQ.v();
        if (bo1V == null) {
            return;
        }
        bo1V.d = new C1295Ml1(jx1, jn, i, 1);
    }

    public static int d(int i) {
        return AbstractC9316yf3.i(((AbstractC9316yf3.i(i, 200, 2000) + 50) / 100) * 100, 200, 2000);
    }

    public static O60 e(int i) {
        Object obj;
        Object next;
        int iD = d(i);
        Iterator it = O60.k.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((O60) next).a < iD);
        O60 o60 = (O60) next;
        if (o60 == null) {
            o60 = (O60) AbstractC6552oM.R(O60.k);
        }
        List list = O60.k;
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            if (((O60) objPrevious).a <= iD) {
                obj = objPrevious;
                break;
            }
        }
        O60 o61 = (O60) obj;
        if (o61 == null) {
            o61 = (O60) AbstractC6552oM.I(O60.k);
        }
        int i2 = o60.a;
        int i3 = o61.a;
        if (i2 == i3) {
            return new O60(iD, o60.b, o60.c, o60.d, o60.e, o60.f, o60.g, o60.h, o60.i, o60.j);
        }
        double d = ((double) (iD - i3)) / ((double) (i2 - i3));
        return new O60(iD, o61.b, f(d, o61.c, o60.c), f(d, o61.d, o60.d), (int) f(d, o61.e, o60.e), f(d, o61.f, o60.f), o61.g, false, (long) f(d, o61.i, o60.i), (long) f(d, o61.j, o60.j));
    }

    public static final double f(double d, double d2, double d3) {
        return ((d3 - d2) * d) + d2;
    }

    public static final Object g(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C0019Ae0 c0019Ae0 = new C0019Ae0(interfaceC4174fU.h(), interfaceC4174fU, 1);
        return Cc3.f(c0019Ae0, c0019Ae0, interfaceC0555Fi0);
    }
}
