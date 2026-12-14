package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YW0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ EnumC8723wT Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YW0(EnumC8723wT enumC8723wT, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = enumC8723wT;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    StringBuilder sbI = AbstractC6079mb1.i(AbstractC5952m63.i(AbstractC5257jX0.p(this.Q), c7639sQ), " ");
                    sbI.append(this.R);
                    DA2.b(sbI.toString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.R | 1);
                AbstractC5257jX0.n(this.Q, (C7639sQ) obj, iE);
                break;
        }
        return UG2.a;
    }
}
