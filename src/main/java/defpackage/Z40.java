package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Z40 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 3;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z40(EnumC2746a8 enumC2746a8, Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk8) {
        super(0);
        this.a0 = enumC2746a8;
        this.Q = context;
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.b0 = c1833Rq;
        this.Z = interfaceC6123mk8;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        InterfaceC6123mk1 interfaceC6123mk2 = this.U;
        Context context = this.Q;
        InterfaceC6123mk1 interfaceC6123mk3 = this.T;
        WU wu = this.R;
        UG2 ug2 = UG2.a;
        Object obj = this.a0;
        Object obj2 = this.Z;
        Object obj3 = this.X;
        InterfaceC6123mk1 interfaceC6123mk4 = this.S;
        Object obj4 = this.b0;
        Object obj5 = this.Y;
        switch (this.P) {
            case 0:
                interfaceC6123mk4.setValue(Boolean.TRUE);
                interfaceC6123mk3.setValue(null);
                AbstractC5952m63.c((T40) obj4, this.U, this.V, this.W, (InterfaceC6123mk1) obj3, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj2, (InterfaceC6123mk1) obj);
                AbstractC5030if3.f(wu, null, 0, new Y40((T40) obj4, this.Q, this.T, this.S, null), 3);
                break;
            case 1:
                String str = (String) obj5;
                if (!AbstractC2894ag3.b((String) interfaceC6123mk4.getValue(), str)) {
                    interfaceC6123mk4.setValue(str);
                } else {
                    interfaceC6123mk4.setValue("");
                    interfaceC6123mk3.setValue(Boolean.TRUE);
                    C4545gr1 c4545gr1 = C4545gr1.a;
                    boolean zEquals = C4545gr1.c(context).equals(str);
                    if (zEquals) {
                        C4545gr1.b(context, "");
                    }
                    AbstractC5030if3.f(wu, null, 0, new C2578Yu0((CG2) obj2, (C0908Is1) obj, zEquals, (KF0) ((InterfaceC0035Ai0) obj4), this.Q, (String) obj5, this.U, this.T, this.V, this.W, (InterfaceC6123mk1) obj3, null), 3);
                }
                break;
            case 2:
                if (!AbstractC8011tn2.o((String) interfaceC6123mk4.getValue()) && ((String) interfaceC6123mk3.getValue()).length() >= 6) {
                    Ma3.c(interfaceC6123mk1, true);
                    interfaceC6123mk2.setValue("");
                    InterfaceC6123mk1 interfaceC6123mk5 = this.U;
                    WU wu2 = this.R;
                    AbstractC5030if3.f(wu2, null, 0, new C8113uA1((C5124j2) obj4, this.Q, this.W, this.S, this.T, this.V, (InterfaceC6123mk1) obj3, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj2, interfaceC6123mk5, wu2, (InterfaceC6123mk1) obj, null), 3);
                } else {
                    interfaceC6123mk2.setValue(AbstractC8765wc3.h(context, R.string.toolsui_pc_code_and_pw, new Object[0]));
                }
                break;
            case 3:
                TM2.c(interfaceC6123mk4, false);
                ArrayList arrayList = AbstractC6827pN2.a;
                interfaceC6123mk3.setValue(Boolean.FALSE);
                EnumC2746a8 enumC2746a8 = (EnumC2746a8) obj;
                interfaceC6123mk2.setValue(enumC2746a8.P);
                String str2 = enumC2746a8.Q;
                interfaceC6123mk1.setValue(str2);
                AbstractC6827pN2.k(this.W, false);
                ((InterfaceC6123mk1) obj3).setValue(null);
                ((InterfaceC6123mk1) obj5).setValue(null);
                SharedPreferences.Editor editorD = AbstractC0094Ax.d(0, context, "maya_agentic");
                editorD.putString("llm_base_url", AbstractC5868ln2.v0(AbstractC5868ln2.s0(enumC2746a8.P).toString(), '/'));
                editorD.putString("llm_model", AbstractC5868ln2.s0(str2).toString());
                editorD.remove("llm_stand_in_at");
                editorD.apply();
                K7.d.a();
                AbstractC6827pN2.g((InterfaceC0035Ai0) obj4, context, (InterfaceC6123mk1) obj2);
                if (enumC2746a8 == EnumC2746a8.S) {
                    AbstractC5030if3.f(wu, null, 0, new QM2(context, null), 3);
                }
                break;
            default:
                Bf3.g(interfaceC6123mk4, true);
                AbstractC5030if3.f(wu, null, 0, new CN2((VN2) ((InterfaceC0139Bi0) obj3), (C5911ly1) obj5, (CG2) obj2, (C2628Zg2) obj, this.Q, (C2628Zg2) obj4, this.T, this.U, this.S, this.V, this.W, null), 3);
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z40(C3639dU c3639dU, T40 t40, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, Context context) {
        super(0);
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.b0 = t40;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
        this.Q = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z40(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, VN2 vn2, C5911ly1 c5911ly1, CG2 cg2, C2628Zg2 c2628Zg2, Context context, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.X = vn2;
        this.Y = c5911ly1;
        this.Z = cg2;
        this.a0 = c2628Zg2;
        this.Q = context;
        this.b0 = c2628Zg3;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z40(Context context, WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C5124j2 c5124j2, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9) {
        super(0);
        this.Q = context;
        this.R = wu;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.b0 = c5124j2;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z40(String str, Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, CG2 cg2, C0908Is1 c0908Is1, KF0 kf0, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(0);
        this.Y = str;
        this.Q = context;
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.Z = cg2;
        this.a0 = c0908Is1;
        this.b0 = kf0;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
    }
}
