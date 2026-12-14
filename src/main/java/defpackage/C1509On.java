package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: On, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1509On extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 5;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C3735dq c3735dq, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, C0853Ie2 c0853Ie2, C3842eE c3842eE) {
        super(0);
        this.W = c3735dq;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = c3639dU;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.X = c0853Ie2;
        this.Y = c3842eE;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.setValue(Boolean.TRUE);
                this.R.setValue("");
                AbstractC5030if3.f((WU) this.T, null, 0, new C1405Nn((CG2) this.W, (Context) this.X, (InterfaceC6123mk1) this.S, (C8322uy1) this.Y, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, this.Q, this.R, null), 3);
                break;
            case 1:
                this.Q.setValue((C3735dq) this.W);
                this.R.setValue("");
                ((InterfaceC6123mk1) this.S).setValue(Boolean.FALSE);
                Xe3.b((C3639dU) ((WU) this.T), this.Q, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, (C0853Ie2) this.X, (C3842eE) ((InterfaceC0139Bi0) this.Y), (InterfaceC6123mk1) this.S, null);
                break;
            case 2:
                C5468kJ c5468kJ = (C5468kJ) this.T;
                C4410gM c4410gM = (C4410gM) this.V;
                LJ lj = (LJ) this.W;
                Context context = (Context) this.X;
                InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.S;
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.U;
                C8322uy1 c8322uy1 = (C8322uy1) this.Y;
                String string = AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString();
                if (AbstractC8011tn2.o(string)) {
                    string = "Ye dekh ke batao.";
                }
                String str = string;
                C3064bK c3064bK = (C3064bK) interfaceC6123mk2.getValue();
                List list = (List) interfaceC6123mk3.getValue();
                c5468kJ.getClass();
                if (C5468kJ.e != null) {
                    interfaceC6123mk4.setValue(AbstractC8765wc3.h(context, R.string.toolsui_code_reply_busy, new Object[0]));
                } else {
                    C5468kJ.e = c3064bK.a;
                    C7191qj1 c7191qj1 = C5468kJ.d;
                    Context context2 = c5468kJ.a;
                    String str2 = c3064bK.a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                    for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                        arrayList.add(((C2792aJ) it.next()).a);
                    }
                    c7191qj1.S(context2, str2, new C3060bJ(jCurrentTimeMillis, true, str, arrayList));
                    AbstractC5030if3.f(C5468kJ.g, null, 0, new C5200jJ(c5468kJ, c3064bK, str, list, c4410gM, lj, null), 3);
                    interfaceC6123mk1.setValue("");
                    interfaceC6123mk3.setValue(Q50.O);
                    interfaceC6123mk4.setValue("");
                    AbstractC6494o8.o(1, c8322uy1);
                }
                break;
            case 3:
                DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
                InterfaceC6123mk1 interfaceC6123mk5 = this.Q;
                if (!((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                    interfaceC6123mk5.setValue(Boolean.TRUE);
                    AbstractC5030if3.f((WU) this.T, null, 0, new C1707Qk1((Context) this.X, (AbstractC6978px0) this.U, (InterfaceC0035Ai0) this.V, this.R, (InterfaceC6123mk1) ((InterfaceC2232Vl2) this.W), (InterfaceC6123mk1) this.S, (Context) this.Y, this.Q, null), 3);
                }
                break;
            case 4:
                Context context3 = (Context) this.Y;
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) this.S;
                Context context4 = (Context) this.X;
                C2045Tr c2045Tr = new C2045Tr(context4, (WU) this.T, this.Q, this.R, context3, interfaceC6123mk6, 7);
                AbstractC3553d83.a(context4, (String) this.U, (String) this.V, (String) this.W, c2045Tr);
                break;
            case 5:
                Kf3.f(this.Q, true);
                Context context5 = (Context) this.Y;
                Context context6 = (Context) this.X;
                InterfaceC6123mk1 interfaceC6123mk7 = this.R;
                InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) this.S;
                InterfaceC6123mk1 interfaceC6123mk9 = this.Q;
                WU wu = (WU) this.T;
                AbstractC5030if3.f(wu, null, 0, new C5226jP1(context6, interfaceC6123mk7, interfaceC6123mk8, interfaceC6123mk9, wu, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W, context5, null), 3);
                break;
            case 6:
                Fh3.c(this.Q, false);
                Boolean bool = Boolean.FALSE;
                this.R.setValue(bool);
                ((InterfaceC6123mk1) this.S).setValue(bool);
                ((InterfaceC6123mk1) this.U).setValue(bool);
                ((InterfaceC6123mk1) this.V).setValue(bool);
                ((InterfaceC6123mk1) this.W).setValue(0);
                AbstractC5030if3.f((WU) this.T, null, 0, new C7806t22(null, (S72) this.Y, (Context) this.X), 3);
                break;
            case 7:
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                this.Q.setValue(Boolean.TRUE);
                AbstractC5030if3.f((WU) this.T, null, 0, new C0841Ib2((Context) this.X, (C7955tb2) this.S, (C4410gM) this.U, (C3671db2) this.V, (InterfaceC0035Ai0) this.W, this.Q, this.R, (C8322uy1) this.Y, null), 3);
                break;
            case 8:
                Bf3.g(this.Q, true);
                AbstractC5030if3.f((WU) this.T, null, 0, new AN2((VN2) ((InterfaceC0139Bi0) this.S), (CG2) this.W, (C2628Zg2) this.U, (Context) this.X, (C9617zn0) this.V, (C2628Zg2) this.Y, this.Q, this.R, null), 3);
                break;
            case 9:
                C9238yN2 c9238yN2 = C9238yN2.a;
                C9238yN2.m0(0.4f);
                Bf3.m((C2628Zg2) this.T, (C2628Zg2) this.W, this.Q, this.R, (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.X, (InterfaceC6123mk1) this.Y);
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk10 = this.Q;
                if (!((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
                    interfaceC6123mk10.setValue(Boolean.TRUE);
                    this.R.setValue(Boolean.FALSE);
                    AbstractC5030if3.f((WU) this.T, null, 0, new XQ2((Context) this.X, (InterfaceC6289nN0) this.V, (C1833Rq) ((InterfaceC0035Ai0) this.W), (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.U, this.Q, (C8322uy1) this.Y, null), 3);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C5468kJ c5468kJ, C4410gM c4410gM, LJ lj, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C8322uy1 c8322uy1) {
        super(0);
        this.T = c5468kJ;
        this.V = c4410gM;
        this.W = lj;
        this.X = context;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.Y = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, S72 s72, Context context) {
        super(0);
        this.T = c3639dU;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.Y = s72;
        this.X = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, CG2 cg2, Context context, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.T = c3639dU;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.W = cg2;
        this.X = context;
        this.S = interfaceC6123mk3;
        this.Y = c8322uy1;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6289nN0 interfaceC6289nN0, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C8322uy1 c8322uy1) {
        super(0);
        this.T = c3639dU;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.X = context;
        this.V = interfaceC6289nN0;
        this.W = c1833Rq;
        this.S = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.Y = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, VN2 vn2, CG2 cg2, C2628Zg2 c2628Zg2, Context context, C9617zn0 c9617zn0, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.T = c3639dU;
        this.Q = interfaceC6123mk1;
        this.S = vn2;
        this.W = cg2;
        this.U = c2628Zg2;
        this.X = context;
        this.V = c9617zn0;
        this.Y = c2628Zg3;
        this.R = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, AbstractC6978px0 abstractC6978px0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, Context context2) {
        super(0);
        this.T = c3639dU;
        this.Q = interfaceC6123mk1;
        this.X = context;
        this.U = abstractC6978px0;
        this.V = interfaceC0035Ai0;
        this.R = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.S = interfaceC6123mk4;
        this.Y = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, C7955tb2 c7955tb2, C4410gM c4410gM, C3671db2 c3671db2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1) {
        super(0);
        this.T = c3639dU;
        this.Q = interfaceC6123mk1;
        this.X = context;
        this.S = c7955tb2;
        this.U = c4410gM;
        this.V = c3671db2;
        this.W = interfaceC0035Ai0;
        this.R = interfaceC6123mk2;
        this.Y = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(WU wu, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, Context context2) {
        super(0);
        this.T = wu;
        this.Q = interfaceC6123mk1;
        this.X = context;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.Y = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7) {
        super(0);
        this.T = c2628Zg2;
        this.W = c2628Zg3;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(Context context, String str, String str2, String str3, WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.X = context;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.T = wu;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.Y = context2;
        this.S = interfaceC6123mk3;
    }
}
