package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class Jh3 {
    public static final void a(int i, C7639sQ c7639sQ) {
        Object nu1;
        C6536oI c6536oI;
        C7639sQ c7639sQ2;
        InterfaceC6123mk1 interfaceC6123mk1;
        c7639sQ.d0(737600781);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            if (objQ == c6536oI2) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(331580325);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI2) {
                objQ2 = new C4410gM(context);
                c7639sQ.l0(objQ2);
            }
            C4410gM c4410gM = (C4410gM) objQ2;
            Object objI = AbstractC9355yo2.i(331582128, c7639sQ, false);
            if (objI == c6536oI2) {
                objI = new HK(context, c4410gM);
                c7639sQ.l0(objI);
            }
            HK hk = (HK) objI;
            Object objI2 = AbstractC9355yo2.i(331584259, c7639sQ, false);
            if (objI2 == c6536oI2) {
                objI2 = R03.d(0);
                c7639sQ.l0(objI2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI2;
            c7639sQ.r(false);
            int iH = c8322uy1.h();
            c7639sQ.b0(331586054);
            boolean zE = c7639sQ.e(iH);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (zE || objQ3 == c6536oI2) {
                try {
                    nu1 = c4410gM.k();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Q50 q50 = Q50.O;
                if (nu1 instanceof NU1) {
                    nu1 = q50;
                }
                objQ3 = T03.h(nu1, h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ3;
            c7639sQ.r(false);
            int iH2 = c8322uy1.h();
            c7639sQ.b0(331589990);
            boolean zE2 = c7639sQ.e(iH2);
            Object objQ4 = c7639sQ.Q();
            if (zE2 || objQ4 == c6536oI2) {
                objQ4 = T03.h(Ch3.b(context), h53);
                c7639sQ.l0(objQ4);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ4;
            Object objI3 = AbstractC9355yo2.i(331592675, c7639sQ, false);
            if (objI3 == c6536oI2) {
                objI3 = R03.d(0);
                c7639sQ.l0(objI3);
            }
            C8322uy1 c8322uy2 = (C8322uy1) objI3;
            Object objI4 = AbstractC9355yo2.i(331599524, c7639sQ, false);
            if (objI4 == c6536oI2) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI4;
            c7639sQ.r(false);
            UG2 ug2 = UG2.a;
            c7639sQ.b0(331601627);
            Object objQ5 = c7639sQ.Q();
            if (objQ5 == c6536oI2) {
                objQ5 = new C3331cK(interfaceC6123mk4, null);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, ug2);
            c7639sQ.b0(331609105);
            Object objQ6 = c7639sQ.Q();
            if (objQ6 == c6536oI2) {
                objQ6 = T03.h(null, h53);
                c7639sQ.l0(objQ6);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ6;
            Object objI5 = AbstractC9355yo2.i(331611441, c7639sQ, false);
            if (objI5 == c6536oI2) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(331613476, c7639sQ, false);
            if (objI6 == c6536oI2) {
                objI6 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
            c7639sQ.r(false);
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            A03.a(interfaceC6289nN0, new C4585h1(interfaceC6289nN0, c8322uy1, 1), c7639sQ);
            BU0 bu0G = AbstractC7837t83.g(new I2(3), new J3(11, interfaceC6123mk3, context), c7639sQ, 8);
            A03.i(null, c8322uy2.h() != 2, 0.0f, 0.0f, null, ZF2.m(565772375, c7639sQ, new C4670hK(c8322uy2, interfaceC6123mk4, interfaceC6123mk2, c8322uy1, context, interfaceC6123mk3, bu0G, c4410gM, interfaceC6123mk7, interfaceC6123mk5, (C3639dU) wu, hk, interfaceC6123mk6)), c7639sQ, 196608, 29);
            C3064bK c3064bK = (C3064bK) interfaceC6123mk5.getValue();
            c7639sQ.b0(332011335);
            if (c3064bK == null) {
                c6536oI = c6536oI2;
                c7639sQ2 = c7639sQ;
            } else {
                c7639sQ.b0(940700920);
                boolean zG = c7639sQ.g(c3064bK.a);
                Object objQ7 = c7639sQ.Q();
                if (zG || objQ7 == c6536oI2) {
                    objQ7 = T03.h(c3064bK.b, h53);
                    c7639sQ.l0(objQ7);
                }
                InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objQ7;
                Object objI7 = AbstractC9355yo2.i(940704340, c7639sQ, false);
                if (objI7 == c6536oI2) {
                    objI7 = new C7879tJ(interfaceC6123mk5, 1);
                    c7639sQ.l0(objI7);
                }
                c7639sQ.r(false);
                c6536oI = c6536oI2;
                Q93.a((InterfaceC0035Ai0) objI7, ZF2.m(-268257332, c7639sQ, new C3945ed(c4410gM, c3064bK, context, interfaceC6123mk8, interfaceC6123mk5, c8322uy1, 3)), null, ZF2.m(-1992865654, c7639sQ, new C7808t3(interfaceC6123mk5, 8)), null, AbstractC5220jO.i, ZF2.m(-284810841, c7639sQ, new C7808t3(interfaceC6123mk8, 9)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                c7639sQ2 = c7639sQ;
            }
            c7639sQ2.r(false);
            C3064bK c3064bK2 = (C3064bK) interfaceC6123mk6.getValue();
            if (c3064bK2 != null) {
                c7639sQ2.b0(940752889);
                Object objQ8 = c7639sQ.Q();
                if (objQ8 == c6536oI) {
                    interfaceC6123mk1 = interfaceC6123mk6;
                    objQ8 = new C7879tJ(interfaceC6123mk1, 3);
                    c7639sQ2.l0(objQ8);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk6;
                }
                c7639sQ2.r(false);
                Q93.a((InterfaceC0035Ai0) objQ8, ZF2.m(753424003, c7639sQ2, new Z6(c4410gM, c3064bK2, interfaceC6123mk1, c8322uy1, 4)), null, ZF2.m(1262202817, c7639sQ2, new C7808t3(interfaceC6123mk1, 10)), null, AbstractC5220jO.l, ZF2.m(2025371038, c7639sQ2, new C6540oJ(c3064bK2, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 16);
        }
    }

    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, JN jn, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1075498320);
        int i2 = i | 6;
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            interfaceC3170bi1 = C2527Yh1.b;
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = T03.h(null, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            R22 r22 = (R22) interfaceC6123mk1.getValue();
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C4187fX0(interfaceC6123mk1, 27);
                c7639sQ.l0(objQ2);
            }
            c(interfaceC3170bi1, r22, (InterfaceC0139Bi0) objQ2, jn, c7639sQ, (i2 & 14) | 384 | ((i2 << 6) & 7168));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2601Za(interfaceC3170bi1, jn, i, 1);
        }
    }

    public static final void c(InterfaceC3170bi1 interfaceC3170bi1, R22 r22, InterfaceC0139Bi0 interfaceC0139Bi0, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(2078139907);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(r22) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.i(jn) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C9151y32 c9151y32 = (C9151y32) AbstractC6374ng3.d(new Object[0], C9151y32.l, C0828Hy1.s0, c7639sQ, 3072, 4);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = new C7811t32(c9151y32);
                c7639sQ.l0(objQ);
            }
            C7811t32 c7811t32 = (C7811t32) objQ;
            c7811t32.e = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
            c7811t32.f = (InterfaceC6268nI) c7639sQ.l(CQ.d);
            c7811t32.g = (InterfaceC2763aB2) c7639sQ.l(CQ.o);
            c7811t32.d = new C5891lt1(15, c7811t32, interfaceC0139Bi0);
            c7811t32.m(r22);
            PU0.b(c7811t32, ZF2.m(-123806316, c7639sQ, new Z6(c9151y32, interfaceC3170bi1, c7811t32, jn, 16)), c7639sQ, 48);
            boolean zI = c7639sQ.i(c7811t32);
            Object objQ2 = c7639sQ.Q();
            if (zI || objQ2 == obj) {
                objQ2 = new W22(c7811t32, 0);
                c7639sQ.l0(objQ2);
            }
            A03.a(c7811t32, (InterfaceC0139Bi0) objQ2, c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) interfaceC3170bi1, (Object) r22, (InterfaceC0347Di0) interfaceC0139Bi0, (InterfaceC0347Di0) jn, i, 14);
        }
    }

    public static final void d(int i, C8322uy1 c8322uy1) {
        c8322uy1.i(i);
    }

    public static final void e(C3064bK c3064bK, int i, boolean z, D1 d1, C3866eK c3866eK, C2397Xb c2397Xb, C6727p1 c6727p1, C3866eK c3866eK2, C7639sQ c7639sQ, int i2) {
        c7639sQ.d0(-838953516);
        C4506gi.a.a();
        IH.f(d.d(C2527Yh1.b, 1.0f), RW1.b(16), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-751141408, c7639sQ, new C4938iK(c3064bK, i, d1, c6727p1, z, c3866eK, c2397Xb, c3866eK2)), c7639sQ, 196614, 24);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5204jK(c3064bK, i, z, d1, c3866eK, c2397Xb, c6727p1, c3866eK2, i2);
        }
    }

    public static String f(List list, String str, C8840wu c8840wu, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        if ((i & 32) != 0) {
            c8840wu = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (c8840wu != null) {
                sb.append((CharSequence) c8840wu.k(obj));
            } else if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final String g(long j, Context context) {
        if (j <= 0) {
            return AbstractC8765wc3.h(context, R.string.toolsui_time_never, new Object[0]);
        }
        long jC = AbstractC9316yf3.c(System.currentTimeMillis() - j, 0L);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long days = timeUnit.toDays(jC);
        long hours = timeUnit.toHours(jC);
        long minutes = timeUnit.toMinutes(jC);
        if (days >= 2) {
            return AbstractC8765wc3.g(context, R.plurals.toolsui_time_days_ago, (int) days, String.valueOf(days));
        }
        if (days == 1) {
            return AbstractC8765wc3.h(context, R.string.toolsui_time_yesterday, new Object[0]);
        }
        if (hours >= 1) {
            return AbstractC8765wc3.g(context, R.plurals.toolsui_time_hours_ago, (int) hours, String.valueOf(hours));
        }
        return minutes >= 1 ? AbstractC8765wc3.g(context, R.plurals.toolsui_time_minutes_ago, (int) minutes, String.valueOf(minutes)) : AbstractC8765wc3.h(context, R.string.toolsui_time_just_now, new Object[0]);
    }
}
