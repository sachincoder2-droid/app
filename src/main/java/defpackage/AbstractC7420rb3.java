package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.layout.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: rb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7420rb3 {
    public static C6986pz0 a;

    public static final void a(String str, String str2, boolean z, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-682903464);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC0039Aj0.P0;
            float f2 = AbstractC0039Aj0.Q0;
            QW1 qw1C = z ? RW1.c(f, f, f2, f) : RW1.c(f, f, f, f2);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            c7639sQ.b0(-1378243552);
            boolean z2 = (i3 & 896) == 256;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new C0862Ih(z, 1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1D, (InterfaceC0659Gi0) objQ);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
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
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            float f3 = 12;
            InterfaceC3170bi1 interfaceC3170bi1B2 = AbstractC5673l42.b(androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.b(Bb3.j(AbstractC0039Aj0.R0, z ? C0247Cj0.r : C0247Cj0.B, c2527Yh1, qw1C), z ? C0247Cj0.q : C0247Cj0.c, qw1C).k(z ? c2527Yh1 : C4401gJ2.b(1, C0247Cj0.h, c2527Yh1, qw1C)), f3, 8, f3, 6), true, C3461co0.T);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.c0, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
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
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            DA2.b(str, new HorizontalAlignElement(C8289uq0.a0), z ? C0247Cj0.s : C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.C, c7639sQ, i3 & 14, 1572864, 65528);
            c7639sQ.b0(255450704);
            if (!AbstractC8011tn2.o(str2)) {
                DA2.b(str2, androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 2, 0.0f, 0.0f, 13), z ? C0247Cj0.t : C0247Cj0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.V, c7639sQ, ((i3 >> 3) & 14) | 48, 1572864, 65528);
            }
            AbstractC9355yo2.l(c7639sQ, false, true, true);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8(str, str2, z, interfaceC3170bi2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:106:0x0216  */
    /* JADX WARN: Code duplicated, block: B:108:0x0238  */
    /* JADX WARN: Code duplicated, block: B:110:0x023f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0245  */
    /* JADX WARN: Code duplicated, block: B:116:0x0262  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:132:0x0363  */
    /* JADX WARN: Code duplicated, block: B:134:0x0367  */
    /* JADX WARN: Code duplicated, block: B:138:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ed A[LOOP:0: B:93:0x01cd->B:98:0x01ed, LOOP_END] */
    public static final void b(String str, String str2, EnumC8689wK1 enumC8689wK1, String str3, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai2, long j, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        long j2;
        InterfaceC3170bi1 interfaceC3170bi2;
        C2527Yh1 c2527Yh1;
        MP mp;
        long j3;
        C2527Yh1 c2527Yh2;
        InterfaceC3170bi1 interfaceC3170bi3;
        int iCharCount;
        String upperCase;
        long j4;
        MM mmA;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        long j5;
        long j6;
        InterfaceC3170bi1 interfaceC3170bi4;
        int iCodePointAt;
        c7639sQ.d0(645093040);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(enumC8689wK1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.g(str3) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? 131072 : 65536;
        }
        int i5 = i2 | 1572864;
        if ((29360128 & i) == 0) {
            i5 |= c7639sQ.i(interfaceC0035Ai2) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i5 |= 33554432;
        }
        if ((191739611 & i5) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi4 = interfaceC3170bi1;
            j6 = j;
        } else {
            c7639sQ.X();
            int i6 = i & 1;
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            if (i6 == 0 || c7639sQ.D()) {
                List list = C0247Cj0.H;
                int size = list.size();
                i3 = i5 & (-234881025);
                j2 = ((C8427vM) list.get(size <= 0 ? 0 : Math.floorMod(str2.hashCode(), size))).a;
                interfaceC3170bi2 = c2527Yh3;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                j2 = j;
                i3 = i5 & (-234881025);
            }
            c7639sQ.s();
            boolean z = enumC8689wK1 == EnumC8689wK1.ONLINE || enumC8689wK1 == EnumC8689wK1.PLAYING;
            float f = 12;
            float f2 = 10;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(androidx.compose.ui.draw.a.a(androidx.compose.foundation.a.b(d.d(interfaceC3170bi2, 1.0f), C0247Cj0.b, AbstractC5416k63.a), C3461co0.U), f, f2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f2), C8289uq0.Y, c7639sQ, 54);
            int i7 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp2 = C4962iQ.f;
            Ve3.g(c7639sQ, mp2, c3118bX1B);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N2);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O) {
                c2527Yh1 = c2527Yh3;
            } else {
                c2527Yh1 = c2527Yh3;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                C0453Ei2 c0453Ei2 = C0787Ho0.a;
                C6986pz0 c6986pz0 = (C6986pz0) C0787Ho0.f.getValue();
                String strI = AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ);
                j3 = C0247Cj0.i;
                c2527Yh2 = c2527Yh1;
                interfaceC3170bi3 = interfaceC3170bi2;
                d(c6986pz0, strI, j3, AbstractC0039Aj0.I0, AbstractC0039Aj0.J0, interfaceC0035Ai0, null, 0L, c7639sQ, ((i3 << 3) & 458752) | 27648, 192);
                iCharCount = 0;
                while (true) {
                    if (iCharCount < str.length()) {
                        upperCase = "?";
                        break;
                    }
                    iCodePointAt = str.codePointAt(iCharCount);
                    if (Character.isLetterOrDigit(iCodePointAt)) {
                        upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                if (z) {
                    j4 = C0247Cj0.A;
                } else {
                    j4 = C0247Cj0.h;
                }
                AbstractC6349nb3.a(upperCase, j2, j4, EnumC2550Yn0.S, null, null, c7639sQ, 3072, 48);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, mmA);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                DA2.b(str, AbstractC5673l42.b(c2527Yh2, false, C3461co0.V), j3, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.r, c7639sQ, i3 & 14, 1575984, 55288);
                ZA2 za2 = AbstractC0143Bj0.M;
                if (z) {
                    j5 = C0247Cj0.q;
                } else {
                    j5 = C0247Cj0.k;
                }
                DA2.b(str3, null, j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2, c7639sQ, (i3 >> 9) & 14, 1575984, 55290);
                c7639sQ.r(true);
                c7639sQ.b0(634433919);
                if (interfaceC0035Ai2 != null) {
                    float f3 = 4;
                    Bb3.f(AbstractC5952m63.i(R.string.toolsui_gz_invite, c7639sQ), interfaceC0035Ai2, AbstractC4532go0.j, d.h(c2527Yh2, AbstractC0039Aj0.M0, 0.0f, 2), false, false, new C2175Ux1(f, f3, f, f3), c7639sQ, ((i3 >> 18) & 112) | 1576320, 48);
                }
                c7639sQ.r(false);
                d((C6986pz0) C0787Ho0.h.getValue(), AbstractC5952m63.i(R.string.toolsui_gz_menu, c7639sQ), C0247Cj0.j, AbstractC0039Aj0.K0, AbstractC0039Aj0.L0, interfaceC0035Ai1, null, 0L, c7639sQ, (i3 & 458752) | 27648, 192);
                c7639sQ.r(true);
                j6 = j2;
                interfaceC3170bi4 = interfaceC3170bi3;
            }
            AbstractC6494o8.n(i7, c7639sQ, i7, mp4);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            C0453Ei2 c0453Ei3 = C0787Ho0.a;
            C6986pz0 c6986pz1 = (C6986pz0) C0787Ho0.f.getValue();
            String strI2 = AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ);
            j3 = C0247Cj0.i;
            c2527Yh2 = c2527Yh1;
            interfaceC3170bi3 = interfaceC3170bi2;
            d(c6986pz1, strI2, j3, AbstractC0039Aj0.I0, AbstractC0039Aj0.J0, interfaceC0035Ai0, null, 0L, c7639sQ, ((i3 << 3) & 458752) | 27648, 192);
            iCharCount = 0;
            while (true) {
                if (iCharCount < str.length()) {
                    upperCase = "?";
                    break;
                }
                iCodePointAt = str.codePointAt(iCharCount);
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            if (z) {
                j4 = C0247Cj0.A;
            } else {
                j4 = C0247Cj0.h;
            }
            AbstractC6349nb3.a(upperCase, j2, j4, EnumC2550Yn0.S, null, null, c7639sQ, 3072, 48);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, mmA);
            Ve3.g(c7639sQ, mp3, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            DA2.b(str, AbstractC5673l42.b(c2527Yh2, false, C3461co0.V), j3, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.r, c7639sQ, i3 & 14, 1575984, 55288);
            ZA2 za3 = AbstractC0143Bj0.M;
            if (z) {
                j5 = C0247Cj0.q;
            } else {
                j5 = C0247Cj0.k;
            }
            DA2.b(str3, null, j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za3, c7639sQ, (i3 >> 9) & 14, 1575984, 55290);
            c7639sQ.r(true);
            c7639sQ.b0(634433919);
            if (interfaceC0035Ai2 != null) {
                float f4 = 4;
                Bb3.f(AbstractC5952m63.i(R.string.toolsui_gz_invite, c7639sQ), interfaceC0035Ai2, AbstractC4532go0.j, d.h(c2527Yh2, AbstractC0039Aj0.M0, 0.0f, 2), false, false, new C2175Ux1(f, f4, f, f4), c7639sQ, ((i3 >> 18) & 112) | 1576320, 48);
            }
            c7639sQ.r(false);
            d((C6986pz0) C0787Ho0.h.getValue(), AbstractC5952m63.i(R.string.toolsui_gz_menu, c7639sQ), C0247Cj0.j, AbstractC0039Aj0.K0, AbstractC0039Aj0.L0, interfaceC0035Ai1, null, 0L, c7639sQ, (i3 & 458752) | 27648, 192);
            c7639sQ.r(true);
            j6 = j2;
            interfaceC3170bi4 = interfaceC3170bi3;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4800ho0(str, str2, enumC8689wK1, str3, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC3170bi4, interfaceC0035Ai2, j6, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0235  */
    /* JADX WARN: Code duplicated, block: B:106:0x0242  */
    /* JADX WARN: Code duplicated, block: B:107:0x0244  */
    /* JADX WARN: Code duplicated, block: B:110:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x024e  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:120:0x0310  */
    /* JADX WARN: Code duplicated, block: B:122:0x0327  */
    /* JADX WARN: Code duplicated, block: B:124:0x0333  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x012d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0134  */
    /* JADX WARN: Code duplicated, block: B:81:0x0138  */
    /* JADX WARN: Code duplicated, block: B:84:0x014b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Code duplicated, block: B:89:0x0169  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:98:0x022f  */
    public static final void c(String str, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, InterfaceC0035Ai0 interfaceC0035Ai1, boolean z2, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        C2527Yh1 c2527Yh1;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        C3118bX1 c3118bX1B;
        int i7;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        InterfaceC0035Ai0 interfaceC0035Ai4;
        MP mp;
        QW1 qw1B;
        String strI;
        boolean zG;
        Object objQ;
        boolean z4;
        boolean z5;
        Object objQ2;
        boolean z6;
        boolean z7;
        InterfaceC3170bi1 interfaceC3170bi3;
        InterfaceC0035Ai0 interfaceC0035Ai5;
        BO1 bo1V;
        c7639sQ.d0(-1323335595);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        int i8 = i3 | 24576;
        if ((i & 458752) == 0) {
            i8 |= c7639sQ.h(z) ? 131072 : 65536;
        }
        int i9 = i2 & 64;
        if (i9 == 0) {
            if ((3670016 & i) == 0) {
                interfaceC0035Ai2 = interfaceC0035Ai1;
                i8 |= c7639sQ.i(interfaceC0035Ai2) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                i8 |= 12582912;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i & 29360128) == 0) {
                    if (c7639sQ.h(z3)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                    i8 |= i5;
                }
            }
            if ((i8 & 23967451) == 4793490 || !c7639sQ.F()) {
                c7639sQ.X();
                i6 = i & 1;
                c2527Yh1 = C2527Yh1.b;
                if (i6 != 0 || c7639sQ.D()) {
                    if (i9 != 0) {
                        interfaceC0035Ai2 = null;
                    }
                    interfaceC3170bi2 = c2527Yh1;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    if (i4 != 0) {
                        z3 = true;
                    }
                } else {
                    c7639sQ.V();
                    interfaceC3170bi2 = interfaceC3170bi1;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                }
                c7639sQ.s();
                float f = 10;
                float f2 = 8;
                InterfaceC3170bi1 interfaceC3170bi1P = androidx.compose.foundation.layout.a.p(androidx.compose.ui.draw.a.a(androidx.compose.foundation.a.b(d.d(interfaceC3170bi2, 1.0f), C0247Cj0.b, AbstractC5416k63.a), C3461co0.W), f, f2, f, f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f2), C8289uq0.Y, c7639sQ, 54);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
                InterfaceC5228jQ.g.getClass();
                interfaceC0035Ai4 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai4);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(734986859);
                if (interfaceC0035Ai3 != null) {
                    d((C6986pz0) C0787Ho0.i.getValue(), AbstractC5952m63.i(R.string.toolsui_gz_reaction, c7639sQ), C0247Cj0.n, AbstractC0039Aj0.V0, AbstractC0039Aj0.J0, interfaceC0035Ai3, null, C0247Cj0.c, c7639sQ, ((i8 >> 3) & 458752) | 27648, 64);
                }
                c7639sQ.r(false);
                qw1B = RW1.b(AbstractC0039Aj0.W0 / 2);
                strI = AbstractC5952m63.i(R.string.toolsui_gz_message, c7639sQ);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                c7639sQ.b0(735003129);
                zG = c7639sQ.g(strI);
                objQ = c7639sQ.Q();
                Object obj = C6300nQ.a;
                if (zG || objQ == obj) {
                    objQ = new R8(strI, 14);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(layoutWeightElement, false, (InterfaceC0139Bi0) objQ);
                ZA2 za2B = ZA2.b(AbstractC0143Bj0.D, C0247Cj0.i, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                C0453Ei2 c0453Ei2 = new C0453Ei2(C0247Cj0.q);
                C9476zG0 c9476zG0 = new C9476zG0(0, null, 0, 4, 119);
                c7639sQ.b0(735012600);
                boolean z8 = (((458752 & i8) ^ 196608) <= 131072 && c7639sQ.h(z)) || (i8 & 196608) == 131072;
                if ((i8 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z8 | z4;
                objQ2 = c7639sQ.Q();
                if (z5 || objQ2 == obj) {
                    objQ2 = new C3277c70(1, interfaceC0035Ai0, z);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                int i10 = i8;
                boolean z9 = z3;
                InterfaceC3170bi1 interfaceC3170bi4 = interfaceC3170bi2;
                AbstractC7213qp.a(str, interfaceC0139Bi0, interfaceC3170bi1B, z9, false, za2B, c9476zG0, new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ2, 31), false, 4, 0, null, null, null, c0453Ei2, ZF2.m(-1211142617, c7639sQ, new C5067io0(qw1B, str, str2, 0)), c7639sQ, (i8 & 14) | 806879232 | (i8 & 112) | ((i8 >> 12) & 7168), 196608, 15632);
                C4264fo0 c4264fo0 = AbstractC4532go0.n;
                InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, AbstractC0039Aj0.Y0);
                if (z || !z9) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                Bb3.e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi1L, z6, false, null, AbstractC5952m63.i(R.string.toolsui_gz_send, c7639sQ), null, ZF2.m(970632855, c7639sQ, new C5334jo0(z, z9)), c7639sQ, ((i10 >> 9) & 14) | 100663728, 176);
                c7639sQ.r(true);
                z7 = z9;
                interfaceC3170bi3 = interfaceC3170bi4;
                interfaceC0035Ai5 = interfaceC0035Ai3;
            } else {
                c7639sQ.V();
                interfaceC3170bi3 = interfaceC3170bi1;
                z7 = z3;
                interfaceC0035Ai5 = interfaceC0035Ai2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C5602ko0(str, interfaceC0139Bi0, str2, interfaceC0035Ai0, interfaceC3170bi3, z, interfaceC0035Ai5, z7, i, i2);
            }
        }
        i8 |= 1572864;
        interfaceC0035Ai2 = interfaceC0035Ai1;
        i4 = i2 & 128;
        if (i4 != 0) {
            i8 |= 12582912;
            z3 = z2;
        } else {
            z3 = z2;
            if ((i & 29360128) == 0) {
                if (c7639sQ.h(z3)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i8 |= i5;
            }
        }
        if ((i8 & 23967451) == 4793490) {
            c7639sQ.X();
            i6 = i & 1;
            c2527Yh1 = C2527Yh1.b;
            if (i6 != 0) {
                if (i9 != 0) {
                    interfaceC0035Ai2 = null;
                }
                interfaceC3170bi2 = c2527Yh1;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                if (i4 != 0) {
                    z3 = true;
                }
            } else {
                if (i9 != 0) {
                    interfaceC0035Ai2 = null;
                }
                interfaceC3170bi2 = c2527Yh1;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                if (i4 != 0) {
                    z3 = true;
                }
            }
            c7639sQ.s();
            float f3 = 10;
            float f4 = 8;
            InterfaceC3170bi1 interfaceC3170bi1P2 = androidx.compose.foundation.layout.a.p(androidx.compose.ui.draw.a.a(androidx.compose.foundation.a.b(d.d(interfaceC3170bi2, 1.0f), C0247Cj0.b, AbstractC5416k63.a), C3461co0.W), f3, f4, f3, f3);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f4), C8289uq0.Y, c7639sQ, 54);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P2);
            InterfaceC5228jQ.g.getClass();
            interfaceC0035Ai4 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai4);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(734986859);
            if (interfaceC0035Ai3 != null) {
                d((C6986pz0) C0787Ho0.i.getValue(), AbstractC5952m63.i(R.string.toolsui_gz_reaction, c7639sQ), C0247Cj0.n, AbstractC0039Aj0.V0, AbstractC0039Aj0.J0, interfaceC0035Ai3, null, C0247Cj0.c, c7639sQ, ((i8 >> 3) & 458752) | 27648, 64);
            }
            c7639sQ.r(false);
            qw1B = RW1.b(AbstractC0039Aj0.W0 / 2);
            strI = AbstractC5952m63.i(R.string.toolsui_gz_message, c7639sQ);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            c7639sQ.b0(735003129);
            zG = c7639sQ.g(strI);
            objQ = c7639sQ.Q();
            Object obj2 = C6300nQ.a;
            if (zG) {
                objQ = new R8(strI, 14);
                c7639sQ.l0(objQ);
            } else {
                objQ = new R8(strI, 14);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B2 = AbstractC5673l42.b(layoutWeightElement2, false, (InterfaceC0139Bi0) objQ);
            ZA2 za2B2 = ZA2.b(AbstractC0143Bj0.D, C0247Cj0.i, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            C0453Ei2 c0453Ei3 = new C0453Ei2(C0247Cj0.q);
            C9476zG0 c9476zG1 = new C9476zG0(0, null, 0, 4, 119);
            c7639sQ.b0(735012600);
            if (((458752 & i8) ^ 196608) <= 131072) {
            }
            if ((i8 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z8 | z4;
            objQ2 = c7639sQ.Q();
            if (z5) {
                objQ2 = new C3277c70(1, interfaceC0035Ai0, z);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new C3277c70(1, interfaceC0035Ai0, z);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            int i11 = i8;
            boolean z10 = z3;
            InterfaceC3170bi1 interfaceC3170bi5 = interfaceC3170bi2;
            AbstractC7213qp.a(str, interfaceC0139Bi0, interfaceC3170bi1B2, z10, false, za2B2, c9476zG1, new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ2, 31), false, 4, 0, null, null, null, c0453Ei3, ZF2.m(-1211142617, c7639sQ, new C5067io0(qw1B, str, str2, 0)), c7639sQ, (i8 & 14) | 806879232 | (i8 & 112) | ((i8 >> 12) & 7168), 196608, 15632);
            C4264fo0 c4264fo1 = AbstractC4532go0.n;
            InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(c2527Yh1, AbstractC0039Aj0.Y0);
            if (z) {
                z6 = false;
            } else {
                z6 = false;
            }
            Bb3.e(interfaceC0035Ai0, c4264fo1, interfaceC3170bi1L2, z6, false, null, AbstractC5952m63.i(R.string.toolsui_gz_send, c7639sQ), null, ZF2.m(970632855, c7639sQ, new C5334jo0(z, z10)), c7639sQ, ((i11 >> 9) & 14) | 100663728, 176);
            c7639sQ.r(true);
            z7 = z10;
            interfaceC3170bi3 = interfaceC3170bi5;
            interfaceC0035Ai5 = interfaceC0035Ai3;
        } else {
            c7639sQ.X();
            i6 = i & 1;
            c2527Yh1 = C2527Yh1.b;
            if (i6 != 0) {
                if (i9 != 0) {
                    interfaceC0035Ai2 = null;
                }
                interfaceC3170bi2 = c2527Yh1;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                if (i4 != 0) {
                    z3 = true;
                }
            } else {
                if (i9 != 0) {
                    interfaceC0035Ai2 = null;
                }
                interfaceC3170bi2 = c2527Yh1;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                if (i4 != 0) {
                    z3 = true;
                }
            }
            c7639sQ.s();
            float f5 = 10;
            float f6 = 8;
            InterfaceC3170bi1 interfaceC3170bi1P3 = androidx.compose.foundation.layout.a.p(androidx.compose.ui.draw.a.a(androidx.compose.foundation.a.b(d.d(interfaceC3170bi2, 1.0f), C0247Cj0.b, AbstractC5416k63.a), C3461co0.W), f5, f6, f5, f5);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f6), C8289uq0.Y, c7639sQ, 54);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P3);
            InterfaceC5228jQ.g.getClass();
            interfaceC0035Ai4 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai4);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(734986859);
            if (interfaceC0035Ai3 != null) {
                d((C6986pz0) C0787Ho0.i.getValue(), AbstractC5952m63.i(R.string.toolsui_gz_reaction, c7639sQ), C0247Cj0.n, AbstractC0039Aj0.V0, AbstractC0039Aj0.J0, interfaceC0035Ai3, null, C0247Cj0.c, c7639sQ, ((i8 >> 3) & 458752) | 27648, 64);
            }
            c7639sQ.r(false);
            qw1B = RW1.b(AbstractC0039Aj0.W0 / 2);
            strI = AbstractC5952m63.i(R.string.toolsui_gz_message, c7639sQ);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            c7639sQ.b0(735003129);
            zG = c7639sQ.g(strI);
            objQ = c7639sQ.Q();
            Object obj3 = C6300nQ.a;
            if (zG) {
                objQ = new R8(strI, 14);
                c7639sQ.l0(objQ);
            } else {
                objQ = new R8(strI, 14);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B3 = AbstractC5673l42.b(layoutWeightElement3, false, (InterfaceC0139Bi0) objQ);
            ZA2 za2B3 = ZA2.b(AbstractC0143Bj0.D, C0247Cj0.i, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            C0453Ei2 c0453Ei4 = new C0453Ei2(C0247Cj0.q);
            C9476zG0 c9476zG2 = new C9476zG0(0, null, 0, 4, 119);
            c7639sQ.b0(735012600);
            if (((458752 & i8) ^ 196608) <= 131072) {
            }
            if ((i8 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z8 | z4;
            objQ2 = c7639sQ.Q();
            if (z5) {
                objQ2 = new C3277c70(1, interfaceC0035Ai0, z);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new C3277c70(1, interfaceC0035Ai0, z);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            int i12 = i8;
            boolean z11 = z3;
            InterfaceC3170bi1 interfaceC3170bi6 = interfaceC3170bi2;
            AbstractC7213qp.a(str, interfaceC0139Bi0, interfaceC3170bi1B3, z11, false, za2B3, c9476zG2, new C8940xG0(null, null, null, (InterfaceC0139Bi0) objQ2, 31), false, 4, 0, null, null, null, c0453Ei4, ZF2.m(-1211142617, c7639sQ, new C5067io0(qw1B, str, str2, 0)), c7639sQ, (i8 & 14) | 806879232 | (i8 & 112) | ((i8 >> 12) & 7168), 196608, 15632);
            C4264fo0 c4264fo2 = AbstractC4532go0.n;
            InterfaceC3170bi1 interfaceC3170bi1L3 = d.l(c2527Yh1, AbstractC0039Aj0.Y0);
            if (z) {
                z6 = false;
            } else {
                z6 = false;
            }
            Bb3.e(interfaceC0035Ai0, c4264fo2, interfaceC3170bi1L3, z6, false, null, AbstractC5952m63.i(R.string.toolsui_gz_send, c7639sQ), null, ZF2.m(970632855, c7639sQ, new C5334jo0(z, z11)), c7639sQ, ((i12 >> 9) & 14) | 100663728, 176);
            c7639sQ.r(true);
            z7 = z11;
            interfaceC3170bi3 = interfaceC3170bi6;
            interfaceC0035Ai5 = interfaceC0035Ai3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5602ko0(str, interfaceC0139Bi0, str2, interfaceC0035Ai0, interfaceC3170bi3, z, interfaceC0035Ai5, z7, i, i2);
        }
    }

    public static final void d(C6986pz0 c6986pz0, String str, long j, float f, float f2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, long j2, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        long j3;
        long j4;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1302454626);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.d(f) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= c7639sQ.d(f2) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 131072 : 65536;
        }
        int i4 = 1572864 | i3;
        int i5 = i2 & 128;
        if (i5 != 0) {
            i4 = 14155776 | i3;
            j3 = j2;
        } else {
            j3 = j2;
            if ((29360128 & i) == 0) {
                i4 |= c7639sQ.f(j3) ? 8388608 : 4194304;
            }
        }
        if ((23967451 & i4) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
            j4 = j3;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            if (i5 != 0) {
                j3 = C8427vM.g;
            }
            InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(androidx.compose.foundation.a.b(d.l(c2527Yh1, f), j3, RW1.a), false, null, new C6058mW1(0), interfaceC0035Ai0, 3);
            c7639sQ.b0(271828127);
            boolean z = (i4 & 112) == 32;
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new R8(str, 15);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i6 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, f2), j, c7639sQ, (i4 & 14) | 48 | ((i4 << 3) & 7168), 0);
            c7639sQ.r(true);
            j4 = j3;
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5870lo0(c6986pz0, str, j, f, f2, interfaceC0035Ai0, interfaceC3170bi2, j4, i, i2);
        }
    }

    public static final void e(String str, C5533kZ0 c5533kZ0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(239664230);
        if ((i & 14) == 0) {
            i2 = i | (c7639sQ.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c5533kZ0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 14;
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.e(androidx.compose.foundation.a.b(d.h(d.d(c2527Yh1, 1.0f), AbstractC0039Aj0.D0, 0.0f, 2), C0247Cj0.w, AbstractC5416k63.a), false, null, new C6058mW1(0), c5533kZ0, 3), f, 0.0f, 2);
            C1309Mp c1309Mp = C8289uq0.Y;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(8), c1309Mp, c7639sQ, 54);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            long j = C0247Cj0.m;
            Bb3.c(j, AbstractC0039Aj0.E0, AbstractC0039Aj0.F0, null, c7639sQ, 432);
            DA2.b(AbstractC5952m63.i(R.string.toolsui_gz_live, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.A, c7639sQ, 0, 1575936, 57338);
            ZA2 za2 = AbstractC0143Bj0.I;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2, c7639sQ, i3 & 14, 1575984, 55288);
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            DA2.b(AbstractC5952m63.i(R.string.toolsui_gz_bar_play, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.B, c7639sQ, 0, 1575936, 57338);
            AbstractC3760dw0.a((C6986pz0) C0787Ho0.g.getValue(), null, d.l(c2527Yh1, f), j, c7639sQ, 432, 0);
            c7639sQ.r(true);
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6138mo0(str, c5533kZ0, interfaceC3170bi2, i, 0);
        }
    }

    public static final void f(List list, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(2061512749);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f = AbstractC0039Aj0.U0;
        float fMax = f <= 0.0f ? 0.0f : Math.max(f, Math.min(AbstractC0039Aj0.e, f) + AbstractC0039Aj0.f);
        float f2 = 12;
        Zg3.b(androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 0.0f, 0.0f, ((K10) AbstractC9316yf3.d(new K10(8 - fMax), new K10(0))).O, 7), null, androidx.compose.foundation.layout.a.d(f2, 0.0f, f2, fMax, 2), false, AbstractC8255ui.g(6), null, null, false, new C6942po0(list, interfaceC0139Bi0, 0), c7639sQ, 24576, 234);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1(list, interfaceC0139Bi0, c2527Yh1, i, 21);
        }
    }

    public static final void g(int i, int i2, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1, String str) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(1130756304);
        if ((i & 14) == 0) {
            i3 = i | (c7639sQ.g(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi3 = i4 != 0 ? c2527Yh1 : interfaceC3170bi1;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(interfaceC3170bi3, 1.0f);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(str, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.b(c2527Yh1, C0247Cj0.c, RW1.b(AbstractC0039Aj0.a1)), 10, 4), C0247Cj0.j, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC0143Bj0.T, c7639sQ, i3 & 14, 1572864, 65016);
            c7639sQ.r(true);
            interfaceC3170bi2 = interfaceC3170bi3;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7210qo0(str, interfaceC3170bi2, i, i2, 0);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static VB2 h(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return VB2.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return VB2.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return VB2.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return VB2.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return VB2.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public static Bitmap i(int i, Context context, String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i2 = 1;
            options.inJustDecodeBounds = true;
            InputStream inputStreamJ = j(context, str);
            if (inputStreamJ != null) {
                try {
                    BitmapFactory.decodeStream(inputStreamJ, null, options);
                    AbstractC8254uh3.a(inputStreamJ, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(inputStreamJ, th);
                        throw th2;
                    }
                }
            }
            if (options.outWidth > 0 && options.outHeight > 0) {
                while (true) {
                    int i3 = i2 * 2;
                    if (Math.max(options.outWidth, options.outHeight) / i3 < i) {
                        break;
                    }
                    i2 = i3;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i2;
                InputStream inputStreamJ2 = j(context, str);
                if (inputStreamJ2 == null) {
                    return null;
                }
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamJ2, null, options2);
                    AbstractC8254uh3.a(inputStreamJ2, null);
                    return bitmapDecodeStream;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC8254uh3.a(inputStreamJ2, th3);
                        throw th4;
                    }
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static InputStream j(Context context, String str) {
        if (AbstractC8011tn2.u(str, "content://", false)) {
            return context.getContentResolver().openInputStream(Uri.parse(str));
        }
        File file = new File(str);
        if (!file.isFile()) {
            file = null;
        }
        if (file != null) {
            return new FileInputStream(file);
        }
        return null;
    }
}
