package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: renamed from: f83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4088f83 {
    public static C6986pz0 a;

    public static final void a(C5533kZ0 c5533kZ0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1918190895);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(c5533kZ0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            interfaceC3170bi2 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(interfaceC3170bi2, 1.0f);
            float f = AbstractC7156qc1.d;
            float f2 = AbstractC7156qc1.c;
            AbstractC4743hb3.b(interfaceC3170bi1D, c5533kZ0, null, 0L, null, 0.0f, new C2175Ux1(f, f2, f, f2), LN.a, c7639sQ, ((i3 << 3) & 112) | 14155776, 60);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3781e1(c5533kZ0, interfaceC3170bi2, i, 0);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ) {
        int i2 = 0;
        c7639sQ.d0(-417142827);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            InterfaceC6268nI interfaceC6268nI = (InterfaceC6268nI) c7639sQ.l(CQ.d);
            c7639sQ.b0(854547010);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = R03.d(0);
                c7639sQ.l0(objQ2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objQ2;
            Object objI = AbstractC9355yo2.i(854548657, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI == c6536oI) {
                C3775e c3775e = C3775e.a;
                objI = T03.h(C3775e.l(context), h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(854550766, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(854552900, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = AbstractC1329Mu.b(context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(854555555, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(854560392, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI5;
            c7639sQ.r(false);
            A03.a(interfaceC6289nN0, new C4585h1(interfaceC6289nN0, c8322uy1, i2), c7639sQ);
            A03.e(c7639sQ, new C5119j1(null, interfaceC6123mk1, interfaceC6123mk3, interfaceC6123mk2, context), Integer.valueOf(c8322uy1.h()));
            UG2 ug2 = UG2.a;
            A03.e(c7639sQ, new C5387k1(context, interfaceC6123mk1, c8322uy1, null), ug2);
            A03.e(c7639sQ, new C5655l1(null, interfaceC6123mk4, interfaceC6123mk5, c8322uy1, context), ug2);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1775115361, c7639sQ, new C7798t1(interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk4, context, interfaceC6123mk5, (C3639dU) wu, c8322uy1, interfaceC6123mk3, interfaceC6268nI)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 3);
        }
    }

    public static final boolean c(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static final void d(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (c(interfaceC6123mk1)) {
            return;
        }
        AbstractC5030if3.f(c3639dU, null, 0, new C8066u1(interfaceC0139Bi0, interfaceC6123mk1, c8322uy1, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0159  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0168  */
    /* JADX WARN: Code duplicated, block: B:87:0x0170  */
    /* JADX WARN: Code duplicated, block: B:88:0x0178  */
    public static final void e(C4562gv2 c4562gv2, boolean z, C0085Au2 c0085Au2, C0085Au2 c0085Au3, C2316Wg2 c2316Wg2, C0085Au2 c0085Au4, C7639sQ c7639sQ, int i) {
        int i2;
        String strJ;
        long j;
        EnumC3746ds2 enumC3746ds2;
        boolean z2;
        Integer num;
        Integer numValueOf;
        c7639sQ.d0(328067040);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c4562gv2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c0085Au2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c0085Au3) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(c2316Wg2) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(c0085Au4) ? 131072 : 65536;
        }
        if ((i2 & 374491) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC0493Es2 abstractC0493Es2 = c4562gv2.a;
            EnumC3746ds2 enumC3746ds2A = abstractC0493Es2.a();
            String strI = AbstractC5952m63.i(D73.c(abstractC0493Es2), c7639sQ);
            c7639sQ.b0(-515819538);
            int i3 = c4562gv2.b;
            String strJ2 = i3 > 0 ? AbstractC3708dj.j(AbstractC5952m63.j(R.string.system_tapsend_partial, new Object[]{String.valueOf(i3), String.valueOf(c4562gv2.c)}, c7639sQ), " ") : "";
            c7639sQ.r(false);
            C6986pz0 c6986pz0C = Mf3.c();
            C6156ms2 c6156ms2 = C6156ms2.b;
            String strI2 = AbstractC5952m63.i(abstractC0493Es2.equals(c6156ms2) ? R.string.system_tapsend_reason_cancelled : R.string.system_tapsend_failed_send_title, c7639sQ);
            if (abstractC0493Es2.equals(c6156ms2)) {
                strJ = AbstractC5868ln2.s0(strJ2).toString();
                if (strJ.length() == 0) {
                    strJ = null;
                }
            } else {
                strJ = AbstractC3708dj.j(strJ2, strI);
            }
            String str = strJ;
            if (abstractC0493Es2.equals(c6156ms2)) {
                C4506gi.a.a();
                j = C4506gi.c().q;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().m;
            }
            AbstractC9647zu2.e(c6986pz0C, strI2, str, null, j, null, c7639sQ, 0, 40);
            if (z) {
                enumC3746ds2 = enumC3746ds2A;
                if (enumC3746ds2 == EnumC3746ds2.V || abstractC0493Es2.b()) {
                    z2 = true;
                }
                switch (enumC3746ds2.ordinal()) {
                    case 0:
                    case 7:
                    case 8:
                        num = null;
                        AbstractC9647zu2.a(ZF2.m(-740084859, c7639sQ, new C2498Ya0(num, enumC3746ds2, c0085Au3, c2316Wg2, z2, c0085Au4, c0085Au2)), c7639sQ, 6);
                        break;
                    case 1:
                        numValueOf = Integer.valueOf(R.string.system_tapsend_retry);
                        num = numValueOf;
                        AbstractC9647zu2.a(ZF2.m(-740084859, c7639sQ, new C2498Ya0(num, enumC3746ds2, c0085Au3, c2316Wg2, z2, c0085Au4, c0085Au2)), c7639sQ, 6);
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 6:
                        numValueOf = Integer.valueOf(R.string.system_tapsend_open_settings);
                        num = numValueOf;
                        AbstractC9647zu2.a(ZF2.m(-740084859, c7639sQ, new C2498Ya0(num, enumC3746ds2, c0085Au3, c2316Wg2, z2, c0085Au4, c0085Au2)), c7639sQ, 6);
                        break;
                    case 5:
                        numValueOf = Integer.valueOf(R.string.system_tapsend_allow);
                        num = numValueOf;
                        AbstractC9647zu2.a(ZF2.m(-740084859, c7639sQ, new C2498Ya0(num, enumC3746ds2, c0085Au3, c2316Wg2, z2, c0085Au4, c0085Au2)), c7639sQ, 6);
                        break;
                    default:
                        throw new C6288nN();
                }
            } else {
                enumC3746ds2 = enumC3746ds2A;
            }
            z2 = false;
            switch (enumC3746ds2.ordinal()) {
                case 0:
                case 7:
                case 8:
                    num = null;
                    AbstractC9647zu2.a(ZF2.m(-740084859, c7639sQ, new C2498Ya0(num, enumC3746ds2, c0085Au3, c2316Wg2, z2, c0085Au4, c0085Au2)), c7639sQ, 6);
                    break;
                case 1:
                    numValueOf = Integer.valueOf(R.string.system_tapsend_retry);
                    num = numValueOf;
                    AbstractC9647zu2.a(ZF2.m(-740084859, c7639sQ, new C2498Ya0(num, enumC3746ds2, c0085Au3, c2316Wg2, z2, c0085Au4, c0085Au2)), c7639sQ, 6);
                    break;
                case 2:
                case 3:
                case 4:
                case 6:
                    numValueOf = Integer.valueOf(R.string.system_tapsend_open_settings);
                    num = numValueOf;
                    AbstractC9647zu2.a(ZF2.m(-740084859, c7639sQ, new C2498Ya0(num, enumC3746ds2, c0085Au3, c2316Wg2, z2, c0085Au4, c0085Au2)), c7639sQ, 6);
                    break;
                case 5:
                    numValueOf = Integer.valueOf(R.string.system_tapsend_allow);
                    num = numValueOf;
                    AbstractC9647zu2.a(ZF2.m(-740084859, c7639sQ, new C2498Ya0(num, enumC3746ds2, c0085Au3, c2316Wg2, z2, c0085Au4, c0085Au2)), c7639sQ, 6);
                    break;
                default:
                    throw new C6288nN();
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0798Hr(c4562gv2, z, c0085Au2, c0085Au3, c2316Wg2, c0085Au4, i);
        }
    }

    public static final void f(C0584Fp1 c0584Fp1, int i, List list, List list2, C7639sQ c7639sQ, int i2) {
        int i3 = 0;
        c7639sQ.d0(-1147224181);
        C6986pz0 c6986pz0K = AbstractC6726p03.K();
        int i4 = c0584Fp1.b;
        String strValueOf = String.valueOf(i4);
        LQ1 lq1 = AbstractC0817Hv2.a;
        String strH = AbstractC5952m63.h(R.plurals.system_tapsend_files_summary, i4, new Object[]{strValueOf, AbstractC0817Hv2.f(c0584Fp1.c)}, c7639sQ);
        c7639sQ.b0(861158791);
        String strJ = i > 0 ? AbstractC5952m63.j(R.string.system_tapsend_send_skipped, new Object[]{"100", String.valueOf(i)}, c7639sQ) : null;
        c7639sQ.r(false);
        C4506gi.a.a();
        AbstractC9647zu2.e(c6986pz0K, strH, strJ, null, C4506gi.c().q, ZF2.m(-2017028954, c7639sQ, new C0709Gu2(list, list2, i3)), c7639sQ, 196608, 8);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2185Va(c0584Fp1, i, list, list2, i2, 9);
        }
    }

    public static final void g(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(498762991);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, AbstractC7156qc1.b));
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, i2 & 14, 0, 65530);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 12);
        }
    }

    public static final void h(AbstractC6168mv2 abstractC6168mv2, List list, List list2, int i, C0085Au2 c0085Au2, C0085Au2 c0085Au3, C0085Au2 c0085Au4, C2316Wg2 c2316Wg2, C0085Au2 c0085Au5, C7639sQ c7639sQ, int i2) {
        c7639sQ.d0(-1170699277);
        c7639sQ.b0(1850284538);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = S03.e(System.currentTimeMillis());
            c7639sQ.l0(objQ);
        }
        C8590vy1 c8590vy1 = (C8590vy1) objQ;
        Object objI = AbstractC9355yo2.i(1850287341, c7639sQ, false);
        if (objI == c6536oI) {
            objI = new C0813Hu2(c8590vy1, null);
            c7639sQ.l0(objI);
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, (InterfaceC0555Fi0) objI, abstractC6168mv2);
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(1104095721, c7639sQ, new C1021Ju2(abstractC6168mv2, i, list, list2, !list.isEmpty(), c0085Au3, c0085Au4, c2316Wg2, c0085Au5, c0085Au2, c8590vy1)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9288ya0(abstractC6168mv2, list, list2, i, c0085Au2, c0085Au3, c0085Au4, c2316Wg2, c0085Au5, i2);
        }
    }

    public static final void i(EnumC6721p enumC6721p, EnumC4043f enumC4043f, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        int i3;
        int i4;
        c7639sQ.d0(-676081717);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC6721p) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(enumC4043f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int iOrdinal = enumC6721p.ordinal();
            if (iOrdinal == 0) {
                C4506gi.a.a();
                j = C4506gi.c().n;
            } else if (iOrdinal == 1) {
                C4506gi.a.a();
                j = C4506gi.c().l;
            } else if (iOrdinal == 2) {
                C4506gi.a.a();
                j = C4506gi.c().o;
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                C4506gi.a.a();
                j = C4506gi.c().m;
            }
            long j2 = j;
            int iOrdinal2 = enumC6721p.ordinal();
            if (iOrdinal2 == 0) {
                i3 = R.string.a11y_status_ready_title;
            } else if (iOrdinal2 == 1) {
                i3 = R.string.a11y_status_connecting_title;
            } else if (iOrdinal2 == 2) {
                i3 = R.string.a11y_status_stopped_title;
            } else {
                if (iOrdinal2 != 3) {
                    throw new C6288nN();
                }
                i3 = R.string.a11y_status_off_title;
            }
            String strI = AbstractC5952m63.i(i3, c7639sQ);
            int iOrdinal3 = enumC6721p.ordinal();
            if (iOrdinal3 == 0) {
                i4 = R.string.a11y_status_ready_body;
            } else if (iOrdinal3 == 1) {
                i4 = R.string.a11y_status_connecting_body;
            } else if (iOrdinal3 == 2) {
                switch (enumC4043f == null ? -1 : AbstractC8870x1.a[enumC4043f.ordinal()]) {
                    case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                    case 5:
                    case 6:
                        i4 = R.string.a11y_cause_unknown;
                        break;
                    case 0:
                    default:
                        throw new C6288nN();
                    case 1:
                        i4 = R.string.a11y_cause_user_stop;
                        break;
                    case 2:
                        i4 = R.string.a11y_cause_user_closed;
                        break;
                    case 3:
                        i4 = R.string.a11y_cause_crash;
                        break;
                    case 4:
                        i4 = R.string.a11y_cause_phone_killed;
                        break;
                }
            } else {
                if (iOrdinal3 != 3) {
                    throw new C6288nN();
                }
                i4 = R.string.a11y_status_off_body;
            }
            AbstractC4743hb3.b(d.d(C2527Yh1.b, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(286158715, c7639sQ, new C8334v1(0, j2, AbstractC5952m63.i(i4, c7639sQ), strI)), c7639sQ, 12582918, 126);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(enumC6721p, enumC4043f, i, 0);
        }
    }

    public static final C6288nN j(InterfaceC0139Bi0 interfaceC0139Bi0, Object obj, C6288nN c6288nN) {
        try {
            interfaceC0139Bi0.k(obj);
        } catch (Throwable th) {
            if (c6288nN == null || c6288nN.getCause() == th) {
                return new C6288nN("Exception in undelivered element handler for " + obj, th);
            }
            AbstractC4887i73.a(c6288nN, th);
        }
        return c6288nN;
    }
}
