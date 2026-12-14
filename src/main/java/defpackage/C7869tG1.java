package defpackage;

/* JADX INFO: renamed from: tG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7869tG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7869tG1(C5730lH1 c5730lH1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7869tG1 c7869tG1 = (C7869tG1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c7869tG1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7869tG1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        C0440Ef1 c0440Ef1 = c5730lH1.y;
        ED0 ed0C = c0440Ef1.c(this.T);
        if (ed0C != null && ed0C.f.P) {
            c0440Ef1.a.remove(ed0C.a);
        }
        c5730lH1.C();
        return UG2.a;
    }
}
