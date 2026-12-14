package defpackage;

/* JADX INFO: renamed from: jJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5202jJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5202jJ1(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5202jJ1 c5202jJ1 = (C5202jJ1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5202jJ1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5202jJ1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        C0464El1 c0464El1;
        Gg3.i(obj);
        synchronized (C7345rJ1.e) {
            RA0 ra0 = C7345rJ1.f;
            str = (ra0 == null || (c0464El1 = (C0464El1) ra0.P) == null) ? null : c0464El1.b;
        }
        if (AbstractC2894ag3.b(str, this.S)) {
            C7345rJ1 c7345rJ1 = C7345rJ1.a;
            C7345rJ1.i(this.T);
        }
        return UG2.a;
    }
}
