package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: kR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5500kR extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8179uR S;
    public final /* synthetic */ C7750sp1 T;
    public final /* synthetic */ C8447vR U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5500kR(C8179uR c8179uR, C7750sp1 c7750sp1, C8447vR c8447vR, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8179uR;
        this.T = c7750sp1;
        this.U = c8447vR;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5500kR) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5500kR(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C7750sp1 c7750sp1 = this.T;
        String str = c7750sp1.c;
        Set set = C8018tp1.a;
        String strA = C8018tp1.a(PU0.e(new C5911ly1("client_id", c7750sp1.a), new C5911ly1("grant_type", "refresh_token"), new C5911ly1("refresh_token", this.U.c)));
        C0675Gm0 c0675Gm0 = C8179uR.c;
        return this.S.j(str, strA);
    }
}
