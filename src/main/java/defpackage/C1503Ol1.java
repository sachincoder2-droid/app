package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Ol1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1503Ol1 {
    public final ReentrantLock a = new ReentrantLock(true);
    public final C2544Yl2 b;
    public final C2544Yl2 c;
    public boolean d;
    public final ZN1 e;
    public final ZN1 f;
    public final AbstractC8274um1 g;
    public final /* synthetic */ C3454cm1 h;

    public C1503Ol1(C3454cm1 c3454cm1, AbstractC8274um1 abstractC8274um1) {
        this.h = c3454cm1;
        C2544Yl2 c2544Yl2A = U63.a(Q50.O);
        this.b = c2544Yl2A;
        C2544Yl2 c2544Yl2A2 = U63.a(V50.O);
        this.c = c2544Yl2A2;
        this.e = new ZN1(c2544Yl2A);
        this.f = new ZN1(c2544Yl2A2);
        this.g = abstractC8274um1;
    }

    public final void a(C1192Ll1 c1192Ll1) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            C2544Yl2 c2544Yl2 = this.b;
            ArrayList arrayListD0 = AbstractC6552oM.d0(c1192Ll1, (Collection) c2544Yl2.getValue());
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayListD0);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(C1192Ll1 c1192Ll1) {
        C1711Ql1 c1711Ql1;
        C4145fM2 c4145fM2;
        C3454cm1 c3454cm1 = this.h;
        boolean zB = AbstractC2894ag3.b(c3454cm1.z.get(c1192Ll1), Boolean.TRUE);
        C2544Yl2 c2544Yl2 = this.c;
        c2544Yl2.j(null, B52.d((Set) c2544Yl2.getValue(), c1192Ll1));
        c3454cm1.z.remove(c1192Ll1);
        C8791wi c8791wi = c3454cm1.g;
        boolean zContains = c8791wi.contains(c1192Ll1);
        C2544Yl2 c2544Yl3 = c3454cm1.i;
        if (zContains) {
            if (this.d) {
                return;
            }
            c3454cm1.s();
            ArrayList arrayList = new ArrayList(c8791wi);
            C2544Yl2 c2544Yl4 = c3454cm1.h;
            c2544Yl4.getClass();
            c2544Yl4.j(null, arrayList);
            ArrayList arrayListP = c3454cm1.p();
            c2544Yl3.getClass();
            c2544Yl3.j(null, arrayListP);
            return;
        }
        c3454cm1.r(c1192Ll1);
        if (c1192Ll1.V.d.a(EnumC3344cN0.Q)) {
            c1192Ll1.h(EnumC3344cN0.O);
        }
        boolean z = c8791wi instanceof Collection;
        String str = c1192Ll1.T;
        if (!z || !c8791wi.isEmpty()) {
            Iterator it = c8791wi.iterator();
            while (it.hasNext()) {
                if (AbstractC2894ag3.b(((C1192Ll1) it.next()).T, str)) {
                }
            }
            if (!zB && (c1711Ql1 = c3454cm1.p) != null && (c4145fM2 = (C4145fM2) c1711Ql1.b.remove(str)) != null) {
                c4145fM2.a();
            }
        } else if (!zB) {
            c4145fM2.a();
        }
        c3454cm1.s();
        ArrayList arrayListP2 = c3454cm1.p();
        c2544Yl3.getClass();
        c2544Yl3.j(null, arrayListP2);
    }

    public final void c(C1192Ll1 c1192Ll1, boolean z) {
        C3454cm1 c3454cm1 = this.h;
        AbstractC8274um1 abstractC8274um1B = c3454cm1.v.b(c1192Ll1.P.O);
        if (!abstractC8274um1B.equals(this.g)) {
            ((C1503Ol1) c3454cm1.w.get(abstractC8274um1B)).c(c1192Ll1, z);
            return;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = c3454cm1.y;
        if (interfaceC0139Bi0 != null) {
            interfaceC0139Bi0.k(c1192Ll1);
            d(c1192Ll1);
            return;
        }
        C8791wi c8791wi = c3454cm1.g;
        int iIndexOf = c8791wi.indexOf(c1192Ll1);
        if (iIndexOf < 0) {
            c1192Ll1.toString();
            return;
        }
        int i = iIndexOf + 1;
        if (i != c8791wi.Q) {
            c3454cm1.l(((C1192Ll1) c8791wi.get(i)).P.U, true, false);
        }
        C3454cm1.o(c3454cm1, c1192Ll1);
        d(c1192Ll1);
        c3454cm1.t();
        c3454cm1.b();
    }

    public final void d(C1192Ll1 c1192Ll1) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            C2544Yl2 c2544Yl2 = this.b;
            Iterable iterable = (Iterable) c2544Yl2.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!(!AbstractC2894ag3.b((C1192Ll1) obj, c1192Ll1))) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x009d A[EDGE_INSN: B:39:0x009d->B:31:0x009d BREAK  A[LOOP:0: B:23:0x0070->B:40:0x0070], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0070 A[SYNTHETIC] */
    public final void e(C1192Ll1 c1192Ll1, boolean z) {
        ListIterator listIterator;
        Object objPrevious;
        C1192Ll1 c1192Ll2;
        C1192Ll1 c1192Ll3;
        InterfaceC2336Wl2 interfaceC2336Wl2;
        C2544Yl2 c2544Yl2 = this.c;
        Iterable iterable = (Iterable) c2544Yl2.getValue();
        boolean z2 = iterable instanceof Collection;
        ZN1 zn1 = this.e;
        if (z2 && ((Collection) iterable).isEmpty()) {
            c2544Yl2.j(null, B52.h((Set) c2544Yl2.getValue(), c1192Ll1));
            List list = (List) zn1.O.getValue();
            listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                c1192Ll3 = (C1192Ll1) objPrevious;
                if (!AbstractC2894ag3.b(c1192Ll3, c1192Ll1)) {
                    interfaceC2336Wl2 = zn1.O;
                    if (((List) interfaceC2336Wl2.getValue()).lastIndexOf(c1192Ll3) < ((List) interfaceC2336Wl2.getValue()).lastIndexOf(c1192Ll1)) {
                        break;
                        break;
                    }
                }
            }
            c1192Ll2 = (C1192Ll1) objPrevious;
            if (c1192Ll2 != null) {
                c2544Yl2.j(null, B52.h((Set) c2544Yl2.getValue(), c1192Ll2));
            }
            c(c1192Ll1, z);
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((C1192Ll1) it.next()) == c1192Ll1) {
                    Iterable iterable2 = (Iterable) zn1.O.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (((C1192Ll1) it2.next()) != c1192Ll1);
                    }
                }
            }
            c2544Yl2.j(null, B52.h((Set) c2544Yl2.getValue(), c1192Ll1));
            List list2 = (List) zn1.O.getValue();
            listIterator = list2.listIterator(list2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                c1192Ll3 = (C1192Ll1) objPrevious;
                if (!AbstractC2894ag3.b(c1192Ll3, c1192Ll1)) {
                    interfaceC2336Wl2 = zn1.O;
                    if (((List) interfaceC2336Wl2.getValue()).lastIndexOf(c1192Ll3) < ((List) interfaceC2336Wl2.getValue()).lastIndexOf(c1192Ll1)) {
                        break;
                    }
                }
            }
            c1192Ll2 = (C1192Ll1) objPrevious;
            if (c1192Ll2 != null) {
                c2544Yl2.j(null, B52.h((Set) c2544Yl2.getValue(), c1192Ll2));
            }
            c(c1192Ll1, z);
        }
        this.h.z.put(c1192Ll1, Boolean.valueOf(z));
    }

    public final void f(C1192Ll1 c1192Ll1) {
        C3454cm1 c3454cm1 = this.h;
        AbstractC8274um1 abstractC8274um1B = c3454cm1.v.b(c1192Ll1.P.O);
        if (!abstractC8274um1B.equals(this.g)) {
            Object obj = c3454cm1.w.get(abstractC8274um1B);
            if (obj == null) {
                throw new IllegalStateException(NK.h(new StringBuilder("NavigatorBackStack for "), c1192Ll1.P.O, " should already be created").toString());
            }
            ((C1503Ol1) obj).f(c1192Ll1);
            return;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = c3454cm1.x;
        if (interfaceC0139Bi0 == null) {
            Objects.toString(c1192Ll1.P);
        } else {
            interfaceC0139Bi0.k(c1192Ll1);
            a(c1192Ll1);
        }
    }
}
