package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Hi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0762Hi {
    public static final C0494Et a = new C0494Et();

    public static final void a(String str, String str2, TZ0 tz0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1985445584);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(tz0) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.e(c7639sQ, new C8724wT0((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), null), UG2.a);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C7916tS0.e, c7639sQ);
            C8322uy1 c8322uy1 = (C8322uy1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.n0, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(C7916tS0.f, c7639sQ);
            Integer numValueOf = Integer.valueOf(((Number) interfaceC6123mk1F2.getValue()).intValue());
            c7639sQ.b0(411896489);
            boolean zG = c7639sQ.g(interfaceC6123mk1F2) | c7639sQ.g(c8322uy1);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (zG || objQ == obj) {
                objQ = new C8992xT0(null, interfaceC6123mk1F2, c8322uy1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ, numValueOf);
            boolean z = c8322uy1.h() != 0;
            c7639sQ.b0(411900988);
            boolean zG2 = c7639sQ.g(c8322uy1);
            Object objQ2 = c7639sQ.Q();
            if (zG2 || objQ2 == obj) {
                objQ2 = new C8250uh(15, c8322uy1);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC7693sc3.a(z, (InterfaceC0035Ai0) objQ2, c7639sQ, 0, 0);
            c7639sQ.b0(411902653);
            String string = AbstractC5868ln2.s0(str).toString();
            if (AbstractC8011tn2.o(string)) {
                string = AbstractC5952m63.i(R.string.toolsui_ludo_you, c7639sQ);
            }
            String str3 = string;
            c7639sQ.r(false);
            String string2 = AbstractC5868ln2.s0(str2).toString();
            if (AbstractC8011tn2.o(string2)) {
                string2 = "Maya";
            }
            String str4 = string2;
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == obj) {
                objQ3 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ3).O;
            String strI = AbstractC5952m63.i(R.string.toolsui_ludo_title, c7639sQ);
            c7639sQ.b0(411910465);
            boolean zG3 = c7639sQ.g(c8322uy1) | ((i2 & 896) == 256);
            Object objQ4 = c7639sQ.Q();
            if (zG3 || objQ4 == obj) {
                objQ4 = new C4654hG(tz0, c8322uy1, 1);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.f(strI, (InterfaceC0035Ai0) objQ4, AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ), null, false, null, LO.a, ZF2.m(1456506360, c7639sQ, new C3261c4(c8322uy1, str3, str4, interfaceC6123mk1F, (C3639dU) wu)), c7639sQ, 14155776, 56);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7583sC(str, str2, tz0, i, 3);
        }
    }

    public static final void b(FT0 ft0, int i, ArrayList arrayList, int i2, Set set, Set set2, C7639sQ c7639sQ, int i3, int i4) {
        c7639sQ.d0(864839374);
        int i5 = i4 & 16;
        V50 v50 = V50.O;
        Set set3 = i5 != 0 ? v50 : set;
        Set set4 = (i4 & 32) != 0 ? v50 : set2;
        float f = 1.0f;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(6), C8289uq0.X, c7639sQ, 6);
        int i6 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
        Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ.b0(-1137728622);
        int i7 = 0;
        while (i7 < ft0.a) {
            ZR0 zr0C = ft0.c(i7);
            boolean z = i7 == i2;
            long jB = AbstractC8452vS0.b(zr0C);
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC7956tb3.m(z, jB, new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), true), ZF2.m(608393971, c7639sQ, new C8905x8(i7, set3, set4, ft0, zr0C, arrayList, i)), c7639sQ, 3072);
            i7++;
            f = 1.0f;
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, false, true);
        if (bo1G != null) {
            bo1G.d = new C9528zT0(ft0, i, arrayList, i2, set3, set4, i3, i4);
        }
    }

    public static final void c(InterfaceC3170bi1 interfaceC3170bi1, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-2105228848);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2497Ya c2497Ya = C2497Ya.i;
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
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
            Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC1258Mc0.l((i4 >> 6) & 14, jn, c7639sQ, true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2601Za(interfaceC3170bi1, jn, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    public static final void d(C3632dS0 c3632dS0, InterfaceC0035Ai0 interfaceC0035Ai0, S8 s8, C7639sQ c7639sQ, int i) {
        Object next;
        ZR0 zr0;
        String string;
        c7639sQ.d0(-1732950761);
        C8322uy1 c8322uy1 = (C8322uy1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.m0, c7639sQ, 3080, 6);
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.l0, c7639sQ, 3080, 6);
        Set set = FT0.g;
        List listF = C6718oz0.f(c8322uy1.h());
        C7781sx0 c7781sx0 = ZR0.Q;
        String str = (String) interfaceC6123mk1.getValue();
        c7781sx0.getClass();
        Iterator it = ZR0.W.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((ZR0) next).P, (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) ? null : string.toLowerCase(Locale.ROOT)));
        ZR0 zr1 = (ZR0) next;
        if (zr1 == null) {
            zr0 = ZR0.RED;
        } else {
            if (!listF.contains(zr1)) {
                zr1 = null;
            }
            if (zr1 == null) {
                zr0 = ZR0.RED;
            } else {
                zr0 = zr1;
            }
        }
        Set set2 = FT0.g;
        FT0 ft0P = C6718oz0.p(c8322uy1.h());
        int iIndexOf = listF.indexOf(zr0);
        if (iIndexOf < 0) {
            iIndexOf = 0;
        }
        ZR0 zr2 = zr0;
        XR0.a(ft0P, iIndexOf, Q50.O, -1, null, 0L, AbstractC5952m63.i(R.string.toolsui_ludo_board_desc, c7639sQ), null, null, c7639sQ, 224648, 384);
        c7639sQ.b0(1654135733);
        if (c3632dS0.c) {
            AbstractC7956tb3.l((i << 3) & 896, c7639sQ, interfaceC0035Ai0, null, AbstractC5952m63.i(R.string.toolsui_ludo_continue, c7639sQ), AbstractC5952m63.i(R.string.toolsui_ludo_continue_sub, c7639sQ));
        }
        c7639sQ.r(false);
        Bb3.d(d.d(C2527Yh1.b, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(2066032838, c7639sQ, new C3261c4(listF, zr2, s8, c8322uy1, interfaceC6123mk1, 5)), c7639sQ, 14155782, 62);
        Th3.c("ludo", null, null, c7639sQ, 6, 6);
        AbstractC4191fY0.d("ludo", null, c7639sQ, 6);
        GT0 gt0 = c3632dS0.m;
        int i2 = gt0.a;
        if (i2 > 0) {
            AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_ludo_stats, new Object[]{String.valueOf(i2), String.valueOf(gt0.b)}, c7639sQ), null, false, false, null, null, c7639sQ, 0, 62);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) c3632dS0, interfaceC0035Ai0, (InterfaceC0347Di0) s8, i, 28);
        }
    }

    public static final void e(C3632dS0 c3632dS0, String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long jA;
        int i3 = 1;
        c7639sQ.d0(423583924);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(1880117330);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, H53.Y);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        c7639sQ.r(false);
        FT0 ft0 = c3632dS0.b;
        c7639sQ.b0(1880119484);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        if (ft0 == null) {
            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(6970494, c7639sQ, new C9416z3(8, interfaceC0035Ai0)), c7639sQ, 14155782, 62);
            c7639sQ.r(false);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C6849pT0(c3632dS0, str, str2, interfaceC0035Ai0, i, 0);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        c7639sQ.b0(1880132835);
        ZB0 zb0O = AbstractC9316yf3.o(0, ft0.a);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        YB0 it = zb0O.iterator();
        while (true) {
            boolean z = it.Q;
            i2 = c3632dS0.d;
            if (!z) {
                break;
            }
            int iA = it.a();
            c7639sQ.b0(1880133019);
            String strJ = iA == i2 ? str : AbstractC5952m63.j(R.string.toolsui_ludo_her_seat, new Object[]{str2, j(ft0.c(iA), c7639sQ)}, c7639sQ);
            c7639sQ.r(false);
            arrayList.add(strJ);
        }
        c7639sQ.r(false);
        boolean z2 = c3632dS0.c;
        int i4 = ft0.c;
        b(ft0, c3632dS0.d, arrayList, z2 ? i4 : -1, null, null, c7639sQ, 520, 48);
        boolean z3 = c3632dS0.h;
        List list = z3 ? c3632dS0.i : Q50.O;
        int i5 = c3632dS0.d;
        C3639dU c3639dU = (C3639dU) wu;
        XR0.a(ft0, i5, list, z3 ? i5 : -1, c3632dS0.j, c3632dS0.k, AbstractC5952m63.i(R.string.toolsui_ludo_board_desc, c7639sQ), null, new C5976mC(c3639dU, i3), c7639sQ, 33288, 128);
        boolean z4 = z2 && i4 == i2 && !c3632dS0.l;
        boolean z5 = z4 && !z3;
        Long lValueOf = ft0.e() ? Long.valueOf(c3632dS0.k) : null;
        EnumC8377v92 enumC8377v92 = ft0.e == i2 ? EnumC8377v92.h0 : EnumC8377v92.i0;
        C8720wS0 c8720wS0 = c3632dS0.j;
        if (c8720wS0 != null) {
            C7916tS0 c7916tS0 = C7916tS0.a;
            jA = C7916tS0.a(c8720wS0);
        } else {
            jA = 0;
        }
        AbstractC4738ha3.a(lValueOf, enumC8377v92, jA, c7639sQ, 0);
        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, null, ZF2.m(-1264069405, c7639sQ, new UT(c3632dS0, ft0, z5, c3639dU, arrayList)), c7639sQ, 12582918, 126);
        if (z2) {
            c7639sQ.b0(-1842385172);
            AbstractC7956tb3.a(null, ZF2.m(-911024740, c7639sQ, new C8188uT0(z5, str2, z4, c3639dU, interfaceC6123mk1)), c7639sQ, 48);
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(-1841847260);
            AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_ludo_new_game, c7639sQ), interfaceC0035Ai0, null, AbstractC6726p03.k0(), false, c7639sQ, (i >> 6) & 112, 20);
            c7639sQ.r(false);
        }
        if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
            String strI = AbstractC5952m63.i(R.string.toolsui_ludo_quit_confirm, c7639sQ);
            c7639sQ.b0(1880256071);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new YS0(interfaceC6123mk1, 5);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            AbstractC9564zb3.b(strI, (InterfaceC0035Ai0) objQ3, AbstractC5952m63.i(R.string.toolsui_ludo_cancel, c7639sQ), null, AbstractC5952m63.i(R.string.toolsui_ludo_quit_yes, c7639sQ), new OB(c3639dU, interfaceC6123mk1, 3), true, c7639sQ, 1572912, 8);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C6849pT0(c3632dS0, str, str2, interfaceC0035Ai0, i, 1);
        }
    }

    public static final String f(ArrayList arrayList, int i) {
        return (String) ((i < 0 || i > AbstractC6820pM.f(arrayList)) ? "?" : arrayList.get(i));
    }

    public static final void g(int i, C8322uy1 c8322uy1) {
        c8322uy1.i(i);
    }

    public static final boolean h(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final void i(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbA = AbstractC2868ab2.a(j, "size=", " offset=");
            sbA.append(j2);
            sbA.append(" byteCount=");
            sbA.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbA.toString());
        }
    }

    public static final String j(ZR0 zr0, C7639sQ c7639sQ) {
        int i;
        c7639sQ.b0(-2070697208);
        int iOrdinal = zr0.ordinal();
        if (iOrdinal == 0) {
            i = R.string.toolsui_ludo_red;
        } else if (iOrdinal == 1) {
            i = R.string.toolsui_ludo_green;
        } else if (iOrdinal == 2) {
            i = R.string.toolsui_ludo_yellow;
        } else {
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            i = R.string.toolsui_ludo_blue;
        }
        String strI = AbstractC5952m63.i(i, c7639sQ);
        c7639sQ.r(false);
        return strI;
    }
}
