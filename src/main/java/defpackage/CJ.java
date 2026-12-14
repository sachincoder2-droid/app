package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class CJ extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ YJ R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ List a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ C8322uy1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJ(String str, String str2, YJ yj, boolean z, String str3, int i, int i2, long j, Context context, String str4, List list, List list2, String str5, int i3, C8322uy1 c8322uy1) {
        super(3);
        this.P = str;
        this.Q = str2;
        this.R = yj;
        this.S = z;
        this.T = str3;
        this.U = i;
        this.V = i2;
        this.W = j;
        this.X = context;
        this.Y = str4;
        this.Z = list;
        this.a0 = list2;
        this.b0 = str5;
        this.c0 = i3;
        this.d0 = c8322uy1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x022f  */
    /* JADX WARN: Code duplicated, block: B:75:0x027d  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        long j;
        C2527Yh1 c2527Yh1;
        boolean z;
        int i2;
        int i3;
        String str;
        long j2;
        C2527Yh1 c2527Yh2;
        float f;
        String str2;
        C2527Yh1 c2527Yh3;
        C2527Yh1 c2527Yh4;
        C7639sQ c7639sQ;
        boolean z2;
        int i4;
        C2527Yh1 c2527Yh5;
        C7639sQ c7639sQ2;
        boolean z3;
        C7639sQ c7639sQ3 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
            c7639sQ3.V();
        } else {
            C2527Yh1 c2527Yh6 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(c2527Yh6, 16);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ3, 0);
            int i5 = c7639sQ3.P;
            AB1 ab1N = c7639sQ3.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1M);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z4 = c7639sQ3.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ3.f0();
            if (c7639sQ3.O) {
                c7639sQ3.m(c4643hD0);
            } else {
                c7639sQ3.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ3, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ3, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ3, i5, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ3, mp4, interfaceC3170bi1C);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
            int i6 = c7639sQ3.P;
            AB1 ab1N2 = c7639sQ3.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ3, c2527Yh6);
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ3.f0();
            if (c7639sQ3.O) {
                c7639sQ3.m(c4643hD0);
            } else {
                c7639sQ3.o0();
            }
            Ve3.g(c7639sQ3, mp, c3118bX1B);
            Ve3.g(c7639sQ3, mp2, ab1N2);
            if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ3, i6, mp3);
            }
            Ve3.g(c7639sQ3, mp4, interfaceC3170bi1C2);
            C6986pz0 c6986pz0W = AbstractC6726p03.w();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0W, null, d.l(c2527Yh6, 18), C4506gi.c().q, c7639sQ3, 432, 0);
            float f2 = 8;
            AbstractC4857i13.a(c7639sQ3, d.l(c2527Yh6, f2));
            String strI = AbstractC5952m63.i(R.string.toolsui_code_coding_agent, c7639sQ3);
            c4506gi.a();
            long j3 = C4506gi.c().p;
            C6536oI c6536oI = C6536oI.Z;
            DA2.b(strI, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ3, 0, 0, 65530);
            c7639sQ3.r(true);
            AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh6, f2));
            String str3 = this.P;
            if (AbstractC8011tn2.o(str3)) {
                c7639sQ3.b0(507393953);
                String strI2 = AbstractC5952m63.i(R.string.toolsui_code_nothing_building, c7639sQ3);
                c4506gi.a();
                DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ3, 0, 0, 65530);
                c7639sQ3.r(false);
                c7639sQ = c7639sQ3;
            } else {
                c7639sQ3.b0(507821133);
                c4506gi.a();
                DA2.b(str3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ3, 0, 0, 65530);
                float f3 = 2;
                AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh6, f3));
                String str4 = this.Q;
                switch (str4) {
                    case "failed":
                        i = R.string.toolsui_code_st_not_finished;
                        break;
                    case "done":
                        i = R.string.toolsui_code_st_finished;
                        break;
                    case "asked":
                        i = R.string.toolsui_code_st_asked;
                        break;
                    case "cancelled":
                        i = R.string.toolsui_code_st_cancelled;
                        break;
                    case "running":
                        i = R.string.toolsui_code_st_running;
                        break;
                    default:
                        i = R.string.toolsui_code_st_idle;
                        break;
                }
                String strI3 = AbstractC5952m63.i(i, c7639sQ3);
                switch (str4) {
                    case "failed":
                        c4506gi.a();
                        j = C4506gi.c().k;
                        break;
                    case "done":
                        c4506gi.a();
                        j = C4506gi.c().n;
                        break;
                    case "asked":
                        c4506gi.a();
                        j = C4506gi.c().m;
                        break;
                    case "running":
                        c4506gi.a();
                        j = C4506gi.c().k;
                        break;
                    default:
                        c4506gi.a();
                        j = C4506gi.c().q;
                        break;
                }
                DA2.b(strI3, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ3, 0, 0, 65530);
                C7639sQ c7639sQ4 = c7639sQ3;
                c7639sQ4.b0(-1923261840);
                String strConcat = "";
                YJ yj = this.R;
                if (yj == null) {
                    c2527Yh1 = c2527Yh6;
                    z = false;
                } else {
                    String strH = AbstractC7896tN0.h(c2527Yh6, 12, c7639sQ4, R.string.toolsui_code_plan, c7639sQ4);
                    int iC = yj.c();
                    List<PE1> list = yj.b;
                    String strJ = AbstractC5952m63.j(R.string.toolsui_code_done_count, new Object[]{iC + "/" + list.size()}, c7639sQ4);
                    c7639sQ4.b0(-1923252569);
                    int i7 = this.c0;
                    String strH2 = i7 > 0 ? AbstractC1329Mu.h("  ·  ", AbstractC5952m63.j(R.string.toolsui_code_carried, new Object[]{String.valueOf(i7)}, c7639sQ4)) : "";
                    c7639sQ4.r(false);
                    c4506gi.a();
                    DA2.b(strH + "  ·  " + strJ + strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ4, 0, 0, 65530);
                    C2527Yh1 c2527Yh7 = c2527Yh6;
                    C7639sQ c7639sQ5 = c7639sQ4;
                    AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh7, 4));
                    c7639sQ5.b0(-1923242053);
                    for (PE1 pe1 : list) {
                        int iOrdinal = pe1.d.ordinal();
                        if (iOrdinal != 0) {
                            i3 = 1;
                            if (iOrdinal != 1) {
                                i2 = 2;
                                if (iOrdinal == 2) {
                                    str = "[x]";
                                } else {
                                    if (iOrdinal != 3) {
                                        throw new C6288nN();
                                    }
                                    str = "[!]";
                                }
                            } else {
                                i2 = 2;
                                str = "[>]";
                            }
                        } else {
                            i2 = 2;
                            i3 = 1;
                            str = "[ ]";
                        }
                        StringBuilder sbI = AbstractC6079mb1.i(str, "  ");
                        sbI.append(pe1.b);
                        String string = sbI.toString();
                        int iOrdinal2 = pe1.d.ordinal();
                        if (iOrdinal2 == 0) {
                            C4506gi.a.a();
                            j2 = C4506gi.c().q;
                        } else if (iOrdinal2 == i3) {
                            C4506gi.a.a();
                            j2 = C4506gi.c().k;
                        } else if (iOrdinal2 == i2) {
                            C4506gi.a.a();
                            j2 = C4506gi.c().q;
                        } else {
                            if (iOrdinal2 != 3) {
                                throw new C6288nN();
                            }
                            C4506gi.a.a();
                            j2 = C4506gi.c().k;
                        }
                        C7639sQ c7639sQ6 = c7639sQ5;
                        DA2.b(string, a.q(c2527Yh7, 0.0f, 0.0f, 0.0f, f3, 7), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ6, 48, 0, 65528);
                        c7639sQ5 = c7639sQ6;
                        c2527Yh7 = c2527Yh7;
                    }
                    c2527Yh1 = c2527Yh7;
                    c7639sQ4 = c7639sQ5;
                    z = false;
                    c7639sQ4.r(false);
                }
                c7639sQ4.r(z);
                c7639sQ4.b0(-1923216846);
                if (this.S) {
                    C2527Yh1 c2527Yh8 = c2527Yh1;
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh8, 10));
                    c7639sQ4.b0(-1923215406);
                    String str5 = this.T;
                    if (!AbstractC8011tn2.o(str5)) {
                        String strJ2 = AbstractC5952m63.j(R.string.toolsui_code_working_now, new Object[]{str5}, c7639sQ4);
                        C4506gi.a.a();
                        C7639sQ c7639sQ7 = c7639sQ4;
                        DA2.b(strJ2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ7, 0, 0, 65530);
                        i4 = 6;
                        c2527Yh5 = c2527Yh8;
                        c7639sQ2 = c7639sQ7;
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh5, 6));
                        z3 = false;
                    } else {
                        i4 = 6;
                        c2527Yh5 = c2527Yh8;
                        c7639sQ2 = c7639sQ4;
                        z3 = z;
                    }
                    c7639sQ2.r(z3);
                    c7639sQ2.b0(-1923192207);
                    int i8 = this.U;
                    if (i8 > 0) {
                        C4506gi c4506gi2 = C4506gi.a;
                        c4506gi2.a();
                        long j4 = C4506gi.c().k;
                        c4506gi2.a();
                        long j5 = C4506gi.c().h;
                        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh5, 1.0f);
                        c7639sQ2.b0(-1923188439);
                        int i9 = this.V;
                        boolean zE = c7639sQ2.e(i9) | c7639sQ2.e(i8);
                        Object objQ = c7639sQ2.Q();
                        if (zE || objQ == C6300nQ.a) {
                            objQ = new BJ(i9, i8, 0);
                            c7639sQ2.l0(objQ);
                        }
                        c7639sQ2.r(z3);
                        AbstractC3341cM1.b((InterfaceC0035Ai0) objQ, interfaceC3170bi1D, j4, j5, 0, 0.0f, null, c7639sQ2, 48, 112);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh5, i4));
                        String strJ3 = AbstractC5952m63.j(R.string.toolsui_code_turn, new Object[]{i9 + "/" + i8}, c7639sQ2);
                        long j6 = this.W;
                        if (j6 > 0) {
                            this.d0.h();
                            long jC = AbstractC9316yf3.c(System.currentTimeMillis() - j6, 0L);
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            long minutes = timeUnit.toMinutes(jC);
                            long seconds = timeUnit.toSeconds(jC) % ((long) 60);
                            Context context = this.X;
                            strConcat = "  ·  ".concat(minutes > 0 ? AbstractC8765wc3.h(context, R.string.toolsui_code_elapsed_ms, String.valueOf(minutes), String.valueOf(seconds)) : AbstractC8765wc3.h(context, R.string.toolsui_code_elapsed_s, String.valueOf(seconds)));
                        }
                        c4506gi2.a();
                        C7639sQ c7639sQ8 = c7639sQ2;
                        DA2.b(strJ3 + strConcat, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ8, 0, 0, 65530);
                        c7639sQ4 = c7639sQ8;
                        z = false;
                    } else {
                        z = z3;
                        c7639sQ4 = c7639sQ2;
                    }
                    c7639sQ4.r(z);
                    String str6 = this.Y;
                    if (!AbstractC8011tn2.o(str6)) {
                        C2527Yh1 c2527Yh9 = c2527Yh5;
                        AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh9, 4));
                        C4506gi.a.a();
                        c2527Yh2 = c2527Yh9;
                        C7639sQ c7639sQ9 = c7639sQ4;
                        DA2.b(str6, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ9, 0, 0, 65530);
                        c7639sQ4 = c7639sQ9;
                        z = false;
                    } else {
                        c2527Yh2 = c2527Yh5;
                    }
                } else {
                    c2527Yh2 = c2527Yh1;
                }
                c7639sQ4.r(z);
                c7639sQ4.b0(-1923156186);
                List list2 = this.Z;
                if (!list2.isEmpty()) {
                    C2527Yh1 c2527Yh10 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh10, 10));
                    String strJ4 = AbstractC5952m63.j(R.string.toolsui_code_files, new Object[]{String.valueOf(list2.size())}, c7639sQ4);
                    C4506gi.a.a();
                    String str7 = "· ";
                    C7639sQ c7639sQ10 = c7639sQ4;
                    DA2.b(strJ4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ10, 0, 0, 65530);
                    float f4 = f3;
                    C2527Yh1 c2527Yh11 = c2527Yh10;
                    C7639sQ c7639sQ11 = c7639sQ10;
                    AbstractC4857i13.a(c7639sQ11, d.f(c2527Yh11, f4));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String str8 = str7;
                        String strH3 = AbstractC1329Mu.h(str8, (String) it.next());
                        C4506gi.a.a();
                        C7639sQ c7639sQ12 = c7639sQ11;
                        DA2.b(strH3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ12, 0, 0, 65530);
                        c7639sQ11 = c7639sQ12;
                        str7 = str8;
                        c2527Yh11 = c2527Yh11;
                        f4 = f4;
                    }
                    c2527Yh3 = c2527Yh11;
                    f = f4;
                    str2 = str7;
                    c7639sQ4 = c7639sQ11;
                    z = false;
                } else {
                    f = f3;
                    str2 = "· ";
                    c2527Yh3 = c2527Yh2;
                }
                c7639sQ4.r(z);
                c7639sQ4.b0(-1923123002);
                List list3 = this.a0;
                if (!list3.isEmpty()) {
                    C2527Yh1 c2527Yh12 = c2527Yh3;
                    String strH4 = AbstractC7896tN0.h(c2527Yh12, 12, c7639sQ4, R.string.toolsui_code_what_happened, c7639sQ4);
                    C4506gi.a.a();
                    C7639sQ c7639sQ13 = c7639sQ4;
                    DA2.b(strH4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ13, 0, 0, 65530);
                    float f5 = f;
                    C2527Yh1 c2527Yh13 = c2527Yh12;
                    C7639sQ c7639sQ14 = c7639sQ13;
                    AbstractC4857i13.a(c7639sQ14, d.f(c2527Yh13, f5));
                    Iterator it2 = AbstractC6552oM.m0(12, list3).iterator();
                    while (it2.hasNext()) {
                        String str9 = str2;
                        String strH5 = AbstractC1329Mu.h(str9, (String) it2.next());
                        C4506gi.a.a();
                        C7639sQ c7639sQ15 = c7639sQ14;
                        DA2.b(strH5, a.q(c2527Yh13, 0.0f, 0.0f, 0.0f, f5, 7), C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ15, 48, 0, 65528);
                        c7639sQ14 = c7639sQ15;
                        str2 = str9;
                        f5 = f5;
                        c2527Yh13 = c2527Yh13;
                    }
                    c2527Yh4 = c2527Yh13;
                    c7639sQ4 = c7639sQ14;
                    z = false;
                } else {
                    c2527Yh4 = c2527Yh3;
                }
                c7639sQ4.r(z);
                String str10 = this.b0;
                if (!AbstractC8011tn2.o(str10)) {
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh4, 10));
                    String strJ5 = AbstractC5952m63.j(R.string.toolsui_code_brain, new Object[]{str10}, c7639sQ4);
                    C4506gi.a.a();
                    C7639sQ c7639sQ16 = c7639sQ4;
                    DA2.b(strJ5, null, C4506gi.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ16, 0, 0, 65530);
                    c7639sQ = c7639sQ16;
                    z2 = false;
                } else {
                    c7639sQ = c7639sQ4;
                    z2 = z;
                }
                c7639sQ.r(z2);
            }
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
