package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: g02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4315g02 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4315g02(float f, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(3);
        this.P = f;
        this.Q = interfaceC6123mk1;
        this.R = context;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.settings_safety_screenlock_read_pos_label, c7639sQ);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_screenlock_read_pos_sub, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            Context context = this.R;
            AbstractC2904ai3.k(strI, zBooleanValue, new J3(20, interfaceC6123mk1, context), strI2, null, false, "screenlock.dots", c7639sQ, 1572864, 48);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.d;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            InterfaceC6123mk1 interfaceC6123mk2 = this.S;
            float fFloatValue = ((Number) interfaceC6123mk2.getValue()).floatValue();
            InterfaceC6123mk1 interfaceC6123mk3 = this.T;
            float fH = AbstractC9316yf3.h(((Number) interfaceC6123mk3.getValue()).floatValue(), 0.2f, 1.0f);
            float f2 = this.P;
            float fE = AbstractC9316yf3.e(fH / Math.max(f2, 0.1f), 1.0f) / 2.0f;
            float fH2 = AbstractC9316yf3.h(fFloatValue, fE, 1.0f - fE);
            float f3 = fH / 2.0f;
            AbstractC7718sh3.e(new C3773dz1(0.5f - f3, fH2 - fE, f3 + 0.5f, fH2 + fE), f2, d.d(c2527Yh1, 1.0f), c7639sQ, 384);
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_safety_screenlock_vertical, c7639sQ));
            float fFloatValue2 = ((Number) interfaceC6123mk2.getValue()).floatValue();
            C7875tI c7875tI = new C7875tI(0.25f, 0.9f);
            C0117Bc2 c0117Bc2I = AbstractC7718sh3.i(c7639sQ);
            c7639sQ.b0(1848127780);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = new C4187fX0(interfaceC6123mk2, 23);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC1364Nc2.a(fFloatValue2, (InterfaceC0139Bi0) objQ, null, false, c7875tI, 0, new C4047f02(this.R, this.P, this.S, this.T, this.U, 0), c0117Bc2I, null, c7639sQ, 48, 300);
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_safety_screenlock_size, c7639sQ));
            float fFloatValue3 = ((Number) interfaceC6123mk3.getValue()).floatValue();
            C7875tI c7875tI2 = new C7875tI(0.45f, 0.95f);
            C0117Bc2 c0117Bc2I2 = AbstractC7718sh3.i(c7639sQ);
            c7639sQ.b0(1848149285);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C4187fX0(interfaceC6123mk3, 24);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC1364Nc2.a(fFloatValue3, (InterfaceC0139Bi0) objQ2, null, false, c7875tI2, 0, new C4047f02(this.R, this.P, this.S, this.T, this.U, 1), c0117Bc2I2, null, c7639sQ, 48, 300);
            InterfaceC6123mk1 interfaceC6123mk4 = this.V;
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.j(R.string.settings_safety_screenlock_speed, new Object[]{String.valueOf(((Number) interfaceC6123mk4.getValue()).intValue())}, c7639sQ));
            float fIntValue = ((Number) interfaceC6123mk4.getValue()).intValue();
            C7875tI c7875tI3 = new C7875tI(80.0f, 400.0f);
            C0117Bc2 c0117Bc2I3 = AbstractC7718sh3.i(c7639sQ);
            c7639sQ.b0(1848171923);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C4187fX0(interfaceC6123mk4, 25);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            AbstractC1364Nc2.a(fIntValue, (InterfaceC0139Bi0) objQ3, null, false, c7875tI3, 0, new C3244c02(1, interfaceC6123mk4, this.U, context), c0117Bc2I3, null, c7639sQ, 48, 300);
            String strI3 = AbstractC5952m63.i(R.string.settings_safety_screenlock_speed_note, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
        }
        return UG2.a;
    }
}
