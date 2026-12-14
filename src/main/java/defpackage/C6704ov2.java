package defpackage;

import java.security.SecureRandom;

/* JADX INFO: renamed from: ov2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6704ov2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ AbstractC0297Cv2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6704ov2(C0089Av2 c0089Av2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c0089Av2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6704ov2 c6704ov2 = (C6704ov2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6704ov2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6704ov2((C0089Av2) this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        SecureRandom secureRandom = C0713Gv2.a;
        try {
            AbstractC3946ed0.h(((C0089Av2) this.S).a);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
