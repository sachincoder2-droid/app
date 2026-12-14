package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: pb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6885pb3 {
    public static C6986pz0 a;

    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, float f, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(347008879);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.d(f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC1837Rr.a(a.b(AbstractC5673l42.a(d.l(interfaceC3170bi1, f), C3169bi0.r0), new D7(2, C2618Ze0.i0)), c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2926ao0(interfaceC3170bi1, f, i, 0);
        }
    }

    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, float f, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(282845447);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.d(f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC1837Rr.a(a.b(AbstractC5673l42.a(d.l(interfaceC3170bi1, f), C3169bi0.t0), new D7(2, C2618Ze0.j0)), c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2926ao0(interfaceC3170bi1, f, i, 1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    public static final void c(String str, InterfaceC3170bi1 interfaceC3170bi1, float f, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        c7639sQ.d0(-329516485);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= c7639sQ.d(f) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 731) != 146 || !c7639sQ.F()) {
            if (i4 != 0) {
                interfaceC3170bi1 = C2527Yh1.b;
            }
            if (i5 != 0) {
                f = AbstractC0039Aj0.N;
            }
            switch (str) {
                case "carrom":
                    c7639sQ.b0(492067284);
                    a(interfaceC3170bi1, f, c7639sQ, (i3 >> 3) & 126);
                    c7639sQ.r(false);
                    break;
                case "snakes":
                    c7639sQ.b0(492065556);
                    g(interfaceC3170bi1, f, c7639sQ, (i3 >> 3) & 126);
                    c7639sQ.r(false);
                    break;
                case "ludo":
                    c7639sQ.b0(492062226);
                    e(interfaceC3170bi1, f, c7639sQ, (i3 >> 3) & 126);
                    c7639sQ.r(false);
                    break;
                case "chess":
                    c7639sQ.b0(492063859);
                    b(interfaceC3170bi1, f, c7639sQ, (i3 >> 3) & 126);
                    c7639sQ.r(false);
                    break;
                default:
                    c7639sQ.b0(492068627);
                    AbstractC1837Rr.a(d.l(interfaceC3170bi1, f), c7639sQ, 0);
                    c7639sQ.r(false);
                    break;
            }
        } else {
            c7639sQ.V();
        }
        InterfaceC3170bi1 interfaceC3170bi2 = interfaceC3170bi1;
        float f2 = f;
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3194bo0(str, interfaceC3170bi2, f2, i, i2);
        }
    }

    public static final void d(String str, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        InterfaceC3170bi1 interfaceC3170bi2;
        int i2;
        boolean z = true;
        boolean z2 = false;
        c7639sQ.d0(1911522960);
        int i3 = ((i & 14) == 0 ? (c7639sQ.g(str) ? 4 : 2) | i : i) | 48;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
            i2 = 0;
        } else {
            interfaceC3170bi2 = C2527Yh1.b;
            QW1 qw1B = RW1.b(AbstractC0039Aj0.t);
            boolean zEquals = str.equals("ludo");
            InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
            if (zEquals) {
                c7639sQ.b0(-1139275595);
                InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(AbstractC5673l42.a(d.l(interfaceC3170bi2, AbstractC0039Aj0.s), C3461co0.Q), C0247Cj0.M, qw1B);
                float f = AbstractC0039Aj0.u;
                InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(interfaceC3170bi1B, f);
                int i4 = 6;
                MM mmA = KM.a(AbstractC8255ui.g(f), C8289uq0.a0, c7639sQ, 6);
                int i5 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                boolean z3 = interfaceC5041ii instanceof InterfaceC5041ii;
                if (!z3) {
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
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(878569312);
                for (List list : AbstractC6820pM.i(AbstractC6820pM.i(new C8427vM(C0247Cj0.D), new C8427vM(C0247Cj0.E)), AbstractC6820pM.i(new C8427vM(C0247Cj0.F), new C8427vM(C0247Cj0.G)))) {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z);
                    Ki3 ki3 = AbstractC8255ui.a;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC0039Aj0.u), C8289uq0.X, c7639sQ, i4);
                    int i6 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    c7639sQ.b0(-808439872);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        long j = ((C8427vM) it.next()).a;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        AbstractC1837Rr.a(androidx.compose.foundation.a.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true).k(d.c), j, RW1.b(AbstractC0039Aj0.v)), c7639sQ, 0);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    z = true;
                    z2 = false;
                    i4 = 6;
                }
                boolean z4 = z2;
                AbstractC9355yo2.l(c7639sQ, z4, z, z4);
                i2 = 0;
            } else {
                c7639sQ.b0(-1138655781);
                float f2 = AbstractC0039Aj0.s;
                InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.l(interfaceC3170bi2, f2), qw1B), n(str), AbstractC5416k63.a);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                int i7 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD2 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
                MP mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
                c(str, d.c, f2, c7639sQ, (i3 & 14) | 432, 0);
                c7639sQ.r(true);
                i2 = 0;
                c7639sQ.r(false);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3728do0(i, i2, interfaceC3170bi2, str);
        }
    }

    public static final void e(InterfaceC3170bi1 interfaceC3170bi1, float f, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1988749161);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.d(f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC1837Rr.a(a.b(AbstractC5673l42.a(d.l(interfaceC3170bi1, f), C3461co0.R), new D7(2, C2618Ze0.k0)), c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2926ao0(interfaceC3170bi1, f, i, 2);
        }
    }

    public static final void f(int i, C7639sQ c7639sQ) {
        String str;
        String string;
        c7639sQ.d0(-1898680912);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            C2544Yl2 c2544Yl2 = AbstractC8125uD1.a;
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c2544Yl2, c7639sQ);
            String str2 = (String) interfaceC6123mk1F.getValue();
            c7639sQ.b0(1713119278);
            C6536oI c6536oI = C6300nQ.a;
            if (str2 == null) {
                c7639sQ.b0(1713119681);
                Object objQ = c7639sQ.Q();
                if (objQ == c6536oI) {
                    String strF = (String) c2544Yl2.getValue();
                    if (strF == null) {
                        strF = AbstractC0094Ax.f(applicationContext, "maya_face_photos", 0, "person", null);
                    }
                    objQ = strF;
                    c7639sQ.l0(objQ);
                }
                str2 = (String) objQ;
                c7639sQ.r(false);
            }
            String str3 = str2;
            c7639sQ.r(false);
            C2544Yl2 c2544Yl3 = AbstractC8125uD1.b;
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c2544Yl3, c7639sQ);
            c7639sQ.b0(1713127409);
            if (((String) interfaceC6123mk1F.getValue()) != null) {
                str = (String) interfaceC6123mk1F2.getValue();
            } else {
                c7639sQ.b0(1713128742);
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    String strF2 = (String) c2544Yl3.getValue();
                    if (strF2 == null) {
                        strF2 = AbstractC0094Ax.f(applicationContext, "maya_face_photos", 0, "album", null);
                    }
                    objQ2 = strF2;
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                str = (String) objQ2;
            }
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(C5582kj0.c, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(C6639og0.c, c7639sQ);
            c7639sQ.b0(1713135991);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == c6536oI) {
                objQ3 = T03.h("", h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
            Object objI = AbstractC9355yo2.i(1713137510, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1713139609, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = R03.d(0);
                c7639sQ.l0(objI2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI2;
            Object objI3 = AbstractC9355yo2.i(1713141330, c7639sQ, false);
            if (objI3 == c6536oI) {
                int i2 = Build.VERSION.SDK_INT;
                boolean z = true;
                if (i2 < 34 ? i2 < 33 ? AbstractC4986iW.d(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 && AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                    z = false;
                }
                objI3 = AbstractC1329Mu.b(z, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            c7639sQ.r(false);
            BU0 bu0G = AbstractC7837t83.g(new I2(5), new J3(19, interfaceC6123mk3, applicationContext), c7639sQ, 8);
            String string2 = ((InterfaceC4780hj0) interfaceC6123mk1F3.getValue()) instanceof C4512gj0 ? "running" : ((InterfaceC4780hj0) interfaceC6123mk1F3.getValue()).toString();
            InterfaceC5835lg0 interfaceC5835lg0 = (InterfaceC5835lg0) interfaceC6123mk1F4.getValue();
            C5567kg0 c5567kg0 = interfaceC5835lg0 instanceof C5567kg0 ? (C5567kg0) interfaceC5835lg0 : null;
            if (c5567kg0 == null || (string = AbstractC6494o8.j("running/", c5567kg0.e / 25)) == null) {
                string = ((InterfaceC5835lg0) interfaceC6123mk1F4.getValue()).toString();
            }
            Boolean bool = (Boolean) interfaceC6123mk3.getValue();
            bool.getClass();
            A03.h(new Object[]{str3, str, string2, string, bool}, new C8661wD1(null, interfaceC6123mk2, interfaceC6123mk1, interfaceC6123mk3, c8322uy1, applicationContext, str3, str), c7639sQ);
            List list = (List) interfaceC6123mk2.getValue();
            C2234Vm0 c2234Vm0 = new C2234Vm0(3);
            FillElement fillElement = d.c;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C8427vM c8427vM = new C8427vM(C4506gi.c().f);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A = androidx.compose.foundation.a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
            float f = 12;
            C2175Ux1 c2175Ux1 = new C2175Ux1(f, f, f, f);
            float f2 = 6;
            AbstractC2899ah3.a(c2234Vm0, interfaceC3170bi1A, null, c2175Ux1, false, AbstractC8255ui.g(f2), AbstractC8255ui.g(f2), null, false, new C0003Aa0(bu0G, interfaceC6123mk1, interfaceC6123mk1F4, interfaceC6123mk3, interfaceC6123mk1F3, c8322uy1, applicationContext, str3, str, list), c7639sQ, 1772544);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 9);
        }
    }

    public static final void g(InterfaceC3170bi1 interfaceC3170bi1, float f, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1076331288);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.d(f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC1837Rr.a(a.b(AbstractC5673l42.a(d.l(interfaceC3170bi1, f), C3461co0.S), new D7(2, C2618Ze0.l0)), c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2926ao0(interfaceC3170bi1, f, i, 3);
        }
    }

    public static final void h(long j, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        int i3 = i;
        c7639sQ.d0(584967702);
        if ((i3 & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = i3;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1766024374);
            boolean z2 = (i2 & 14) == 4;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j);
                c7639sQ.l0(objQ);
            }
            Uri uri = (Uri) objQ;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1L = T03.l(null, Long.valueOf(j), new C9197yD1(context, uri, j, null), c7639sQ, ((i2 << 3) & 112) | 518);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(C2527Yh1.b, 1.0f), RW1.b(10));
            C4506gi.a.a();
            InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(androidx.compose.foundation.a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a), false, null, null, new C5806la1(20, context, uri), 7);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C6613ob c6613ob = (C6613ob) interfaceC6123mk1L.getValue();
            c7639sQ.b0(-691259278);
            if (c6613ob == null) {
                z = true;
            } else {
                z = true;
                AbstractC5030if3.b(c6613ob, null, d.c, C6044mT.a, c7639sQ, 25016, 232);
            }
            c7639sQ.r(false);
            c7639sQ.r(z);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new WD(j, i3, 5);
        }
    }

    public static final void i(InterfaceC2990b30 interfaceC2990b30, C1461Ob c1461Ob, long j, float f) {
        InterfaceC2990b30.Q(interfaceC2990b30, c1461Ob, j, new C8279un2(f, 0.0f, 1, 0, null, 26), 52);
    }

    public static final C1461Ob j(String str) {
        AW2 aw2 = new AW2(13);
        ArrayList arrayList = (ArrayList) aw2.P;
        if (arrayList == null) {
            arrayList = new ArrayList();
            aw2.P = arrayList;
        } else {
            arrayList.clear();
        }
        aw2.q(str, arrayList);
        C1461Ob c1461ObA = AbstractC7148qa3.a();
        ArrayList arrayList2 = (ArrayList) aw2.P;
        return arrayList2 != null ? Ea3.g(arrayList2, c1461ObA) : AbstractC7148qa3.a();
    }

    public static final void k(InterfaceC2990b30 interfaceC2990b30, float f, float f2, float f3, float f4, float f5, long j) {
        InterfaceC2990b30.d0(interfaceC2990b30, j, R73.a(f, f2), AbstractC4986iW.a(f3, f4), AbstractC6923pj1.a(f5, f5), null, 240);
    }

    public static final void l(InterfaceC2990b30 interfaceC2990b30, float f, float f2) {
        m(interfaceC2990b30, f, f2, 4.0f, C0247Cj0.a0);
        interfaceC2990b30.G(C0247Cj0.S, 4.0f, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(f, f2), 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(1.0f, 0.0f, 0, 0, null, 30), null, 3);
    }

    public static final void m(InterfaceC2990b30 interfaceC2990b30, float f, float f2, float f3, long j) {
        interfaceC2990b30.G(j, f3, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(f, f2), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final long n(String str) {
        switch (str.hashCode()) {
            case -1367590532:
                if (str.equals("carrom")) {
                    List list = C0247Cj0.H;
                    return C0247Cj0.L;
                }
                break;
            case -898031821:
                if (str.equals("snakes")) {
                    List list2 = C0247Cj0.H;
                    return C0247Cj0.K;
                }
                break;
            case 3333076:
                if (str.equals("ludo")) {
                    List list3 = C0247Cj0.H;
                    return C0247Cj0.I;
                }
                break;
            case 94627584:
                if (str.equals("chess")) {
                    List list4 = C0247Cj0.H;
                    return C0247Cj0.J;
                }
                break;
        }
        List list5 = C0247Cj0.H;
        return C0247Cj0.c;
    }

    public static final int o(EnumC3441cj0 enumC3441cj0) {
        int iOrdinal = enumC3441cj0.ordinal();
        if (iOrdinal == 0) {
            return R.string.settings_safety_photos_fail_permission;
        }
        if (iOrdinal == 1) {
            return R.string.settings_safety_photos_fail_model;
        }
        if (iOrdinal == 2) {
            return R.string.settings_safety_photos_fail_no_faces;
        }
        if (iOrdinal == 3) {
            return R.string.settings_safety_photos_fail_battery;
        }
        if (iOrdinal == 4) {
            return R.string.settings_safety_photos_fail_cancelled;
        }
        throw new C6288nN();
    }

    public static final Object p(RB2 rb2, InterfaceC0555Fi0 interfaceC0555Fi0) throws Throwable {
        Object c5752lN;
        Object objL0;
        AbstractC7981tg3.k(rb2, false, new C8598w00(R03.c(rb2.R.h()).c0(rb2.S, rb2, rb2.Q), 0), 3);
        try {
            if (interfaceC0555Fi0 instanceof AbstractC5337jp) {
                ZF2.d(2, interfaceC0555Fi0);
                c5752lN = interfaceC0555Fi0.j(rb2, rb2);
            } else {
                c5752lN = AbstractC3162bg3.h(rb2, interfaceC0555Fi0, rb2);
            }
        } catch (Throwable th) {
            c5752lN = new C5752lN(th, false);
        }
        XU xu = XU.O;
        if (c5752lN == xu || (objL0 = rb2.l0(c5752lN)) == AbstractC5659l13.b) {
            return xu;
        }
        if (objL0 instanceof C5752lN) {
            Throwable th2 = ((C5752lN) objL0).a;
            if (!(th2 instanceof QB2) || ((QB2) th2).O != rb2) {
                throw th2;
            }
            if (c5752lN instanceof C5752lN) {
                throw ((C5752lN) c5752lN).a;
            }
        } else {
            c5752lN = AbstractC5659l13.f(objL0);
        }
        return c5752lN;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object q(long j, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        SB2 sb2;
        C5766lQ1 c5766lQ1;
        if (interfaceC4174fU instanceof SB2) {
            sb2 = (SB2) interfaceC4174fU;
            int i = sb2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                sb2.T = i - Integer.MIN_VALUE;
            } else {
                sb2 = new SB2(interfaceC4174fU);
            }
        } else {
            sb2 = new SB2(interfaceC4174fU);
        }
        Object objP = sb2.S;
        XU xu = XU.O;
        int i2 = sb2.T;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5766lQ1 = sb2.R;
            try {
                Gg3.i(objP);
            } catch (QB2 e) {
                e = e;
                if (e.O == c5766lQ1.O) {
                    return null;
                }
                throw e;
            }
        }
        Gg3.i(objP);
        if (j <= 0) {
            return null;
        }
        C5766lQ1 c5766lQ2 = new C5766lQ1();
        try {
            sb2.getClass();
            sb2.R = c5766lQ2;
            sb2.T = 1;
            RB2 rb2 = new RB2(j, sb2);
            c5766lQ2.O = rb2;
            objP = p(rb2, interfaceC0555Fi0);
            return objP == xu ? xu : objP;
        } catch (QB2 e2) {
            e = e2;
            c5766lQ1 = c5766lQ2;
            if (e.O == c5766lQ1.O) {
                return null;
            }
            throw e;
        }
    }
}
