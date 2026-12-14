package defpackage;

/* JADX INFO: renamed from: aM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2806aM1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC2232Vl2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2806aM1(int i, float f, C9184yA0 c9184yA0, long j, C9184yA0 c9184yA1, long j2, C9184yA0 c9184yA2, C9184yA0 c9184yA3) {
        super(1);
        this.P = i;
        this.Q = f;
        this.R = c9184yA0;
        this.S = j;
        this.T = c9184yA1;
        this.U = j2;
        this.V = c9184yA2;
        this.W = c9184yA3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fB = C2088Ub2.b(interfaceC2990b30.d());
        boolean zA = AbstractC7291r63.a(this.P, 0);
        float fB0 = this.Q;
        if (!zA && C2088Ub2.b(interfaceC2990b30.d()) <= C2088Ub2.d(interfaceC2990b30.d())) {
            fB0 += interfaceC2990b30.B0(fB);
        }
        float fB1 = fB0 / interfaceC2990b30.B0(C2088Ub2.d(interfaceC2990b30.d()));
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.R;
        if (((Number) interfaceC2232Vl2.getValue()).floatValue() < 1.0f - fB1) {
            AbstractC3341cM1.d(interfaceC2990b30, ((Number) interfaceC2232Vl2.getValue()).floatValue() > 0.0f ? ((Number) interfaceC2232Vl2.getValue()).floatValue() + fB1 : 0.0f, 1.0f, this.S, fB, this.P);
        }
        float fFloatValue = ((Number) interfaceC2232Vl2.getValue()).floatValue();
        InterfaceC2232Vl2 interfaceC2232Vl3 = this.T;
        if (fFloatValue - ((Number) interfaceC2232Vl3.getValue()).floatValue() > 0.0f) {
            AbstractC3341cM1.d(interfaceC2990b30, ((Number) interfaceC2232Vl2.getValue()).floatValue(), ((Number) interfaceC2232Vl3.getValue()).floatValue(), this.U, fB, this.P);
        }
        float fFloatValue2 = ((Number) interfaceC2232Vl3.getValue()).floatValue();
        InterfaceC2232Vl2 interfaceC2232Vl4 = this.V;
        if (fFloatValue2 > fB1) {
            AbstractC3341cM1.d(interfaceC2990b30, ((Number) interfaceC2232Vl4.getValue()).floatValue() > 0.0f ? ((Number) interfaceC2232Vl4.getValue()).floatValue() + fB1 : 0.0f, ((Number) interfaceC2232Vl3.getValue()).floatValue() < 1.0f ? ((Number) interfaceC2232Vl3.getValue()).floatValue() - fB1 : 1.0f, this.S, fB, this.P);
        }
        float fFloatValue3 = ((Number) interfaceC2232Vl4.getValue()).floatValue();
        InterfaceC2232Vl2 interfaceC2232Vl5 = this.W;
        if (fFloatValue3 - ((Number) interfaceC2232Vl5.getValue()).floatValue() > 0.0f) {
            AbstractC3341cM1.d(interfaceC2990b30, ((Number) interfaceC2232Vl4.getValue()).floatValue(), ((Number) interfaceC2232Vl5.getValue()).floatValue(), this.U, fB, this.P);
        }
        if (((Number) interfaceC2232Vl5.getValue()).floatValue() > fB1) {
            AbstractC3341cM1.d(interfaceC2990b30, 0.0f, ((Number) interfaceC2232Vl5.getValue()).floatValue() < 1.0f ? ((Number) interfaceC2232Vl5.getValue()).floatValue() - fB1 : 1.0f, this.S, fB, this.P);
        }
        return UG2.a;
    }
}
