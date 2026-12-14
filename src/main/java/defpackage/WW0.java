package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WW0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ XS Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WW0(XS xs, int i) {
        super(2);
        this.P = i;
        this.Q = xs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ?? r2;
        boolean z;
        XS xs;
        String strJ;
        String strJ2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    XS xs2 = this.Q;
                    DA2.b(xs2.b(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, C6536oI.N(), c7639sQ, 0, 3120, 55294);
                    String strJ3 = AbstractC5952m63.j(R.string.toolsui_mkt_sheet_meta, new Object[]{AbstractC5257jX0.q(xs2.d, c7639sQ), AbstractC5952m63.i(AbstractC5257jX0.o(xs2.c), c7639sQ), AbstractC5952m63.i(AbstractC5257jX0.p(xs2.n), c7639sQ)}, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strJ3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.h(C2527Yh1.b, 0.0f, 380, 1), AbstractC9058xh3.c(0, c7639sQ2, 0, 1));
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA2);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                    XS xs3 = this.Q;
                    boolean zC = xs3.c();
                    String str = xs3.f;
                    if (zC) {
                        r2 = 0;
                        c7639sQ2.b0(-1316674834);
                        c7639sQ2.b0(1897188151);
                        z = true;
                        if (!AbstractC8011tn2.o(str)) {
                            AbstractC5257jX0.g(AbstractC5952m63.i(R.string.toolsui_mkt_b_hook, c7639sQ2), str, c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                        c7639sQ2.b0(1897192600);
                        xs = xs3;
                        for (GY1 gy1 : xs.l) {
                            if (AbstractC8011tn2.o(gy1.a)) {
                                strJ = AbstractC7896tN0.g(c7639sQ2, -239674551, R.string.toolsui_mkt_b_scene, c7639sQ2, false);
                            } else {
                                c7639sQ2.b0(-239672044);
                                strJ = AbstractC5952m63.j(R.string.toolsui_mkt_b_scene_at, new Object[]{gy1.a}, c7639sQ2);
                                c7639sQ2.r(false);
                            }
                            String str2 = gy1.c;
                            String strJ4 = AbstractC8011tn2.o(str2) ? "" : AbstractC5952m63.j(R.string.toolsui_mkt_b_on_screen, new Object[]{str2}, c7639sQ2);
                            String str3 = gy1.d;
                            List listI = AbstractC6820pM.i(gy1.b, strJ4, AbstractC8011tn2.o(str3) ? "" : AbstractC5952m63.j(R.string.toolsui_mkt_b_voiceover, new Object[]{str3}, c7639sQ2));
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : listI) {
                                if (!AbstractC8011tn2.o((String) obj3)) {
                                    arrayList.add(obj3);
                                }
                            }
                            AbstractC5257jX0.g(strJ, AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                        c7639sQ2.b0(1897213599);
                        int i3 = 0;
                        for (Object obj4 : xs.k) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            C9568zc2 c9568zc2 = (C9568zc2) obj4;
                            String strJ5 = AbstractC5952m63.j(R.string.toolsui_mkt_b_slide, new Object[]{String.valueOf(i4)}, c7639sQ2);
                            boolean zO = AbstractC8011tn2.o(c9568zc2.b);
                            String string = c9568zc2.a;
                            if (!zO) {
                                StringBuilder sbI = AbstractC6079mb1.i(string, "\n");
                                sbI.append(c9568zc2.b);
                                string = sbI.toString();
                            }
                            AbstractC5257jX0.g(strJ5, string, c7639sQ2, 0);
                            i3 = i4;
                        }
                        c7639sQ2.r(false);
                        c7639sQ2.b0(1897223328);
                        String str4 = xs.g;
                        if (!AbstractC8011tn2.o(str4)) {
                            AbstractC5257jX0.g(AbstractC5952m63.i(R.string.toolsui_mkt_b_caption, c7639sQ2), str4, c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                        c7639sQ2.b0(1897227127);
                        String str5 = xs.j;
                        if (!AbstractC8011tn2.o(str5)) {
                            AbstractC5257jX0.g(AbstractC5952m63.i(R.string.toolsui_mkt_b_body, c7639sQ2), str5, c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                        c7639sQ2.b0(1897230644);
                        String str6 = xs.i;
                        if (!AbstractC8011tn2.o(str6)) {
                            AbstractC5257jX0.g(AbstractC5952m63.i(R.string.toolsui_mkt_b_cta, c7639sQ2), str6, c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                        c7639sQ2.b0(1897234101);
                        if (!xs.h.isEmpty()) {
                            AbstractC5257jX0.g(AbstractC5952m63.i(R.string.toolsui_mkt_b_hashtags, c7639sQ2), AbstractC6552oM.Q(xs.h, " ", null, null, null, 62), c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                        List list = xs.t;
                        if (!list.isEmpty()) {
                            AbstractC5257jX0.g(AbstractC5952m63.i(R.string.toolsui_mkt_b_images, c7639sQ2), AbstractC5952m63.j(R.string.toolsui_mkt_b_images_saved, new Object[]{String.valueOf(list.size())}, c7639sQ2), c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ2.b0(-1317068658);
                        if (AbstractC8011tn2.o(str)) {
                            strJ2 = AbstractC7896tN0.g(c7639sQ2, 1897178732, R.string.toolsui_mkt_only_idea, c7639sQ2, false);
                        } else {
                            c7639sQ2.b0(1897181180);
                            strJ2 = AbstractC5952m63.j(R.string.toolsui_mkt_only_idea_hook, new Object[]{str}, c7639sQ2);
                            c7639sQ2.r(false);
                        }
                        String str7 = strJ2;
                        ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                        C4506gi.a.a();
                        DA2.b(str7, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
                        r2 = 0;
                        c7639sQ2.r(false);
                        xs = xs3;
                        z = true;
                    }
                    c7639sQ2.b0(1897249139);
                    long j = xs.o;
                    if (j > 0) {
                        AbstractC5257jX0.g(AbstractC5952m63.i(R.string.toolsui_mkt_b_planned, c7639sQ2), NK.e(j, AbstractC5257jX0.d), c7639sQ2, r2);
                    }
                    c7639sQ2.r(r2);
                    c7639sQ2.r(z);
                }
                return UG2.a;
        }
    }
}
