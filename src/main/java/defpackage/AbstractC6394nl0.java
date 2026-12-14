package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: nl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6394nl0 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("EEE d MMM, h:mm a", Locale.ENGLISH);

    public static final void a(OE1 oe1, boolean z, C7639sQ c7639sQ, int i) {
        int i2;
        C7639sQ c7639sQ2;
        int i3;
        float f;
        c7639sQ.d0(1986904894);
        int i4 = (i & 14) == 0 ? (c7639sQ.g(oe1) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i4 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = 0;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(422790272);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = ZoneId.systemDefault();
                c7639sQ.l0(objQ);
            }
            ZoneId zoneId = (ZoneId) objQ;
            c7639sQ.r(false);
            DateTimeFormatter dateTimeFormatter = AbstractC7465rl0.a;
            C7198ql0 c7198ql0C = AbstractC7465rl0.c(oe1, System.currentTimeMillis(), zoneId);
            if (c7198ql0C == null) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C6126ml0(oe1, z, i, 1);
                    return;
                }
                return;
            }
            c7639sQ.b0(422794876);
            boolean z2 = (i4 & 14) == 4;
            Object objQ2 = c7639sQ.Q();
            if (z2 || objQ2 == c6536oI) {
                objQ2 = T03.h(null, H53.Y);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C5858ll0(context, oe1, zoneId, interfaceC6123mk1, null), oe1);
            int iC = AbstractC0094Ax.C(c7198ql0C.a);
            if (iC == 0) {
                i2 = R.string.settings_voice_gift_title_two;
            } else if (iC == 1) {
                i2 = R.string.settings_voice_gift_title_tomorrow;
            } else {
                if (iC != 2) {
                    throw new C6288nN();
                }
                i2 = R.string.settings_voice_gift_title_today;
            }
            String strI = AbstractC5952m63.i(i2, c7639sQ);
            String strJ = AbstractC5952m63.j(R.string.settings_voice_gift_ends, new Object[]{a.format(Instant.ofEpochMilli(c7198ql0C.b).atZone(zoneId))}, c7639sQ);
            ArrayList<String> arrayList = new ArrayList();
            C6930pl0 c6930pl0 = (C6930pl0) interfaceC6123mk1.getValue();
            c7639sQ.b0(422823955);
            if (c6930pl0 != null) {
                int i5 = c6930pl0.c;
                if (i5 == 0) {
                    c7639sQ.b0(222663411);
                    arrayList.add(AbstractC5952m63.i(R.string.settings_voice_gift_none, c7639sQ));
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(222761619);
                    DateTimeFormatter dateTimeFormatter2 = AbstractC6662ol0.a;
                    arrayList.add(AbstractC5952m63.j(R.string.settings_voice_gift_since, new Object[]{AbstractC6662ol0.a.format(LocalDate.ofEpochDay(c6930pl0.a))}, c7639sQ));
                    arrayList.add(AbstractC5952m63.j(R.string.settings_voice_gift_turns, new Object[]{String.valueOf(i5)}, c7639sQ));
                    c7639sQ.b0(422834269);
                    int i6 = c6930pl0.b;
                    if (i6 > 0) {
                        arrayList.add(AbstractC5952m63.j(R.string.settings_voice_gift_tasks, new Object[]{String.valueOf(i6)}, c7639sQ));
                    }
                    c7639sQ.r(false);
                    long j = c6930pl0.d;
                    if (j >= 1) {
                        arrayList.add(AbstractC5952m63.j(R.string.settings_voice_gift_minutes, new Object[]{String.valueOf(j)}, c7639sQ));
                    }
                    c7639sQ.r(false);
                }
            }
            c7639sQ.r(false);
            c7639sQ.b0(422842198);
            String strI2 = (c6930pl0 == null || c6930pl0.c == 0) ? null : AbstractC5952m63.i(R.string.settings_voice_gift_counted, c7639sQ);
            c7639sQ.r(false);
            String strI3 = AbstractC5952m63.i(R.string.settings_voice_gift_after, c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(C2527Yh1.b, 1.0f), z ? 2 : 0, 0.0f, 2);
            Ki3 ki3 = AbstractC8255ui.a;
            MM mmA = KM.a(AbstractC8255ui.g(z ? 6 : 4), C8289uq0.a0, c7639sQ, 0);
            int i7 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (z) {
                c7639sQ.b0(-1615787124);
                DA2.b(strI, null, AbstractC8407vH.a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(17.0f, C1794Rg0.X, 0.0f), c7639sQ, 0, 0, 65530);
                float f2 = 0.0f;
                DA2.b(strJ, null, AbstractC8407vH.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(13.0f, C1794Rg0.V, 0.0f), c7639sQ, 0, 0, 65530);
                C7639sQ c7639sQ3 = c7639sQ;
                c7639sQ3.b0(-744854055);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    DA2.b((String) it.next(), null, AbstractC8407vH.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(14.0f, C1794Rg0.W, f2), c7639sQ, 0, 0, 65530);
                    c7639sQ3 = c7639sQ3;
                    f2 = 0.0f;
                }
                c7639sQ2 = c7639sQ3;
                c7639sQ2.r(false);
                c7639sQ2.b0(-744851401);
                if (strI2 != null) {
                    DA2.b(strI2, null, AbstractC8407vH.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(13.0f, C1794Rg0.V, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ2.r(false);
                DA2.b(strI3, null, AbstractC8407vH.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(13.0f, C1794Rg0.V, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ2.r(false);
                i3 = 0;
            } else {
                c7639sQ2 = c7639sQ;
                c7639sQ2.b0(-1615404150);
                ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(strI, null, C4506gi.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                c7639sQ2.b0(-744841177);
                for (String str : arrayList) {
                    ZA2 za2B2 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    C4506gi.a.a();
                    DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
                }
                i3 = 0;
                c7639sQ2.r(false);
                c7639sQ2.b0(-744838072);
                if (strI2 == null) {
                    f = 18.0f;
                } else {
                    ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    f = 18.0f;
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65530);
                }
                c7639sQ2.r(i3);
                ZA2 za2B4 = C6536oI.b0(13.0f, f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ, 0, 0, 65530);
                c7639sQ2.r(i3);
            }
            c7639sQ2.r(true);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C6126ml0(oe1, z, i, i3);
        }
    }

    public static final boolean b(OE1 oe1) {
        DateTimeFormatter dateTimeFormatter = AbstractC7465rl0.a;
        return AbstractC7465rl0.c(oe1, System.currentTimeMillis(), ZoneId.systemDefault()) != null;
    }
}
