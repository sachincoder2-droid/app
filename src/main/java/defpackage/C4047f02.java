package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: f02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4047f02 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4047f02(Context context, float f, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = f;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C4309fz1 c4309fz1 = C4309fz1.a;
                float fFloatValue = ((Number) this.S.getValue()).floatValue();
                float fH = AbstractC9316yf3.h(((Number) this.T.getValue()).floatValue(), 0.2f, 1.0f);
                float fE = AbstractC9316yf3.e(fH / Math.max(this.R, 0.1f), 1.0f) / 2.0f;
                float fH2 = AbstractC9316yf3.h(fFloatValue, fE, 1.0f - fE);
                float f = fH / 2.0f;
                c4309fz1.u(this.Q, new C3773dz1(0.5f - f, fH2 - fE, f + 0.5f, fH2 + fE));
                this.U.setValue(null);
                break;
            default:
                C4309fz1 c4309fz2 = C4309fz1.a;
                float fFloatValue2 = ((Number) this.S.getValue()).floatValue();
                float fH3 = AbstractC9316yf3.h(((Number) this.T.getValue()).floatValue(), 0.2f, 1.0f);
                float fE2 = AbstractC9316yf3.e(fH3 / Math.max(this.R, 0.1f), 1.0f) / 2.0f;
                float fH4 = AbstractC9316yf3.h(fFloatValue2, fE2, 1.0f - fE2);
                float f2 = fH3 / 2.0f;
                c4309fz2.u(this.Q, new C3773dz1(0.5f - f2, fH4 - fE2, f2 + 0.5f, fH4 + fE2));
                this.U.setValue(null);
                break;
        }
        return UG2.a;
    }
}
