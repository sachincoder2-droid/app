package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

/* JADX INFO: renamed from: Tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2001Tg extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2001Tg(int i, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC2142Up0 interfaceC2142Up0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, C8322uy1 c8322uy1, C8590vy1 c8590vy1, Context context, Context context2) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = c3639dU;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = context;
        this.V = interfaceC2142Up0;
        this.W = context2;
        this.X = interfaceC0139Bi0;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
        this.a0 = c8322uy1;
        this.b0 = c8590vy1;
        this.c0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        WU wu = this.R;
        InterfaceC6123mk1 interfaceC6123mk1 = this.b0;
        Object obj = this.a0;
        Object obj2 = this.V;
        Object obj3 = this.W;
        Object obj4 = this.X;
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                AbstractC3137bb3.m((C3639dU) wu, this.S, this.T, this.U, (InterfaceC2142Up0) obj2, (Context) obj3, (InterfaceC0139Bi0) obj4, this.Y, this.Z, (C8322uy1) obj, interfaceC6123mk2, (C8590vy1) interfaceC6123mk1, this.c0, (String) interfaceC6123mk2.getValue());
                break;
            case 1:
                InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                AbstractC3137bb3.m((C3639dU) wu, this.S, this.T, this.U, (InterfaceC2142Up0) obj2, (Context) obj3, (InterfaceC0139Bi0) obj4, this.Y, this.Z, (C8322uy1) obj, interfaceC6123mk3, (C8590vy1) interfaceC6123mk1, this.c0, (String) interfaceC6123mk3.getValue());
                break;
            default:
                TM2.c(this.Q, false);
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj4;
                InterfaceC6123mk1 interfaceC6123mk5 = this.c0;
                InterfaceC6123mk1 interfaceC6123mk6 = this.Z;
                InterfaceC6123mk1 interfaceC6123mk7 = this.Y;
                InterfaceC6123mk1 interfaceC6123mk8 = this.T;
                InterfaceC6123mk1 interfaceC6123mk9 = this.S;
                EnumC2746a8 enumC2746a8 = (EnumC2746a8) obj3;
                if (enumC2746a8 != null) {
                    ArrayList arrayList = AbstractC6827pN2.a;
                    interfaceC6123mk9.setValue(Boolean.FALSE);
                    String str = enumC2746a8.P;
                    interfaceC6123mk8.setValue(str);
                    String str2 = enumC2746a8.Q;
                    interfaceC6123mk7.setValue(str2);
                    AbstractC6827pN2.k(interfaceC6123mk6, false);
                    interfaceC6123mk5.setValue(null);
                    interfaceC6123mk4.setValue(null);
                    Context context = this.U;
                    SharedPreferences.Editor editorD = AbstractC0094Ax.d(0, context, "maya_agentic");
                    editorD.putString("llm_base_url", AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/'));
                    editorD.putString("llm_model", AbstractC5868ln2.s0(str2).toString());
                    editorD.remove("llm_stand_in_at");
                    editorD.apply();
                    K7.d.a();
                    AbstractC6827pN2.g((InterfaceC0035Ai0) obj, context, interfaceC6123mk1);
                    if (enumC2746a8 == EnumC2746a8.S) {
                        AbstractC5030if3.f(wu, null, 0, new PM2(context, null), 3);
                    }
                } else if (((EnumC2746a8) obj2) != null) {
                    ArrayList arrayList2 = AbstractC6827pN2.a;
                    interfaceC6123mk9.setValue(Boolean.TRUE);
                    interfaceC6123mk8.setValue("");
                    interfaceC6123mk7.setValue("");
                    AbstractC6827pN2.k(interfaceC6123mk6, false);
                    interfaceC6123mk5.setValue(null);
                    interfaceC6123mk4.setValue(null);
                }
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2001Tg(EnumC2746a8 enumC2746a8, EnumC2746a8 enumC2746a9, Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk8) {
        super(0);
        this.P = 2;
        this.W = enumC2746a8;
        this.V = enumC2746a9;
        this.U = context;
        this.R = c3639dU;
        this.Q = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
        this.c0 = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
        this.a0 = c1833Rq;
        this.b0 = interfaceC6123mk8;
    }
}
