package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class KM2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ Context P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ CG2 b0;
    public final /* synthetic */ S72 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ C5412k6 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ InterfaceC6123mk1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KM2(Context context, boolean z, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, CG2 cg2, S72 s72, InterfaceC6123mk1 interfaceC6123mk9, C5412k6 c5412k6, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12) {
        super(0);
        this.P = context;
        this.Q = z;
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = c1833Rq;
        this.Y = interfaceC6123mk6;
        this.Z = interfaceC6123mk7;
        this.a0 = interfaceC6123mk8;
        this.b0 = cg2;
        this.c0 = s72;
        this.d0 = interfaceC6123mk9;
        this.e0 = c5412k6;
        this.f0 = interfaceC6123mk10;
        this.g0 = interfaceC6123mk11;
        this.h0 = interfaceC6123mk12;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        ArrayList arrayList = AbstractC6827pN2.a;
        String str = (String) this.S.getValue();
        String str2 = (String) this.T.getValue();
        Context context = this.P;
        SharedPreferences.Editor editorD = AbstractC0094Ax.d(0, context, "maya_agentic");
        editorD.putString("llm_base_url", AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/'));
        editorD.putString("llm_model", AbstractC5868ln2.s0(str2).toString());
        editorD.remove("llm_stand_in_at");
        editorD.apply();
        K7.d.a();
        this.U.setValue(null);
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        boolean zO = AbstractC8011tn2.o((String) interfaceC6123mk1.getValue());
        WU wu = this.R;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.X;
        if (zO) {
            AbstractC6827pN2.k(this.W, true);
            AbstractC6827pN2.g(interfaceC0035Ai0, context, this.Y);
            boolean z = this.Q;
            if (z) {
                AbstractC6827pN2.i((C3639dU) wu, this.Z, this.a0, this.b0, this.c0, this.P, this.V, this.S, this.d0, this.Y, false);
            } else {
                AbstractC6827pN2.h(z, (C3639dU) wu, this.S, this.T, this.e0, this.P, this.V, (C1833Rq) interfaceC0035Ai0, this.Y, null);
            }
        } else {
            String str3 = (String) interfaceC6123mk1.getValue();
            this.f0.setValue(Boolean.TRUE);
            this.h0.setValue(AbstractC5030if3.f(wu, null, 0, new JM2(this.P, str3, this.b0, this.Q, this.f0, this.c0, this.g0, this.V, this.W, this.U, (C1833Rq) interfaceC0035Ai0, this.Y, (C3639dU) wu, this.Z, this.a0, this.S, this.d0, this.T, this.e0, null), 3));
        }
        return UG2.a;
    }
}
