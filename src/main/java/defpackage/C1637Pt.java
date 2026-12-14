package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: renamed from: Pt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1637Pt extends AbstractC1386Ni0 implements InterfaceC0659Gi0 {
    public static final C1637Pt W = new C1637Pt(3, C2053Tt.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C2053Tt c2053Tt = (C2053Tt) obj;
        I22 i22 = (I22) obj2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = C2053Tt.R;
        c2053Tt.getClass();
        MD md = (MD) C2053Tt.W.get(c2053Tt);
        while (!c2053Tt.z()) {
            long andIncrement = C2053Tt.S.getAndIncrement(c2053Tt);
            long j = AbstractC2261Vt.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (md.Q != j2) {
                MD mdM = c2053Tt.m(j2, md);
                if (mdM == null) {
                    continue;
                } else {
                    md = mdM;
                }
            }
            Object objJ = c2053Tt.J(md, i, andIncrement, i22);
            if (objJ == AbstractC2261Vt.m) {
                XP2 xp2 = i22 instanceof XP2 ? (XP2) i22 : null;
                if (xp2 != null) {
                    xp2.a(md, i);
                }
            } else if (objJ == AbstractC2261Vt.o) {
                if (andIncrement < c2053Tt.w()) {
                    md.a();
                }
            } else {
                if (objJ == AbstractC2261Vt.n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                md.a();
                ((H22) i22).S = objJ;
            }
            return UG2.a;
        }
        ((H22) i22).S = AbstractC2261Vt.l;
        return UG2.a;
    }
}
