package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: qR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7108qR extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8179uR S;
    public final /* synthetic */ C7750sp1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C9251yR V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7108qR(C8179uR c8179uR, C7750sp1 c7750sp1, String str, C9251yR c9251yR, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8179uR;
        this.T = c7750sp1;
        this.U = str;
        this.V = c9251yR;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7108qR) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7108qR(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C7750sp1 c7750sp1 = this.T;
        String str = c7750sp1.c;
        Set set = C8018tp1.a;
        String strA = C8018tp1.a(PU0.e(new C5911ly1("client_id", c7750sp1.a), new C5911ly1("grant_type", "authorization_code"), new C5911ly1("code", this.U), new C5911ly1("redirect_uri", C8018tp1.b(c7750sp1, this.W)), new C5911ly1("code_verifier", this.V.b)));
        C0675Gm0 c0675Gm0 = C8179uR.c;
        C4966iR c4966iRJ = this.S.j(str, strA);
        if (c4966iRJ != null) {
            return c4966iRJ.b;
        }
        return null;
    }
}
