package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3430ch extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(C3639dU c3639dU, C8179uR c8179uR, C8715wR c8715wR, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(0);
        this.P = 2;
        this.S = c3639dU;
        this.V = c8179uR;
        this.X = c8715wR;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.U = context;
        this.T = interfaceC6123mk3;
        this.W = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        String string;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorRemove;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
        UG2 ug2 = UG2.a;
        Object obj = this.S;
        Object obj2 = this.U;
        Object obj3 = this.X;
        Object obj4 = this.T;
        Object obj5 = this.W;
        Object obj6 = this.V;
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                if (((Number) interfaceC6123mk3.getValue()).intValue() == 0) {
                    InterfaceC6123mk1 interfaceC6123mk4 = this.R;
                    interfaceC6123mk4.setValue(null);
                    interfaceC6123mk3.setValue(1);
                    AbstractC5030if3.f((WU) obj, null, 0, new C4233fh((Context) obj2, (InterfaceC2142Up0) obj6, (InterfaceC0035Ai0) obj5, (PN1) obj3, interfaceC6123mk3, (InterfaceC6123mk1) obj4, interfaceC6123mk4, null), 3);
                }
                break;
            case 1:
                InterfaceC6123mk1 interfaceC6123mk5 = this.Q;
                Xe3.b((C3639dU) ((WU) obj), (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj2, (InterfaceC6123mk1) obj6, (C0853Ie2) obj5, (C3842eE) ((InterfaceC0139Bi0) obj3), interfaceC6123mk5, ((Boolean) interfaceC6123mk5.getValue()).booleanValue() ? (String) interfaceC6123mk1.getValue() : null);
                break;
            case 2:
                AbstractC5030if3.f((WU) obj, null, 0, new DR((C8179uR) obj6, (C8715wR) obj3, this.Q, this.R, (Context) obj2, (InterfaceC6123mk1) obj4, (InterfaceC0035Ai0) obj5, null), 3);
                break;
            case 3:
                ((T40) obj).b().edit().clear().apply();
                interfaceC6123mk2.setValue("");
                interfaceC6123mk1.setValue("");
                ((InterfaceC6123mk1) obj4).setValue("");
                ((InterfaceC6123mk1) obj2).setValue("");
                ((InterfaceC6123mk1) obj6).setValue("");
                ((InterfaceC6123mk1) obj5).setValue("");
                ((InterfaceC6123mk1) obj3).setValue(null);
                break;
            case 4:
                interfaceC6123mk2.setValue(Boolean.TRUE);
                interfaceC6123mk1.setValue(null);
                AbstractC5030if3.f((WU) obj, null, 0, new C2954av0((CG2) obj6, (C8030ts1) obj5, (Context) obj2, (InterfaceC6123mk1) obj4, this.R, this.Q, (InterfaceC6123mk1) obj3, null), 3);
                break;
            case 5:
                C0615Fx0 c0615Fx0 = (C0615Fx0) obj2;
                if (c0615Fx0 == null || (string = c0615Fx0.a) == null) {
                    string = UUID.randomUUID().toString();
                }
                String str = string;
                String string2 = AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString();
                ((InterfaceC0139Bi0) obj).k(new C0615Fx0(str, AbstractC8011tn2.o(string2) ? (String) obj6 : string2, (String) interfaceC6123mk1.getValue(), AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) obj4).getValue()).toString(), AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) obj5).getValue()).toString(), AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) obj3).getValue()).toString(), c0615Fx0 != null ? c0615Fx0.g : true));
                break;
            case 6:
                C0303Cx0 c0303Cx0 = (C0303Cx0) obj;
                interfaceC6123mk2.setValue(c0303Cx0.a);
                interfaceC6123mk1.setValue(c0303Cx0.b);
                ((InterfaceC6123mk1) obj4).setValue(c0303Cx0.c);
                ((InterfaceC6123mk1) obj2).setValue(c0303Cx0.d);
                ((InterfaceC6123mk1) obj6).setValue(c0303Cx0.e);
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj5;
                if (AbstractC8011tn2.o((String) interfaceC6123mk6.getValue())) {
                    interfaceC6123mk6.setValue(c0303Cx0.a);
                }
                ((InterfaceC6123mk1) obj3).setValue(Boolean.FALSE);
                break;
            case 7:
                if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    interfaceC6123mk2.setValue(Boolean.TRUE);
                    interfaceC6123mk1.setValue(((CG2) obj6).a(new Object[0], R.string.settings_voice_images_generating));
                    ((InterfaceC6123mk1) obj4).setValue(Boolean.FALSE);
                    ((InterfaceC6123mk1) obj5).setValue(null);
                    AbstractC5030if3.f((WU) obj, null, 0, new C1342Mx0((Context) obj2, (S72) obj3, (CG2) obj6, (InterfaceC6123mk1) obj4, this.R, (InterfaceC6123mk1) obj5, this.Q, null), 3);
                }
                break;
            case 8:
                AbstractC5030if3.f((WU) obj, null, 0, new FV0((C3644dV0) obj2, this.Q, (InterfaceC6123mk1) ((InterfaceC2232Vl2) obj6), (InterfaceC6123mk1) ((InterfaceC2232Vl2) obj5), this.R, (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj3, null), 3);
                break;
            case 9:
                C4045f00 c4045f00 = (C4045f00) obj5;
                C3166bh2 c3166bh2 = (C3166bh2) obj6;
                Object obj7 = c3166bh2.get(c4045f00.a.a);
                Boolean bool = Boolean.TRUE;
                if (!AbstractC2894ag3.b(obj7, bool)) {
                    c3166bh2.put(c4045f00.a.a, bool);
                    AbstractC5030if3.f((WU) obj, null, 0, new C7572s91((C0853Ie2) obj3, (C4045f00) obj5, (C3166bh2) obj6, (Context) obj2, this.Q, this.R, (InterfaceC6123mk1) obj4, null), 3);
                }
                break;
            case 10:
                Kf3.f(interfaceC6123mk2, true);
                WU wu = (WU) obj;
                AbstractC5030if3.f(wu, null, 0, new C4960iP1((Context) obj2, (Context) obj6, this.Q, this.R, wu, (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj3, null), 3);
                break;
            case 11:
                if (((List) interfaceC6123mk2.getValue()) != null) {
                    interfaceC6123mk2.setValue(null);
                    interfaceC6123mk1.setValue(null);
                } else {
                    C4309fz1 c4309fz1 = C4309fz1.a;
                    Context context = (Context) obj2;
                    SharedPreferences sharedPreferencesR = c4309fz1.r(context);
                    if (sharedPreferencesR != null && (editorEdit2 = sharedPreferencesR.edit()) != null && (editorRemove = editorEdit2.remove("pattern")) != null) {
                        editorRemove.apply();
                    }
                    c4309fz1.s(context);
                    if (!c4309fz1.g(context)) {
                        SharedPreferences sharedPreferencesR2 = c4309fz1.r(context);
                        if (sharedPreferencesR2 != null && (editorEdit = sharedPreferencesR2.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("enabled", false)) != null) {
                            editorPutBoolean.apply();
                        }
                        C4309fz1.t(context, false);
                    }
                    AbstractC3806e6.c("PATTERN forgotten");
                    ((InterfaceC6123mk1) obj4).setValue(Q50.O);
                    ((InterfaceC6123mk1) obj).setValue(Boolean.valueOf(c4309fz1.k(context)));
                    ((InterfaceC6123mk1) obj6).setValue(null);
                    AbstractC7718sh3.b(interfaceC6123mk1, (InterfaceC6123mk1) obj5, AbstractC8765wc3.h(context, R.string.settings_safety_screenlock_note_pattern_cleared, new Object[0]), EnumC4567gx.O);
                }
                InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) obj3;
                interfaceC6123mk7.setValue(Integer.valueOf(((Number) interfaceC6123mk7.getValue()).intValue() + 1));
                break;
            case 12:
                if ((!AbstractC8011tn2.o((String) interfaceC6123mk2.getValue())) && (!AbstractC8011tn2.o((String) interfaceC6123mk1.getValue()))) {
                    String string3 = AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString();
                    String string4 = AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString();
                    Integer numJ = AbstractC7743sn2.j(10, (String) ((InterfaceC6123mk1) obj4).getValue());
                    Integer numValueOf = Integer.valueOf(numJ != null ? AbstractC9316yf3.i(numJ.intValue(), 1, 99) : 5);
                    Boolean bool2 = (Boolean) ((InterfaceC6123mk1) obj2).getValue();
                    bool2.booleanValue();
                    Boolean bool3 = (Boolean) ((InterfaceC6123mk1) obj6).getValue();
                    bool3.booleanValue();
                    Boolean bool4 = (Boolean) ((InterfaceC6123mk1) obj5).getValue();
                    bool4.booleanValue();
                    Boolean bool5 = (Boolean) ((InterfaceC6123mk1) obj3).getValue();
                    bool5.booleanValue();
                    ((InterfaceC0971Ji0) obj).d(string3, string4, numValueOf, bool2, bool3, bool4, bool5);
                }
                break;
            case TYPE_UINT32_VALUE:
                TM2.c(interfaceC6123mk2, false);
                if (((EnumC2746a8) obj) != null) {
                    ArrayList arrayList = AbstractC6827pN2.a;
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                    ((InterfaceC6123mk1) obj4).setValue("");
                    ((InterfaceC6123mk1) obj2).setValue("");
                    AbstractC6827pN2.k((InterfaceC6123mk1) obj6, false);
                    ((InterfaceC6123mk1) obj5).setValue(null);
                    ((InterfaceC6123mk1) obj3).setValue(null);
                }
                break;
            case TYPE_ENUM_VALUE:
                Boolean bool6 = Boolean.TRUE;
                InterfaceC6123mk1 interfaceC6123mk8 = this.Q;
                interfaceC6123mk8.setValue(bool6);
                InterfaceC6123mk1 interfaceC6123mk9 = this.R;
                interfaceC6123mk9.setValue("");
                AbstractC5030if3.f((WU) obj, null, 0, new GN2((Context) obj2, (CG2) obj6, (C2628Zg2) obj5, interfaceC6123mk8, interfaceC6123mk9, (C2628Zg2) obj3, (InterfaceC6123mk1) obj4, null), 3);
                break;
            default:
                interfaceC6123mk2.setValue(Boolean.TRUE);
                interfaceC6123mk1.setValue("");
                AbstractC5030if3.f((WU) obj, null, 0, new NN2((Context) obj2, (String) obj4, (C2628Zg2) obj6, (CG2) obj5, this.Q, (List) obj3, null), 3);
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(C3639dU c3639dU, C3644dV0 c3644dV0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(0);
        this.P = 8;
        this.S = c3639dU;
        this.U = c3644dV0;
        this.Q = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.R = interfaceC6123mk4;
        this.T = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, CG2 cg2, C8030ts1 c8030ts1, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(0);
        this.P = 4;
        this.S = c3639dU;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.V = cg2;
        this.W = c8030ts1;
        this.U = context;
        this.T = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3430ch(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, Object obj, Object obj2, Object obj3, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(0);
        this.P = i;
        this.S = c3639dU;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.U = context;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.T = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, String str, C2628Zg2 c2628Zg2, CG2 cg2, List list) {
        super(0);
        this.P = 15;
        this.S = wu;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.U = context;
        this.T = str;
        this.V = c2628Zg2;
        this.W = cg2;
        this.X = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(WU wu, InterfaceC6123mk1 interfaceC6123mk1, Context context, Context context2, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.P = 10;
        this.S = wu;
        this.Q = interfaceC6123mk1;
        this.U = context;
        this.V = context2;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = interfaceC6123mk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(InterfaceC0139Bi0 interfaceC0139Bi0, C0615Fx0 c0615Fx0, InterfaceC6123mk1 interfaceC6123mk1, String str, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.P = 5;
        this.S = interfaceC0139Bi0;
        this.U = c0615Fx0;
        this.Q = interfaceC6123mk1;
        this.V = str;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = interfaceC6123mk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, C0853Ie2 c0853Ie2, C3842eE c3842eE) {
        super(0);
        this.P = 1;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = c3639dU;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = c0853Ie2;
        this.X = c3842eE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, Context context) {
        super(0);
        this.P = 11;
        this.U = context;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.S = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(C3166bh2 c3166bh2, C4045f00 c4045f00, C3639dU c3639dU, C0853Ie2 c0853Ie2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 9;
        this.V = c3166bh2;
        this.W = c4045f00;
        this.S = c3639dU;
        this.X = c0853Ie2;
        this.U = context;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3430ch(CG2 cg2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, Context context, S72 s72) {
        super(0);
        this.P = 7;
        this.V = cg2;
        this.S = c3639dU;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.U = context;
        this.X = s72;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3430ch(Object obj, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, int i) {
        super(0);
        this.P = i;
        this.S = obj;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
    }
}
