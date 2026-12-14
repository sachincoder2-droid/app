package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: mN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6023mN2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6023mN2(boolean z, Context context, InterfaceC6123mk1 interfaceC6123mk1, boolean z2, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.P = z;
        this.Q = context;
        this.R = interfaceC6123mk1;
        this.S = z2;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.settings_voice_engine_normal, c7639sQ);
            boolean z = this.P;
            AbstractC2904ai3.e(strI, null, !z, new C5487kN2(z, this.Q, this.R, 1), null, false, null, null, false, null, "voice_engine.mode", c7639sQ, 48, 6, 1008);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 6;
            String strH = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_voice_engine_agentic, c7639sQ);
            Context context = this.Q;
            InterfaceC6123mk1 interfaceC6123mk1 = this.R;
            boolean z2 = this.S;
            boolean z3 = this.P;
            AbstractC2904ai3.e(strH, null, z3, new C5755lN2(z2, z3, this.T, context, interfaceC6123mk1, 1), null, false, null, null, false, null, "voice_engine.agentic", c7639sQ, 48, 6, 1008);
            AbstractC5813lb3.a(EnumC3872eL1.R, AbstractC5952m63.i(R.string.settings_voice_engine_agentic_title, c7639sQ), null, c7639sQ, 6);
            if (((Boolean) ((InterfaceC6123mk1) this.U).getValue()).booleanValue()) {
                String strH2 = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_voice_common_switching, c7639sQ);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            }
        }
        return UG2.a;
    }
}
