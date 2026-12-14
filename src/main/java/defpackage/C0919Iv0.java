package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Iv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0919Iv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C1750Qv0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0919Iv0(InterfaceC4174fU interfaceC4174fU, C1750Qv0 c1750Qv0, String str) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = c1750Qv0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0919Iv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0919Iv0 c0919Iv0 = new C0919Iv0(interfaceC4174fU, this.U, this.T);
        c0919Iv0.S = obj;
        return c0919Iv0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws IOException {
        Object nu1;
        String str;
        Gg3.i(obj);
        long jNanoTime = System.nanoTime();
        try {
            nu1 = this.U.b.d();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        InterfaceC2799aK2 interfaceC2799aK2 = (InterfaceC2799aK2) nu1;
        boolean z = interfaceC2799aK2 != null && AbstractC2894ag3.b(interfaceC2799aK2.getTag(), this.T);
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.U.d;
        long jM = Rg3.m(jNanoTime);
        if (z) {
            str = "ok";
        } else {
            str = interfaceC2799aK2 == null ? "failed" : "tag_changed";
        }
        interfaceC0139Bi0.k("MEMSEARCH model load ms=" + jM + " result=" + str);
        if (z) {
            C1750Qv0 c1750Qv0 = this.U;
            synchronized (c1750Qv0.u) {
                c1750Qv0.v = interfaceC2799aK2;
            }
            this.U.n();
            C2053Tt c2053Tt = this.U.B;
            UG2 ug2 = UG2.a;
            c2053Tt.s(ug2);
            return ug2;
        }
        if (interfaceC2799aK2 != null) {
            interfaceC2799aK2.close();
        }
        C1750Qv0 c1750Qv1 = this.U;
        Object obj2 = c1750Qv1.u;
        String str2 = this.T;
        synchronized (obj2) {
            c1750Qv1.y = str2;
        }
        return UG2.a;
    }
}
