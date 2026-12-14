package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Vs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2259Vs1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ A12 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2259Vs1(A12 a12, String str, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = a12;
        this.U = str;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2259Vs1 c2259Vs1 = (C2259Vs1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2259Vs1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2259Vs1 c2259Vs1 = new C2259Vs1(this.T, this.U, this.V, interfaceC4174fU);
        c2259Vs1.S = obj;
        return c2259Vs1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        A12 a12 = this.T;
        Context context = this.V;
        Gg3.i(obj);
        try {
            C2363Ws1 c2363Ws1 = C2363Ws1.a;
            AbstractC3946ed0.h(C2363Ws1.p(context, a12));
        } catch (Throwable unused) {
        }
        C2363Ws1 c2363Ws2 = C2363Ws1.a;
        C2363Ws1.s("TTS-LOCAL pack " + a12.a + " damaged " + AbstractC5868ln2.p0(120, this.U) + ": removed");
        try {
            c2363Ws2.k(context);
        } catch (Throwable unused2) {
        }
        C2544Yl2 c2544Yl2 = C2363Ws1.e;
        if (!(c2544Yl2.getValue() instanceof C1116Ks1)) {
            C2363Ws1 c2363Ws3 = C2363Ws1.a;
            A12 a13 = C2363Ws1.b;
            InterfaceC1635Ps1 interfaceC1635Ps1R = C2363Ws1.r(C2363Ws1.j(C2363Ws1.p(context, a13), a13), a13.f);
            c2544Yl2.getClass();
            c2544Yl2.j(null, interfaceC1635Ps1R);
        }
        return UG2.a;
    }
}
