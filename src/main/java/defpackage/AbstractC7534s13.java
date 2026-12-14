package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: s13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7534s13 {
    public static final int[] a = {63, 145, 34, 122, 196, 8, 94, 179, 17, 215, 108, 154, 64, 226, 133, 29};
    public static final int[] b = {15, 200, 18, 105, 194, 15, 116, 53, 89, 25, 81, 152, 65, 228, 141, 55, 185, 217, 236, 71, 199, 9, 89, 176, 83, 215, 104, 72, 249, 212, 90, 196, 87, 187, 91, 158, 241, 171, 63, 115, 252, 96, 135, 0, 124, 123, 77, 66, 1, 77, 90, 237, 107, 10, 18, 155, 16, 175, 220, 38, 54, 152, 69, 1, 106, 45, 121, 73, 8, 250, 71, 217, 159, 187, 117, 187, 41, 106, 66, 143, 71, 18, 170, 19, 218, 206, 149, 145, 0, 169, 11};
    public static final int[] c = new int[0];

    public static final void a(boolean z, long j, I3 i3, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-44691362);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(i3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = 14;
            AbstractC4743hb3.a(d.d(C2527Yh1.b, 1.0f), j, 18, new C2175Ux1(f, f, f, f), ZF2.m(-1721908079, c7639sQ, new C7689sc(z, i3, 4)), c7639sQ, (i2 & 112) | 28038, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2307We1(z, j, i3, i);
        }
    }

    public static final void b(C3952ee1 c3952ee1, long j, String str, C2397Xb c2397Xb, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1729897447);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c3952ee1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c2397Xb) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = 14;
            AbstractC4743hb3.a(d.d(C2527Yh1.b, 1.0f), j, 18, new C2175Ux1(f, f, f, f), ZF2.m(1931975174, c7639sQ, new C2411Xe1(c3952ee1, str, j, c2397Xb)), c7639sQ, (i2 & 112) | 28038, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5448kE(c3952ee1, j, str, c2397Xb, i);
        }
    }

    public static final void c(int i, boolean z, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2) {
        int i3;
        long j2;
        c7639sQ.d0(2103570422);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(androidx.compose.foundation.a.e(AbstractC7183qh3.a(d.d(C2527Yh1.b, 1.0f), RW1.b(12)), false, null, null, interfaceC0035Ai0, 7), 0.0f, 6, 1);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i4 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            String strJ = AbstractC5952m63.j(R.string.shell_yaad_hidden_title, new Object[]{String.valueOf(i)}, c7639sQ);
            if (z) {
                j2 = j;
            } else {
                C4506gi.a.a();
                j2 = C4506gi.c().q;
            }
            ZA2 za2L = C6536oI.L();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(strJ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ, 0, 0, 65528);
            String str = z ? "−" : "+";
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2515Ye1(i, z, j, interfaceC0035Ai0, i2);
        }
    }

    public static final void d(JJ2 jj2, int i, long j, String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(-1152643257);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.g(jj2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.g(str) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((46811 & i3) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = 14;
            AbstractC4743hb3.a(d.d(C2527Yh1.b, 1.0f), j, 18, new C2175Ux1(f, f, f, f), ZF2.m(-416779782, c7639sQ, new C2619Ze1(interfaceC0035Ai0, jj2, str, i, j)), c7639sQ, ((i3 >> 3) & 112) | 28038, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3493cw0(jj2, i, j, str, interfaceC0035Ai0, i2);
        }
    }

    public static final void e(CL1 cl1, long j, String str, C7038q92 c7038q92, C1591Ph1 c1591Ph1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1127641729);
        float f = 14;
        AbstractC4743hb3.a(d.d(C2527Yh1.b, 1.0f), j, 18, new C2175Ux1(f, f, f, f), ZF2.m(303909550, c7639sQ, new Q91(cl1, j, str, c7038q92, c1591Ph1)), c7639sQ, (i & 112) | 28038, 0);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new R91(cl1, j, str, c7038q92, c1591Ph1, i, 2);
        }
    }

    public static final void f(String str, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(1151156623);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C4506gi.a.a();
            DA2.b(str, a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, 4, 7), C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, i3 & 14, 0, 65528);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3728do0(i, 5, interfaceC3170bi2, str);
        }
    }

    public static final void g(String str, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1875932366);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(C2527Yh1.b, RW1.b(14)), false, null, null, interfaceC0035Ai0, 7), 12, 8);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, (i2 & 14) | ((i2 << 3) & 896), 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new P91(str, j, interfaceC0035Ai0, i, 1);
        }
    }

    public static final String h(String str, C7639sQ c7639sQ) {
        c7639sQ.b0(51382856);
        String[] stringArray = Dg3.k(c7639sQ).getStringArray(R.array.shell_yaad_card_fields);
        Iterator it = GL1.a.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (AbstractC2894ag3.b(((C5911ly1) it.next()).O, str)) {
                break;
            }
            i++;
        }
        if (i >= 0 && i < stringArray.length) {
            str = stringArray[i];
        }
        c7639sQ.r(false);
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002a  */
    public static C1808Rj2 i(C1912Sj2 c1912Sj2, float f, C1912Sj2 c1912Sj3, float f2, float f3, float f4, String str, long j) {
        int i;
        boolean z = c1912Sj3 != null && f2 >= 0.0f && f - f2 < 0.06f;
        boolean z2 = !z;
        String str2 = z ? c1912Sj3.a : "";
        String str3 = c1912Sj2.a;
        if (f >= f3) {
            i = 1;
        } else if (f >= f4 && !AbstractC8011tn2.o(str) && j <= 180000 && j >= 0) {
            i = 2;
            if (!k(str3, str) && (z2 || !k(str2, str))) {
                i = 3;
            }
        } else {
            i = 3;
        }
        String str4 = c1912Sj2.b;
        if (i == 3) {
            return new C1808Rj2(3, 12, str4, (String) null);
        }
        if (!z || c1912Sj3 == null) {
            if (i != 1) {
                str3 = null;
            }
            return new C1808Rj2(i, 4, str4, str3);
        }
        int i2 = c1912Sj3.c;
        int i3 = c1912Sj2.c;
        if (i2 < i3) {
            c1912Sj2 = c1912Sj3;
        }
        if (i != 1 || i2 != i3) {
            str3 = null;
        }
        return new C1808Rj2(i, c1912Sj2.b, c1912Sj3, str3);
    }

    public static ArrayList j() {
        List listI = AbstractC6820pM.i(b, c);
        ArrayList<int[]> arrayList = new ArrayList();
        Iterator it = listI.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!(((int[]) next).length == 0)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (int[] iArr : arrayList) {
            int length = iArr.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) (iArr[i] ^ a[i % 16]);
            }
            arrayList2.add(bArr);
        }
        return arrayList2;
    }

    public static boolean k(String str, String str2) {
        return AbstractC8011tn2.n(AbstractC5868ln2.s0(str).toString(), AbstractC5868ln2.s0(str2).toString()) && (AbstractC8011tn2.o(str) ^ true);
    }
}
