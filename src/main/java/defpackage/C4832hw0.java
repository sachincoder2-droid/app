package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: hw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4832hw0 implements InterfaceC6214n52 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C8540vm c;
    public final /* synthetic */ NI2 d;
    public final /* synthetic */ QI2 e;

    public /* synthetic */ C4832hw0(NI2 ni2, String str, QI2 qi2, C8540vm c8540vm, int i) {
        this.a = i;
        this.d = ni2;
        this.b = str;
        this.e = qi2;
        this.c = c8540vm;
    }

    @Override // defpackage.InterfaceC6214n52
    public final void a() {
        switch (this.a) {
            case 0:
                C6170mw0 c6170mw0 = (C6170mw0) this.d;
                c6170mw0.getClass();
                AbstractC3672db3.d();
                C0935Iz0 c0935Iz0 = c6170mw0.q;
                if (c0935Iz0 != null) {
                    c0935Iz0.a();
                    c6170mw0.q = null;
                }
                c6170mw0.m.c();
                String str = this.b;
                if (c6170mw0.k(str)) {
                    c6170mw0.B(c6170mw0.D(str, (C7509rw0) this.e, this.c).d());
                    c6170mw0.o();
                }
                break;
            case 1:
                C9653zw0 c9653zw0 = (C9653zw0) this.d;
                String str2 = this.b;
                if (!c9653zw0.k(str2)) {
                    c9653zw0.C(false);
                } else {
                    C2944as2 c2944as2 = c9653zw0.t;
                    c2944as2.getClass();
                    AbstractC3672db3.d();
                    c2944as2.T = true;
                    TT1 tt1 = c2944as2.R;
                    if (tt1 != null) {
                        AbstractC3672db3.d();
                        if (!tt1.d.P.isDone()) {
                            C0195Bw0 c0195Bw0 = new C0195Bw0(3, "The request is aborted silently and retried.", null);
                            AbstractC3672db3.d();
                            tt1.g = true;
                            InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = tt1.h;
                            Objects.requireNonNull(interfaceFutureC7364rO0);
                            interfaceFutureC7364rO0.cancel(true);
                            tt1.e.c(c0195Bw0);
                            tt1.f.b(null);
                            C2944as2 c2944as3 = tt1.b;
                            c2944as3.getClass();
                            AbstractC3672db3.d();
                            c2944as3.O.addFirst(tt1.a);
                            c2944as3.b();
                        }
                    }
                    c9653zw0.C(true);
                    C5946m52 c5946m52D = c9653zw0.D(str2, (C0091Aw0) this.e, this.c);
                    c9653zw0.r = c5946m52D;
                    c9653zw0.B(c5946m52D.d());
                    c9653zw0.o();
                    C2944as2 c2944as4 = c9653zw0.t;
                    c2944as4.getClass();
                    AbstractC3672db3.d();
                    c2944as4.T = false;
                    c2944as4.b();
                }
                break;
            case 2:
                HK1 hk1 = (HK1) this.d;
                String str3 = this.b;
                if (hk1.k(str3)) {
                    hk1.B(hk1.D(str3, (IK1) this.e, this.c).d());
                    hk1.o();
                }
                break;
            case 3:
                C4530gn2 c4530gn2 = (C4530gn2) this.d;
                c4530gn2.C();
                String str4 = this.b;
                if (c4530gn2.k(str4)) {
                    c4530gn2.B(c4530gn2.D(str4, this.e, this.c));
                    c4530gn2.o();
                    C7894tM2 c7894tM2 = c4530gn2.n;
                    c7894tM2.getClass();
                    AbstractC3672db3.d();
                    Iterator it = c7894tM2.O.iterator();
                    while (it.hasNext()) {
                        c7894tM2.d((NI2) it.next());
                    }
                }
                break;
            default:
                ((C3338cL2) this.d).I(this.b, (C3606dL2) this.e, this.c);
                break;
        }
    }
}
