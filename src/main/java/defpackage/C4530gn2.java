package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: renamed from: gn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4530gn2 extends NI2 {
    public final C4798hn2 m;
    public final C7894tM2 n;
    public C2231Vl1 o;
    public C8555vp2 p;
    public C8555vp2 q;
    public C5946m52 r;

    public C4530gn2(InterfaceC1657Py interfaceC1657Py, HashSet hashSet, TI2 ti2) {
        super(E(hashSet));
        this.m = E(hashSet);
        this.n = new C7894tM2(interfaceC1657Py, hashSet, ti2, new O2(this, 29));
    }

    public static C4798hn2 E(HashSet hashSet) {
        C2911ak1 c2911ak1G = C2911ak1.g();
        new C2965ay(c2911ak1G);
        c2911ak1G.p(InterfaceC9657zx0.k, 34);
        c2911ak1G.p(QI2.M, SI2.S);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            NI2 ni2 = (NI2) it.next();
            if (ni2.f.a(QI2.M)) {
                arrayList.add(ni2.f.m());
            }
        }
        c2911ak1G.p(C4798hn2.P, arrayList);
        c2911ak1G.p(InterfaceC0199Bx0.p, 2);
        return new C4798hn2(C7239qv1.e(c2911ak1G));
    }

    public final void C() {
        C8555vp2 c8555vp2 = this.p;
        if (c8555vp2 != null) {
            AbstractC3672db3.d();
            c8555vp2.d();
            c8555vp2.o = true;
            this.p = null;
        }
        C8555vp2 c8555vp3 = this.q;
        if (c8555vp3 != null) {
            AbstractC3672db3.d();
            c8555vp3.d();
            c8555vp3.o = true;
            this.q = null;
        }
        C2231Vl1 c2231Vl1 = this.o;
        if (c2231Vl1 != null) {
            c2231Vl1.w();
            this.o = null;
        }
    }

    public final C6750p52 D(String str, QI2 qi2, C8540vm c8540vm) {
        AbstractC3672db3.d();
        InterfaceC1657Py interfaceC1657PyC = c();
        interfaceC1657PyC.getClass();
        Matrix matrix = this.j;
        boolean zG = interfaceC1657PyC.g();
        Size size = c8540vm.a;
        Rect rect = this.i;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        C8555vp2 c8555vp2 = new C8555vp2(3, 34, c8540vm, matrix, zG, rect, h(interfaceC1657PyC, false), -1, l(interfaceC1657PyC));
        this.p = c8555vp2;
        this.q = c8555vp2;
        this.o = new C2231Vl1(interfaceC1657PyC, new KX(c8540vm.b));
        C8555vp2 c8555vp3 = this.q;
        C7894tM2 c7894tM2 = this.n;
        c7894tM2.getClass();
        HashMap map = new HashMap();
        Iterator it = c7894tM2.O.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            NI2 ni2 = (NI2) it.next();
            boolean z = ni2 instanceof HK1;
            int iH = z ? c7894tM2.S.h().h(((Integer) ((InterfaceC0199Bx0) ((HK1) ni2).f).d(InterfaceC0199Bx0.n, 0)).intValue()) : 0;
            int i = z ? 1 : ni2 instanceof C9653zw0 ? 4 : 2;
            int i2 = ni2 instanceof C9653zw0 ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 34;
            Rect rect2 = c8555vp3.d;
            RectF rectF = CE2.a;
            map.put(ni2, new C0050Am(UUID.randomUUID(), i, i2, rect2, CE2.f(new Size(rect2.width(), rect2.height()), iH), iH, ni2.l(c7894tM2)));
        }
        C0481Ep2 c0481Ep2A = this.o.A(new C9612zm(this.q, new ArrayList(map.values())));
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((NI2) entry.getKey(), (C8555vp2) c0481Ep2A.get(entry.getValue()));
        }
        HashMap map3 = c7894tM2.P;
        map3.clear();
        map3.putAll(map2);
        for (Map.Entry entry2 : map3.entrySet()) {
            NI2 ni3 = (NI2) entry2.getKey();
            C8555vp2 c8555vp4 = (C8555vp2) entry2.getValue();
            ni3.z(c8555vp4.d);
            ni3.y(c8555vp4.b);
            ni3.g = ni3.w(c8555vp4.g);
            ni3.p();
        }
        C5946m52 c5946m52E = C5946m52.e(qi2, c8540vm.a);
        C8555vp2 c8555vp5 = this.p;
        c8555vp5.getClass();
        AbstractC3672db3.d();
        c8555vp5.b();
        Re3.f("Consumer can only be linked once.", !c8555vp5.k);
        c8555vp5.k = true;
        c5946m52E.c(c8555vp5.m, W30.d);
        C6236nA c6236nA = c5946m52E.b;
        c6236nA.b(c7894tM2.T);
        LQ lq = c8540vm.d;
        if (lq != null) {
            c6236nA.c(lq);
        }
        c5946m52E.a(new C4832hw0(this, str, qi2, c8540vm, 3));
        this.r = c5946m52E;
        return c5946m52E.d();
    }

    @Override // defpackage.NI2
    public final QI2 f(boolean z, TI2 ti2) {
        C4798hn2 c4798hn2 = this.m;
        LQ lqA = ti2.a(c4798hn2.m(), 1);
        if (z) {
            lqA = LQ.x(lqA, c4798hn2.O);
        }
        if (lqA == null) {
            return null;
        }
        return ((C2965ay) j(lqA)).b();
    }

    @Override // defpackage.NI2
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.NI2
    public final PI2 j(LQ lq) {
        return new C2965ay(C2911ak1.i(lq));
    }

    @Override // defpackage.NI2
    public final void q() {
        C7894tM2 c7894tM2 = this.n;
        for (NI2 ni2 : c7894tM2.O) {
            ni2.a(c7894tM2, null, ni2.f(true, c7894tM2.R));
        }
    }

    @Override // defpackage.NI2
    public final QI2 s(InterfaceC1449Ny interfaceC1449Ny, PI2 pi2) {
        InterfaceC1657Py interfaceC1657Py;
        InterfaceC1080Kj1 interfaceC1080Kj1A = pi2.a();
        C7894tM2 c7894tM2 = this.n;
        c7894tM2.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = c7894tM2.O.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            interfaceC1657Py = c7894tM2.S;
            if (!zHasNext) {
                break;
            }
            NI2 ni2 = (NI2) it.next();
            hashSet.add(ni2.m(interfaceC1657Py.h(), null, ni2.f(true, c7894tM2.R)));
        }
        List arrayList = new ArrayList(interfaceC1657Py.h().m(34));
        Rect rectJ = interfaceC1657Py.k().j();
        RectF rectF = CE2.a;
        new Size(rectJ.width(), rectJ.height());
        C0358Dl c0358Dl = InterfaceC0199Bx0.v;
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            List list = (List) ((QI2) it2.next()).d(InterfaceC0199Bx0.v, null);
            if (list != null) {
                arrayList = list;
                break;
            }
        }
        C2911ak1 c2911ak1 = (C2911ak1) interfaceC1080Kj1A;
        c2911ak1.p(c0358Dl, arrayList);
        C0358Dl c0358Dl2 = QI2.H;
        Iterator it3 = hashSet.iterator();
        int iMax = 0;
        while (it3.hasNext()) {
            iMax = Math.max(iMax, ((Integer) ((QI2) it3.next()).h(QI2.H)).intValue());
        }
        c2911ak1.p(c0358Dl2, Integer.valueOf(iMax));
        return pi2.b();
    }

    @Override // defpackage.NI2
    public final void t() {
        Iterator it = this.n.O.iterator();
        while (it.hasNext()) {
            ((NI2) it.next()).t();
        }
    }

    @Override // defpackage.NI2
    public final void u() {
        Iterator it = this.n.O.iterator();
        while (it.hasNext()) {
            ((NI2) it.next()).u();
        }
    }

    @Override // defpackage.NI2
    public final C8540vm v(LQ lq) {
        this.r.b(lq);
        B(this.r.d());
        C5410k52 c5410k52A = this.g.a();
        c5410k52A.R = lq;
        return c5410k52A.e();
    }

    @Override // defpackage.NI2
    public final C8540vm w(C8540vm c8540vm) {
        B(D(e(), this.f, c8540vm));
        n();
        return c8540vm;
    }

    @Override // defpackage.NI2
    public final void x() {
        C();
        C7894tM2 c7894tM2 = this.n;
        Iterator it = c7894tM2.O.iterator();
        while (it.hasNext()) {
            ((NI2) it.next()).A(c7894tM2);
        }
    }
}
