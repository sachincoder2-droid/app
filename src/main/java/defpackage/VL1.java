package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VL1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ C8279un2 Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ float V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VL1(long j, C8279un2 c8279un2, C9184yA0 c9184yA0, C9184yA0 c9184yA1, C9184yA0 c9184yA2, C9184yA0 c9184yA3, float f, long j2) {
        super(1);
        this.P = j;
        this.Q = c8279un2;
        this.R = c9184yA0;
        this.S = c9184yA1;
        this.T = c9184yA2;
        this.U = c9184yA3;
        this.V = f;
        this.W = j2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        float f;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        AbstractC3341cM1.e(interfaceC2990b30, 0.0f, 360.0f, this.P, this.Q);
        float fFloatValue = (((Number) this.R.getValue()).floatValue() * 216.0f) % 360.0f;
        float fFloatValue2 = ((Number) this.S.getValue()).floatValue();
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.T;
        float fAbs = Math.abs(fFloatValue2 - ((Number) interfaceC2232Vl2.getValue()).floatValue());
        float fFloatValue3 = ((Number) interfaceC2232Vl2.getValue()).floatValue() + ((Number) this.U.getValue()).floatValue() + (fFloatValue - 90.0f);
        C8279un2 c8279un2 = this.Q;
        if (AbstractC7291r63.a(c8279un2.c, 0)) {
            f = 0.0f;
        } else {
            f = ((this.V / (AbstractC3341cM1.e / 2)) * 57.29578f) / 2.0f;
        }
        AbstractC3341cM1.e(interfaceC2990b30, f + fFloatValue3, Math.max(fAbs, 0.1f), this.W, c8279un2);
        return UG2.a;
    }
}
