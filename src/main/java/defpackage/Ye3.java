package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ye3 {
    public static C6986pz0 a;

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-352775339);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.i(null, false, 0.0f, 0.0f, null, AbstractC4690hP.a, c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00d1  */
    public static final void b(String str, GB2 gb2, GB2 gb3, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        String strConcat;
        String str2;
        int i3;
        String strA;
        String strA2;
        String strA3;
        c7639sQ.d0(928301264);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(gb2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(gb3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-895842455);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = T03.h(null, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            A03.e(c7639sQ, new II2(null, interfaceC6123mk1, context), UG2.a);
            C4077f62 c4077f62 = (C4077f62) interfaceC6123mk1.getValue();
            if (JI2.a[gb2.ordinal()] == 1) {
                int i4 = c4077f62 != null ? c4077f62.b : 0;
                int i5 = c4077f62 != null ? c4077f62.e : 0;
                String str3 = "promax";
                if (i4 <= 0 && i5 > 0) {
                    str3 = "promax_life";
                }
                strConcat = "https://getmaya.online/checkout?product=android&plan=".concat(str3);
            } else if (c4077f62 == null || (str2 = c4077f62.d) == null) {
                strConcat = "https://getmaya.online/android";
            } else {
                strConcat = AbstractC8011tn2.o(str2) ^ true ? str2 : null;
                if (strConcat == null) {
                    strConcat = "https://getmaya.online/android";
                }
            }
            CG2 cg2H = AbstractC5813lb3.h(c7639sQ);
            int i6 = c4077f62 != null ? c4077f62.a : 0;
            int i7 = c4077f62 != null ? c4077f62.b : 0;
            int i8 = c4077f62 != null ? c4077f62.c : 0;
            int i9 = c4077f62 != null ? c4077f62.e : 0;
            ArrayList arrayList = new ArrayList(3);
            if (i7 > 0) {
                arrayList.add(cg2H.a(new Object[]{String.valueOf(i7)}, R.string.settings_voice_upsell_price_month));
            }
            if (i8 > 0) {
                arrayList.add(cg2H.a(new Object[]{String.valueOf(i8)}, R.string.settings_voice_upsell_price_quarter));
            }
            if (i9 > 0) {
                arrayList.add(cg2H.a(new Object[]{String.valueOf(i9)}, R.string.settings_voice_upsell_price_once));
            }
            int size = arrayList.size();
            if (size == 0) {
                i3 = 0;
                strA = cg2H.a(new Object[0], R.string.settings_voice_upsell_promax_0);
            } else if (size == 1) {
                i3 = 0;
                strA = cg2H.a(new Object[]{arrayList.get(0)}, R.string.settings_voice_upsell_promax_1);
            } else if (size != 2) {
                strA = cg2H.a(new Object[]{arrayList.get(0), arrayList.get(1), arrayList.get(2)}, R.string.settings_voice_upsell_promax_3);
                i3 = 0;
            } else {
                i3 = 0;
                strA = cg2H.a(new Object[]{arrayList.get(0), arrayList.get(1)}, R.string.settings_voice_upsell_promax_2);
            }
            GB2 gb4 = GB2.Q;
            GB2 gb5 = GB2.P;
            if (gb2 == gb4 && gb3 == gb5) {
                strA2 = cg2H.a(new Object[]{strA, cg2H.a(new Object[i3], R.string.settings_voice_upsell_hunter_tts)}, R.string.settings_voice_upsell_body_upgrade);
            } else if (gb2 == gb4) {
                String strA4 = i6 > 0 ? cg2H.a(new Object[]{String.valueOf(i6)}, R.string.settings_voice_upsell_licence_price) : cg2H.a(new Object[0], R.string.settings_voice_upsell_licence_unpriced);
                boolean z = i7 > 0 || i8 > 0;
                boolean z2 = i9 > 0;
                if (z && z2) {
                    strA3 = cg2H.a(new Object[0], R.string.settings_voice_upsell_terms_both);
                } else if (z) {
                    strA3 = cg2H.a(new Object[0], R.string.settings_voice_upsell_terms_recurring);
                } else {
                    strA3 = z2 ? cg2H.a(new Object[0], R.string.settings_voice_upsell_terms_once) : cg2H.a(new Object[0], R.string.settings_voice_upsell_terms_unknown);
                }
                strA2 = cg2H.a(new Object[]{strA4, strA, strA3}, R.string.settings_voice_upsell_body_two);
            } else if (gb2 == gb5) {
                strA2 = cg2H.a(new Object[]{i6 > 0 ? cg2H.a(new Object[]{String.valueOf(i6)}, R.string.settings_voice_upsell_licence_price) : cg2H.a(new Object[0], R.string.settings_voice_upsell_licence_unpriced)}, R.string.settings_voice_upsell_body_licence);
            } else {
                strA2 = cg2H.a(new Object[0], R.string.settings_voice_upsell_body_free);
            }
            C4506gi.a.a();
            Q93.a(interfaceC0035Ai0, ZF2.m(-431864440, c7639sQ, new U7(interfaceC0035Ai0, context, strConcat, 20)), null, ZF2.m(515173446, c7639sQ, new C5933m3(24, interfaceC0035Ai0)), null, ZF2.m(1462211332, c7639sQ, new C2237Vn(str, 25)), ZF2.m(1935730275, c7639sQ, new C2237Vn(strA2, 26)), null, C4506gi.c().h, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i2 >> 9) & 14) | 1772592, 0, 16020);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) str, (Object) gb2, (Serializable) gb3, interfaceC0035Ai0, i, 22);
        }
    }

    public static final void c(String str, String str2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(980516892);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi.a.a();
            IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(636229160, c7639sQ, new C1306Mo0(str, 3, str2)), c7639sQ, 196614, 24);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7352rL0(i, 6, str, str2);
        }
    }

    public static C2374Wv0 d(long j, long j2, C7639sQ c7639sQ) {
        long j3 = C8427vM.h;
        long jB = C8427vM.b(0.38f, j2);
        AM am = (AM) c7639sQ.l(BM.a);
        long j4 = ((C8427vM) c7639sQ.l(RS.a)).a;
        C2374Wv0 c2374Wv0 = am.R;
        if (c2374Wv0 == null) {
            long j5 = C8427vM.g;
            c2374Wv0 = new C2374Wv0(j5, j4, j5, C8427vM.b(0.38f, j4));
            am.R = c2374Wv0;
        }
        return c2374Wv0.a(j, j2, j3, jB);
    }
}
