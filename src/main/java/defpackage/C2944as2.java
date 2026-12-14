package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: as2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2944as2 implements InterfaceC5304jh0 {
    public final LS1 P;
    public C4561gv1 Q;
    public TT1 R;
    public final ArrayList S;
    public final ArrayDeque O = new ArrayDeque();
    public boolean T = false;

    public C2944as2(LS1 ls1) {
        AbstractC3672db3.d();
        this.P = ls1;
        this.S = new ArrayList();
    }

    public final void a() {
        AbstractC3672db3.d();
        C0195Bw0 c0195Bw0 = new C0195Bw0(3, "Camera is closed.", null);
        ArrayDeque<C0466Em> arrayDeque = this.O;
        for (C0466Em c0466Em : arrayDeque) {
            c0466Em.getClass();
            c0466Em.b.execute(new PO1(4, c0466Em, c0195Bw0));
        }
        arrayDeque.clear();
        for (TT1 tt1 : new ArrayList(this.S)) {
            tt1.getClass();
            AbstractC3672db3.d();
            if (!tt1.d.P.isDone()) {
                AbstractC3672db3.d();
                tt1.g = true;
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = tt1.h;
                Objects.requireNonNull(interfaceFutureC7364rO0);
                interfaceFutureC7364rO0.cancel(true);
                tt1.e.c(c0195Bw0);
                tt1.f.b(null);
                AbstractC3672db3.d();
                C0466Em c0466Em2 = tt1.a;
                c0466Em2.getClass();
                c0466Em2.b.execute(new PO1(4, c0466Em2, c0195Bw0));
            }
        }
    }

    public final void b() {
        C0466Em c0466Em;
        int i = 0;
        AbstractC3672db3.d();
        if (this.R == null && !this.T) {
            C4561gv1 c4561gv1 = this.Q;
            c4561gv1.getClass();
            AbstractC3672db3.d();
            if (((C8890x5) c4561gv1.c).s() == 0 || (c0466Em = (C0466Em) this.O.poll()) == null) {
                return;
            }
            TT1 tt1 = new TT1(c0466Em, this);
            Re3.f(null, !(this.R != null));
            this.R = tt1;
            AbstractC3672db3.d();
            tt1.c.P.a(new RunnableC2672Zr2(this, i), AbstractC3162bg3.b());
            this.S.add(tt1);
            AbstractC3672db3.d();
            tt1.d.P.a(new PO1(3, this, tt1), AbstractC3162bg3.b());
            C4561gv1 c4561gv2 = this.Q;
            AbstractC3672db3.d();
            C4031ex c4031ex = tt1.c;
            c4561gv2.getClass();
            AbstractC3672db3.d();
            C5700lA c5700lA = (C5700lA) ((C0091Aw0) c4561gv2.a).d(C0091Aw0.R, new C5700lA(Arrays.asList(new BA())));
            Objects.requireNonNull(c5700lA);
            ArrayList arrayList = new ArrayList();
            String strValueOf = String.valueOf(c5700lA.hashCode());
            List<BA> list = c5700lA.a;
            Objects.requireNonNull(list);
            for (BA ba : list) {
                C6236nA c6236nA = new C6236nA();
                C6504oA c6504oA = (C6504oA) c4561gv2.b;
                c6236nA.c = c6504oA.c;
                c6236nA.c(c6504oA.b);
                c6236nA.a(c0466Em.k);
                C0046Al c0046Al = (C0046Al) c4561gv2.f;
                C0935Iz0 c0935Iz0 = c0046Al.b;
                Objects.requireNonNull(c0935Iz0);
                c6236nA.a.add(c0935Iz0);
                if (c0046Al.d == 256) {
                    if (((C0923Iw0) AZ.a.d(C0923Iw0.class)) != null) {
                        C0358Dl c0358Dl = C6504oA.i;
                    } else {
                        c6236nA.b.p(C6504oA.i, Integer.valueOf(c0466Em.h));
                    }
                    c6236nA.b.p(C6504oA.j, Integer.valueOf(((c0466Em.d != null ? 1 : i) == 0 || !CE2.b(c0466Em.f, c0046Al.c)) ? c0466Em.i : c0466Em.j == 0 ? 100 : 95));
                }
                c6236nA.c(ba.a.b);
                c6236nA.g.a.put(strValueOf, 0);
                c6236nA.b(c0046Al.a);
                arrayList.add(c6236nA.d());
                i = 0;
            }
            AW2 aw2 = new AW2(arrayList, tt1, false, 4);
            C8157uL1 c8157uL1 = new C8157uL1(c5700lA, c0466Em.e, c0466Em.f, c0466Em.h, c0466Em.i, c0466Em.g, tt1, c4031ex);
            C4561gv1 c4561gv3 = this.Q;
            c4561gv3.getClass();
            AbstractC3672db3.d();
            ((C0046Al) c4561gv3.f).g.a(c8157uL1);
            AbstractC3672db3.d();
            C9653zw0 c9653zw0 = (C9653zw0) this.P.O;
            synchronized (c9653zw0.n) {
                try {
                    if (c9653zw0.n.get() == null) {
                        c9653zw0.n.set(Integer.valueOf(c9653zw0.E()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C9653zw0 c9653zw1 = (C9653zw0) this.P.O;
            c9653zw1.getClass();
            AbstractC3672db3.d();
            RunnableC6784pD runnableC6784pDN = Z03.n(c9653zw1.d().m(c9653zw1.m, c9653zw1.o, arrayList), new C6666om0(new C8548vo(4), 21), AbstractC3162bg3.b());
            Z03.a(runnableC6784pDN, new C7131qW2(this, aw2, false, 15), AbstractC3162bg3.g());
            AbstractC3672db3.d();
            Re3.f("CaptureRequestFuture can only be set once.", tt1.h == null);
            tt1.h = runnableC6784pDN;
        }
    }

    @Override // defpackage.InterfaceC5304jh0
    public final void d(InterfaceC1446Nx0 interfaceC1446Nx0) {
        AbstractC3162bg3.g().execute(new RunnableC2672Zr2(this, 1));
    }
}
