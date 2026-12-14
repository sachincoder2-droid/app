package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: classes.dex */
public final class FR extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FR(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, Object obj, Object obj2, Object obj3) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.R = obj2;
        this.S = obj3;
        this.W = interfaceC6123mk4;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0287  */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        boolean z;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        InterfaceC6123mk1 interfaceC6123mk2 = this.T;
        Object obj = this.S;
        UG2 ug2 = UG2.a;
        Object obj2 = this.W;
        Object obj3 = this.Q;
        Object obj4 = this.R;
        Object obj5 = this.V;
        switch (this.P) {
            case 0:
                AbstractC5030if3.f((WU) obj3, null, 0, new ER((C8179uR) obj4, (C8715wR) obj, this.T, this.U, (InterfaceC6123mk1) obj5, (InterfaceC0035Ai0) obj2, null), 3);
                break;
            case 1:
                AbstractC5030if3.f((WU) obj3, null, 0, new HR((C8179uR) obj4, (C8715wR) obj, this.T, this.U, (InterfaceC6123mk1) obj5, (Context) obj2, null), 3);
                break;
            case 2:
                AbstractC0419Ea0.d((String) obj4, (VQ0) obj, (InterfaceC6123mk1) ((InterfaceC2232Vl2) obj5), this.T, this.U, (WU) obj3, (Context) obj2, "no-check-possible");
                break;
            case 3:
                interfaceC6123mk2.setValue(Boolean.TRUE);
                interfaceC6123mk1.setValue(null);
                AbstractC5030if3.f((WU) obj3, null, 0, new C5898lv0((Context) obj4, this.S, (CG2) obj2, this.U, this.T, (InterfaceC6123mk1) obj5, null), 3);
                break;
            case 4:
                C7328rF0 c7328rF0 = (C7328rF0) obj4;
                C5453kF0 c5453kF0A = c7328rF0.a();
                if (c5453kF0A == null) {
                    z = false;
                } else if (c5453kF0A.a == EnumC5721lF0.OK) {
                    z = true;
                } else {
                    z = false;
                }
                C9126xy1 c9126xy1 = c7328rF0.f;
                if (!((Boolean) c9126xy1.getValue()).booleanValue() && c7328rF0.b()) {
                    c9126xy1.setValue(Boolean.TRUE);
                    AbstractC5030if3.f((WU) obj3, null, 0, new HF0((Context) obj, (S72) obj2, (C7328rF0) obj4, z, this.T, this.U, (InterfaceC6123mk1) obj5, null), 3);
                }
                break;
            case 5:
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                AbstractC5030if3.f((WU) obj3, null, 0, new LP0((C5730lH1) obj4, (FW1) obj, (C5734lI1) ((InterfaceC0035Ai0) obj2), this.U, (InterfaceC6123mk1) obj5, null), 3);
                break;
            case 6:
                if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    interfaceC6123mk2.setValue(Boolean.TRUE);
                    interfaceC6123mk1.setValue(null);
                    AbstractC5030if3.f((WU) obj3, null, 0, new SP0((C5730lH1) obj4, (String) obj, (InterfaceC0035Ai0) obj2, (C8322uy1) obj5, this.T, this.U, null), 3);
                }
                break;
            case 7:
                String string = AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString();
                if (string.length() > 0) {
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                    ((InterfaceC6123mk1) obj5).setValue("");
                    AbstractC5030if3.f((WU) obj3, null, 0, new BV0((C3644dV0) obj4, string, (Context) obj, (InterfaceC6123mk1) obj2, this.U, (InterfaceC6123mk1) obj5, null), 3);
                }
                break;
            case 8:
                DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
                if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    interfaceC6123mk2.setValue(Boolean.TRUE);
                    AbstractC5030if3.f((WU) obj3, null, 0, new C1499Ok1((Context) obj4, (AbstractC6978px0) obj, (InterfaceC0035Ai0) obj2, this.U, (InterfaceC6123mk1) obj5, this.T, null), 3);
                }
                break;
            case 9:
                if (!AbstractC8011tn2.o((String) interfaceC6123mk2.getValue())) {
                    Ma3.c((InterfaceC6123mk1) obj5, true);
                    interfaceC6123mk1.setValue("");
                    AbstractC5030if3.f((WU) obj3, null, 0, new C7845tA1((C5124j2) obj, (Context) obj4, this.T, (InterfaceC6123mk1) obj5, this.U, (InterfaceC6123mk1) obj2, null), 3);
                } else {
                    interfaceC6123mk1.setValue(AbstractC8765wc3.h((Context) obj4, R.string.toolsui_pc_email_first, new Object[0]));
                }
                break;
            case 10:
                interfaceC6123mk2.setValue(Boolean.FALSE);
                AbstractC5030if3.f((WU) obj3, null, 0, new CF1((C5730lH1) obj4, (String) obj, (C3971ei0) obj5, (String) obj2, this.U, null), 3);
                break;
            case 11:
                Kf3.f(interfaceC6123mk2, true);
                AbstractC5030if3.f((WU) obj3, null, 0, new C3888eP1((Context) obj4, this.U, this.T, (Context) obj, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj2, null), 3);
                break;
            case 12:
                OZ0 oz0 = (OZ0) ((InterfaceC0139Bi0) obj5);
                C3639dU c3639dU = (C3639dU) ((WU) obj3);
                float f = AbstractC5693l82.a;
                String str = (String) interfaceC6123mk2.getValue();
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC5030if3.f(c3639dU, null, 0, new C5157j82((Context) obj2, str, interfaceC6123mk1, null), 3);
                }
                InterfaceC0141Bi2 interfaceC0141Bi2 = (InterfaceC0141Bi2) obj;
                if (interfaceC0141Bi2 != null) {
                    ((C7671sY) interfaceC0141Bi2).a();
                }
                oz0.k((H52) obj4);
                break;
            case TYPE_UINT32_VALUE:
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                interfaceC6123mk2.setValue(Boolean.TRUE);
                AbstractC5030if3.f((WU) obj3, null, 0, new C0425Eb2((Context) obj4, (C7955tb2) obj, (C3671db2) obj5, (C2500Ya2) ((InterfaceC2604Za2) obj2), this.T, this.U, null), 3);
                break;
            case TYPE_ENUM_VALUE:
                Boolean bool = Boolean.TRUE;
                InterfaceC6123mk1 interfaceC6123mk3 = this.T;
                interfaceC6123mk3.setValue(bool);
                InterfaceC6123mk1 interfaceC6123mk4 = this.U;
                interfaceC6123mk4.setValue(null);
                AbstractC5030if3.f((WU) obj3, null, 0, new C7424rc2((C5281jc2) obj4, true, (InterfaceC6123mk1) obj5, interfaceC6123mk4, (InterfaceC6123mk1) obj, (InterfaceC6123mk1) obj2, interfaceC6123mk3, null), 3);
                break;
            case TYPE_SFIXED32_VALUE:
                ((InterfaceC0139Bi0) obj3).k(D63.d((C0265Cn2) obj4, (String) obj, this.T, this.U, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj2));
                break;
            default:
                C0369Dn2 c0369Dn2 = (C0369Dn2) obj3;
                interfaceC6123mk2.setValue(c0369Dn2.a);
                interfaceC6123mk1.setValue(c0369Dn2.b);
                ((InterfaceC6123mk1) obj5).setValue(c0369Dn2.c);
                ((InterfaceC6123mk1) obj4).setValue(c0369Dn2.d);
                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj;
                if (AbstractC8011tn2.o((String) interfaceC6123mk5.getValue())) {
                    interfaceC6123mk5.setValue(c0369Dn2.a);
                }
                ((InterfaceC6123mk1) obj2).setValue(Boolean.FALSE);
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FR(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C5281jc2 c5281jc2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.P = 14;
        this.Q = c3639dU;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.R = c5281jc2;
        this.V = interfaceC6123mk3;
        this.S = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FR(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Object obj, Object obj2, Object obj3, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(0);
        this.P = i;
        this.Q = c3639dU;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.R = obj;
        this.S = obj2;
        this.W = obj3;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FR(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, AbstractC6978px0 abstractC6978px0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 8;
        this.Q = c3639dU;
        this.T = interfaceC6123mk1;
        this.R = context;
        this.S = abstractC6978px0;
        this.W = interfaceC0035Ai0;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FR(WU wu, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, Context context2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(0);
        this.P = 11;
        this.Q = wu;
        this.T = interfaceC6123mk1;
        this.R = context;
        this.U = interfaceC6123mk2;
        this.S = context2;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FR(WU wu, InterfaceC6123mk1 interfaceC6123mk1, Object obj, Object obj2, Object obj3, Object obj4, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.T = interfaceC6123mk1;
        this.R = obj;
        this.S = obj2;
        this.V = obj3;
        this.W = obj4;
        this.U = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FR(C7328rF0 c7328rF0, C3639dU c3639dU, Context context, S72 s72, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 4;
        this.R = c7328rF0;
        this.Q = c3639dU;
        this.S = context;
        this.W = s72;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FR(H52 h52, InterfaceC0141Bi2 interfaceC0141Bi2, OZ0 oz0, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.P = 12;
        this.R = h52;
        this.S = interfaceC0141Bi2;
        this.V = oz0;
        this.Q = c3639dU;
        this.T = interfaceC6123mk1;
        this.W = context;
        this.U = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FR(Context context, WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C5124j2 c5124j2, InterfaceC6123mk1 interfaceC6123mk4) {
        super(0);
        this.P = 9;
        this.R = context;
        this.Q = wu;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.S = c5124j2;
        this.W = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FR(Object obj, Object obj2, Object obj3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Object obj4, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FR(String str, VQ0 vq0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, WU wu, Context context) {
        super(0);
        this.P = 2;
        this.R = str;
        this.S = vq0;
        this.V = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.Q = wu;
        this.W = context;
    }
}
