package defpackage;

/* JADX INFO: renamed from: fx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4302fx2 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ C1029Jw2 P;
    public final /* synthetic */ ZA2 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4302fx2(C1029Jw2 c1029Jw2, ZA2 za2, int i) {
        super(4);
        this.P = c1029Jw2;
        this.Q = za2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        C7639sQ c7639sQ = (C7639sQ) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 112) == 0) {
            iIntValue2 |= c7639sQ.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & 721) == 144 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC8051tx2.k(this.P.i.c(iIntValue), this.Q, iIntValue == this.R, c7639sQ, 8);
        }
        return UG2.a;
    }
}
