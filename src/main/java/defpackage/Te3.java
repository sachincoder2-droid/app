package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.agentic.HunterSttNative;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Te3 {
    public static final void a(List list, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        String strC;
        long j;
        c7639sQ.d0(1969330539);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-658755857);
        boolean zG = c7639sQ.g(list);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (zG || objQ == c6536oI) {
            objQ = C0083Au0.o;
            c7639sQ.l0(objQ);
        }
        AbstractC1120Kt1 abstractC1120Kt1 = (AbstractC1120Kt1) objQ;
        c7639sQ.r(false);
        c7639sQ.b0(-658753708);
        boolean zG2 = c7639sQ.g(list);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (zG2 || objQ2 == c6536oI) {
            objQ2 = T03.h(null, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        c7639sQ.r(false);
        c7639sQ.b0(-658748238);
        boolean zG3 = c7639sQ.g(list);
        Object objQ3 = c7639sQ.Q();
        if (zG3 || objQ3 == c6536oI) {
            objQ3 = T03.h(Boolean.valueOf(abstractC1120Kt1.i.get()), h53);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ3;
        Object objI = AbstractC9355yo2.i(-658746071, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(null, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-658744220, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI2;
        c7639sQ.r(false);
        A03.e(c7639sQ, new C0291Cu0(context, list, interfaceC6123mk1, null), list);
        Boolean bool = (Boolean) interfaceC6123mk2.getValue();
        bool.getClass();
        String strI = null;
        A03.e(c7639sQ, new C0499Eu0(abstractC1120Kt1, interfaceC0035Ai0, interfaceC6123mk2, interfaceC6123mk3, context, list, interfaceC6123mk1, interfaceC6123mk4, null), bool);
        if (!AbstractC2894ag3.b((Boolean) interfaceC6123mk1.getValue(), Boolean.FALSE) && !((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0603Fu0(list, interfaceC0035Ai0, i, 0);
                return;
            }
            return;
        }
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f = 6;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
        c7639sQ.b0(-658721014);
        if (!HunterSttNative.INSTANCE.getAvailable()) {
            String strJ = AbstractC5952m63.j(R.string.settings_voice_ears_device_unavailable, new Object[]{"arm64"}, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            c7639sQ.r(false);
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C0603Fu0(list, interfaceC0035Ai0, i, 1);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            c7639sQ.b0(1054763056);
            Integer num = (Integer) interfaceC6123mk3.getValue();
            c7639sQ.b0(-658711847);
            if (num != null) {
                strI = AbstractC5952m63.j(R.string.settings_voice_guardian_downloading_pct, new Object[]{String.valueOf(num.intValue())}, c7639sQ);
            }
            c7639sQ.r(false);
            if (strI == null) {
                strI = AbstractC5952m63.i(R.string.settings_voice_guardian_downloading, c7639sQ);
            }
            c7639sQ.r(false);
            strC = strI;
        } else if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
            strC = PU1.c(c7639sQ, -658705797, R.string.shell_avatar_download_failed_net, c7639sQ, false);
        } else {
            c7639sQ.b0(-658703266);
            String strJ2 = AbstractC5952m63.j(R.string.settings_core_adv_wp_not_downloaded_size, new Object[]{"Hunter STT", "180"}, c7639sQ);
            c7639sQ.r(false);
            strC = strJ2;
        }
        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
            C4506gi.a.a();
            j = C4506gi.c().k;
        } else {
            C4506gi.a.a();
            j = C4506gi.c().q;
        }
        DA2.b(strC, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
        if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            IH.a(AbstractC5952m63.i(((Boolean) AbstractC6494o8.i(c2527Yh1, f, c7639sQ, interfaceC6123mk4)).booleanValue() ? R.string.settings_voice_common_retry : R.string.settings_voice_guardian_download, c7639sQ), new C2397Xb(context, list, interfaceC6123mk4, interfaceC6123mk3, interfaceC6123mk2, 9), null, true, AbstractC6726p03.C(), false, false, c7639sQ, 3072, 100);
        }
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new C0603Fu0(list, interfaceC0035Ai0, i, 2);
        }
    }

    public static final C3179bk1 b(AbstractC3333cK1... abstractC3333cK1Arr) {
        C3179bk1 c3179bk1 = new C3179bk1(false);
        AbstractC3333cK1[] abstractC3333cK1Arr2 = (AbstractC3333cK1[]) Arrays.copyOf(abstractC3333cK1Arr, abstractC3333cK1Arr.length);
        c3179bk1.b();
        if (abstractC3333cK1Arr2.length <= 0) {
            return c3179bk1;
        }
        AbstractC3333cK1 abstractC3333cK1 = abstractC3333cK1Arr2[0];
        throw null;
    }

    public static final boolean c(int i, int i2) {
        return i == i2;
    }

    public static final double d(long j) {
        return ((j >>> 11) * ((double) 2048)) + (j & 2047);
    }
}
