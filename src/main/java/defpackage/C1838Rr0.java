package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Rr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1838Rr0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1838Rr0(boolean z, long j, List list, C9184yA0 c9184yA0, C9184yA0 c9184yA1) {
        super(1);
        this.P = z;
        this.Q = j;
        this.R = list;
        this.S = c9184yA0;
        this.T = c9184yA1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fD = C2088Ub2.d(interfaceC2990b30.d()) / 2.0f;
        float fB = C2088Ub2.b(interfaceC2990b30.d()) * 0.52f;
        float fFloatValue = ((Number) this.S.getValue()).floatValue() * (this.P ? 0.16f : 0.1f);
        long j = this.Q;
        InterfaceC2990b30.W(interfaceC2990b30, C0675Gm0.Q(AbstractC6820pM.i(new C8427vM(C8427vM.b(fFloatValue, j)), new C8427vM(C8427vM.g)), R73.a(fD, fB), C2088Ub2.c(interfaceC2990b30.d()) * 0.62f, 8), C2088Ub2.c(interfaceC2990b30.d()) * 0.62f, R73.a(fD, fB), 120);
        for (C7866tF2 c7866tF2 : this.R) {
            float fFloatValue2 = ((Number) c7866tF2.O).floatValue();
            float fFloatValue3 = ((Number) c7866tF2.P).floatValue();
            float fFloatValue4 = ((Number) c7866tF2.Q).floatValue();
            float fFloatValue5 = (((Number) this.T.getValue()).floatValue() + fFloatValue3) % 1.0f;
            interfaceC2990b30.G(C8427vM.b(((float) Math.sin(((double) fFloatValue5) * 3.141592653589793d)) * 0.22f, j), fFloatValue4, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(C2088Ub2.d(interfaceC2990b30.d()) * fFloatValue2, C2088Ub2.b(interfaceC2990b30.d()) * (1.0f - fFloatValue5)), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        }
        return UG2.a;
    }
}
