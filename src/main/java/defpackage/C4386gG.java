package defpackage;

/* JADX INFO: renamed from: gG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4386gG extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ C8322uy1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4386gG(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1) {
        super(2, interfaceC4174fU);
        this.S = interfaceC6123mk1;
        this.T = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4386gG c4386gG = (C4386gG) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4386gG.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4386gG(interfaceC4174fU, (InterfaceC6123mk1) this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        int iIntValue = ((Number) ((C5911ly1) this.S.getValue()).O).intValue();
        C9203yF c9203yF = C9203yF.a;
        if (iIntValue != C9203yF.g) {
            C9203yF.g = ((Number) ((C5911ly1) this.S.getValue()).O).intValue();
            AbstractC5307jh3.q(((Number) ((C5911ly1) this.S.getValue()).P).intValue() != 2 ? 1 : 2, this.T);
        }
        return UG2.a;
    }
}
