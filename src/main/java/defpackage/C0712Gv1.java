package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Gv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0712Gv1 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ EnumC0400Dv1 Q;
    public final /* synthetic */ EnumC1543Ov1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C3752du0 U;
    public final /* synthetic */ InterfaceC0139Bi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0712Gv1(List list, EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, long j, long j2, C3752du0 c3752du0, G3 g3) {
        super(4);
        this.P = list;
        this.Q = enumC0400Dv1;
        this.R = enumC1543Ov1;
        this.S = j;
        this.T = j2;
        this.U = c3752du0;
        this.V = g3;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        GJ0 gj0 = (GJ0) obj;
        int iIntValue = ((Number) obj2).intValue();
        C7639sQ c7639sQ = (C7639sQ) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (c7639sQ.g(gj0) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= c7639sQ.e(iIntValue) ? 32 : 16;
        }
        if ((i & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            EnumC0400Dv1 enumC0400Dv1 = (EnumC0400Dv1) this.P.get(iIntValue);
            c7639sQ.b0(802739727);
            boolean z = enumC0400Dv1 == this.Q;
            c7639sQ.b0(-1913759158);
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.V;
            boolean zG = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(enumC0400Dv1);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C5806la1(14, (G3) interfaceC0139Bi0, enumC0400Dv1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC1128Kv1.h(enumC0400Dv1, z, this.R, this.S, this.T, this.U, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
            c7639sQ.r(false);
        }
        return UG2.a;
    }
}
