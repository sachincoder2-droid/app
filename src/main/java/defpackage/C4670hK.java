package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: hK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4670hK extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4670hK(EnumC2746a8 enumC2746a8, Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk8, String str) {
        super(3);
        this.Y = enumC2746a8;
        this.Q = context;
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Z = interfaceC6123mk7;
        this.a0 = c1833Rq;
        this.b0 = interfaceC6123mk8;
        this.c0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object nu1;
        switch (this.P) {
            case 0:
                NM nm = (NM) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ.g(nm) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    int iH = ((C8322uy1) this.Y).h();
                    long j = C8427vM.g;
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC1632Pr2.c(iH, null, j, C4506gi.c().p, null, null, ZF2.m(-1100281873, c7639sQ, new C3599dK(0, this.S, (C8322uy1) this.Y)), c7639sQ, 1573248);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = 14;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                    c7639sQ.b0(940428788);
                    if (((C8322uy1) this.Y).h() == 1) {
                        Fh3.a(0, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.r(false);
                        c7639sQ.b0(940431929);
                        if (((C8322uy1) this.Y).h() == 2) {
                            Bh3.a((List) this.T.getValue(), nm.a(c2527Yh1, true), c7639sQ, 8);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.r(false);
                            c7639sQ.b0(940441199);
                            if (((C8322uy1) this.Y).h() == 3) {
                                List list = (List) this.T.getValue();
                                c7639sQ.b0(940448846);
                                C8322uy1 c8322uy1 = (C8322uy1) this.Z;
                                Object objQ = c7639sQ.Q();
                                if (objQ == C6300nQ.a) {
                                    objQ = new C8250uh(14, c8322uy1);
                                    c7639sQ.l0(objQ);
                                }
                                c7639sQ.r(false);
                                AbstractC1984Tb2.e(list, (InterfaceC0035Ai0) objQ, c7639sQ, 56);
                                c7639sQ.r(false);
                            } else {
                                c7639sQ.r(false);
                                String strI = AbstractC5952m63.i(R.string.toolsui_code_intro, c7639sQ);
                                c4506gi.a();
                                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                                c4506gi.a();
                                float f2 = 16;
                                IH.f(d.d(c2527Yh1, 1.0f), RW1.b(f2), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(919706315, c7639sQ, new C0858Ig(this.Q, this.U, (BU0) this.a0, 7)), c7639sQ, 196614, 24);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                                c7639sQ.b0(940533301);
                                if (((List) this.T.getValue()).isEmpty()) {
                                    String strI2 = AbstractC5952m63.i(R.string.toolsui_code_projects_empty, c7639sQ);
                                    c4506gi.a();
                                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                                    c7639sQ.r(false);
                                } else {
                                    boolean z = 0;
                                    c7639sQ.r(false);
                                    c7639sQ.b0(940543427);
                                    List<C3064bK> list2 = (List) this.T.getValue();
                                    C8322uy1 c8322uy2 = (C8322uy1) this.Z;
                                    C4410gM c4410gM = (C4410gM) this.b0;
                                    InterfaceC6123mk1 interfaceC6123mk1 = this.V;
                                    Context context = this.Q;
                                    InterfaceC6123mk1 interfaceC6123mk2 = this.W;
                                    WU wu = this.R;
                                    HK hk = (HK) this.c0;
                                    InterfaceC6123mk1 interfaceC6123mk3 = this.X;
                                    for (C3064bK c3064bK : list2) {
                                        String str = c3064bK.a;
                                        int iH2 = c8322uy2.h();
                                        c7639sQ.b0(1576922281);
                                        boolean zG = c7639sQ.g(str) | c7639sQ.e(iH2);
                                        Object objQ2 = c7639sQ.Q();
                                        if (zG || objQ2 == C6300nQ.a) {
                                            try {
                                                nu1 = Integer.valueOf(C4410gM.h(c4410gM, c3064bK.a).size());
                                            } catch (Throwable th) {
                                                nu1 = new NU1(th);
                                            }
                                            Object objValueOf = Integer.valueOf((int) z);
                                            if (nu1 instanceof NU1) {
                                                nu1 = objValueOf;
                                            }
                                            objQ2 = Integer.valueOf(((Number) nu1).intValue());
                                            c7639sQ.l0(objQ2);
                                            break;
                                        }
                                        int iIntValue2 = ((Number) objQ2).intValue();
                                        c7639sQ.r(z);
                                        C3639dU c3639dU = (C3639dU) wu;
                                        InterfaceC6123mk1 interfaceC6123mk4 = interfaceC6123mk3;
                                        Jh3.e(c3064bK, iIntValue2, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), new D1(20, context, c3064bK), new C3866eK(c3064bK, interfaceC6123mk2, 0), new C2397Xb(c3639dU, hk, c3064bK, context, c8322uy2, 4), new C6727p1(c3639dU, interfaceC6123mk1, hk, c3064bK, context, c8322uy2), new C3866eK(c3064bK, interfaceC6123mk4, 1), c7639sQ, 8);
                                        AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, 12));
                                        interfaceC6123mk3 = interfaceC6123mk4;
                                        interfaceC6123mk1 = interfaceC6123mk1;
                                        c4410gM = c4410gM;
                                        wu = wu;
                                        interfaceC6123mk2 = interfaceC6123mk2;
                                        context = context;
                                        z = 0;
                                    }
                                    c7639sQ.r(z);
                                    c7639sQ.b0(940620741);
                                    Context context2 = this.Q;
                                    Object objQ3 = c7639sQ.Q();
                                    Object obj4 = C6300nQ.a;
                                    if (objQ3 == obj4) {
                                        objQ3 = LJ.b.k(context2);
                                        c7639sQ.l0(objQ3);
                                    }
                                    LJ lj = (LJ) objQ3;
                                    c7639sQ.r(false);
                                    int iH3 = ((C8322uy1) this.Z).h();
                                    c7639sQ.b0(940622565);
                                    boolean zE = c7639sQ.e(iH3);
                                    Object objQ4 = c7639sQ.Q();
                                    if (zE || objQ4 == obj4) {
                                        synchronized (lj) {
                                            objQ4 = AbstractC6552oM.e0(lj.b().a);
                                        }
                                        c7639sQ.l0(objQ4);
                                    }
                                    c7639sQ.r(false);
                                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 8));
                                    C4506gi.a.a();
                                    IH.f(d.d(c2527Yh2, 1.0f), RW1.b(f2), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(1297502018, c7639sQ, new C8880x3((List) objQ4, lj, this.Q, (C8322uy1) this.Z, 9)), c7639sQ, 196614, 24);
                                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 12));
                                }
                            }
                        }
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    c7639sQ2.b0(1969276203);
                    for (EnumC2746a8 enumC2746a8 : AbstractC6827pN2.a) {
                        AbstractC0630Gb.b(ZF2.m(-1859652207, c7639sQ2, new C9009xX1(enumC2746a8, 14)), new Z40(enumC2746a8, this.Q, (C3639dU) this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Z, (C1833Rq) ((InterfaceC0035Ai0) this.a0), (InterfaceC6123mk1) this.b0), null, null, null, false, null, null, null, c7639sQ2, 6, 508);
                    }
                    c7639sQ2.r(false);
                    JN jnM = ZF2.m(-1550121608, c7639sQ2, new C2237Vn((String) this.c0, 27));
                    c7639sQ2.b0(1969308937);
                    boolean zG2 = c7639sQ2.g((EnumC2746a8) this.Y);
                    Object objQ5 = c7639sQ2.Q();
                    if (zG2 || objQ5 == C6300nQ.a) {
                        objQ5 = new C3430ch((EnumC2746a8) this.Y, this.S, this.T, this.U, this.V, this.W, this.X, this.Z, 13);
                        c7639sQ2.l0(objQ5);
                    }
                    c7639sQ2.r(false);
                    AbstractC0630Gb.b(jnM, (InterfaceC0035Ai0) objQ5, null, null, null, false, null, null, null, c7639sQ2, 6, 508);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4670hK(C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy2, Context context, InterfaceC6123mk1 interfaceC6123mk3, BU0 bu0, C4410gM c4410gM, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, C3639dU c3639dU, HK hk, InterfaceC6123mk1 interfaceC6123mk6) {
        super(3);
        this.Y = c8322uy1;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.Z = c8322uy2;
        this.Q = context;
        this.U = interfaceC6123mk3;
        this.a0 = bu0;
        this.b0 = c4410gM;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.R = c3639dU;
        this.c0 = hk;
        this.X = interfaceC6123mk6;
    }
}
