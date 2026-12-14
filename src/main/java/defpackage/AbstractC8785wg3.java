package defpackage;

import androidx.compose.animation.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: wg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8785wg3 {
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0 A[LOOP:0: B:67:0x00b0->B:72:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0135  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void a(String str, int i, int i2, boolean z, String str2, boolean z2, C7639sQ c7639sQ, int i3, int i4) {
        int i5;
        String str3;
        int i6;
        boolean z3;
        int i7;
        String str4;
        boolean z4;
        int iCharCount;
        String upperCase;
        boolean z5;
        String str5;
        int iCodePointAt;
        BO1 bo1V;
        c7639sQ.d0(638357395);
        if ((i3 & 14) == 0) {
            i5 = (c7639sQ.g(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 112) == 0) {
            i5 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i5 |= c7639sQ.e(i2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 7168) == 0) {
            i5 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        int i8 = i4 & 16;
        if (i8 == 0) {
            if ((57344 & i3) == 0) {
                str3 = str2;
                i5 |= c7639sQ.g(str3) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((458752 & i3) == 0) {
                    z3 = z2;
                    if (c7639sQ.h(z3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i5 |= i7;
                }
                if ((374491 & i5) == 74898 || !c7639sQ.F()) {
                    if (i8 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    iCharCount = 0;
                    while (true) {
                        if (iCharCount >= str.length()) {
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
                    List list = C0247Cj0.H;
                    int size = list.size();
                    AbstractC7956tb3.j(upperCase, str, ((C8427vM) list.get(size > 0 ? Math.floorMod(str.hashCode(), size) : 0)).a, z, null, ZF2.m(-1337527803, c7639sQ, new C5168jB(str4, i, z4)), ZF2.m(882622366, c7639sQ, new C5436kB(i2, i, 0)), c7639sQ, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
                    z5 = z4;
                    str5 = str4;
                } else {
                    c7639sQ.V();
                    str5 = str3;
                    z5 = z3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5704lB(z, i, i2, i3, i4, z5, str, str5);
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((374491 & i5) == 74898) {
                if (i8 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                iCharCount = 0;
                while (true) {
                    if (iCharCount >= str.length()) {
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
                List list2 = C0247Cj0.H;
                int size2 = list2.size();
                AbstractC7956tb3.j(upperCase, str, ((C8427vM) list2.get(size2 > 0 ? Math.floorMod(str.hashCode(), size2) : 0)).a, z, null, ZF2.m(-1337527803, c7639sQ, new C5168jB(str4, i, z4)), ZF2.m(882622366, c7639sQ, new C5436kB(i2, i, 0)), c7639sQ, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
                z5 = z4;
                str5 = str4;
            } else {
                if (i8 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                iCharCount = 0;
                while (true) {
                    if (iCharCount >= str.length()) {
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
                List list3 = C0247Cj0.H;
                int size3 = list3.size();
                AbstractC7956tb3.j(upperCase, str, ((C8427vM) list3.get(size3 > 0 ? Math.floorMod(str.hashCode(), size3) : 0)).a, z, null, ZF2.m(-1337527803, c7639sQ, new C5168jB(str4, i, z4)), ZF2.m(882622366, c7639sQ, new C5436kB(i2, i, 0)), c7639sQ, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
                z5 = z4;
                str5 = str4;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C5704lB(z, i, i2, i3, i4, z5, str, str5);
            }
        }
        i5 |= 24576;
        str3 = str2;
        i6 = i4 & 32;
        if (i6 != 0) {
            if ((458752 & i3) == 0) {
                z3 = z2;
                if (c7639sQ.h(z3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            if ((374491 & i5) == 74898) {
                if (i8 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                iCharCount = 0;
                while (true) {
                    if (iCharCount >= str.length()) {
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
                List list4 = C0247Cj0.H;
                int size4 = list4.size();
                AbstractC7956tb3.j(upperCase, str, ((C8427vM) list4.get(size4 > 0 ? Math.floorMod(str.hashCode(), size4) : 0)).a, z, null, ZF2.m(-1337527803, c7639sQ, new C5168jB(str4, i, z4)), ZF2.m(882622366, c7639sQ, new C5436kB(i2, i, 0)), c7639sQ, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
                z5 = z4;
                str5 = str4;
            } else {
                if (i8 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                iCharCount = 0;
                while (true) {
                    if (iCharCount >= str.length()) {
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
                List list5 = C0247Cj0.H;
                int size5 = list5.size();
                AbstractC7956tb3.j(upperCase, str, ((C8427vM) list5.get(size5 > 0 ? Math.floorMod(str.hashCode(), size5) : 0)).a, z, null, ZF2.m(-1337527803, c7639sQ, new C5168jB(str4, i, z4)), ZF2.m(882622366, c7639sQ, new C5436kB(i2, i, 0)), c7639sQ, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
                z5 = z4;
                str5 = str4;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C5704lB(z, i, i2, i3, i4, z5, str, str5);
            }
        }
        i5 |= 196608;
        z3 = z2;
        if ((374491 & i5) == 74898) {
            if (i8 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i6 != 0) {
                z4 = false;
            } else {
                z4 = z3;
            }
            iCharCount = 0;
            while (true) {
                if (iCharCount >= str.length()) {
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
            List list6 = C0247Cj0.H;
            int size6 = list6.size();
            AbstractC7956tb3.j(upperCase, str, ((C8427vM) list6.get(size6 > 0 ? Math.floorMod(str.hashCode(), size6) : 0)).a, z, null, ZF2.m(-1337527803, c7639sQ, new C5168jB(str4, i, z4)), ZF2.m(882622366, c7639sQ, new C5436kB(i2, i, 0)), c7639sQ, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
            z5 = z4;
            str5 = str4;
        } else {
            if (i8 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i6 != 0) {
                z4 = false;
            } else {
                z4 = z3;
            }
            iCharCount = 0;
            while (true) {
                if (iCharCount >= str.length()) {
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
            List list7 = C0247Cj0.H;
            int size7 = list7.size();
            AbstractC7956tb3.j(upperCase, str, ((C8427vM) list7.get(size7 > 0 ? Math.floorMod(str.hashCode(), size7) : 0)).a, z, null, ZF2.m(-1337527803, c7639sQ, new C5168jB(str4, i, z4)), ZF2.m(882622366, c7639sQ, new C5436kB(i2, i, 0)), c7639sQ, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
            z5 = z4;
            str5 = str4;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5704lB(z, i, i2, i3, i4, z5, str, str5);
        }
    }

    public static final void b(C7147qa2 c7147qa2, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-2016958008);
        c7639sQ.b0(-1671088126);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h(Long.valueOf(c7147qa2 != null ? c7147qa2.a : -1L), h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(-1671086176, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(null, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        c7639sQ.r(false);
        String strI = AbstractC5952m63.i(R.string.toolsui_carrom_flash_pocket, c7639sQ);
        String strI2 = AbstractC5952m63.i(R.string.toolsui_carrom_flash_foul, c7639sQ);
        String strI3 = AbstractC5952m63.i(R.string.toolsui_carrom_flash_queen, c7639sQ);
        String strI4 = AbstractC5952m63.i(R.string.toolsui_carrom_flash_cover, c7639sQ);
        A03.e(c7639sQ, new C5972mB(c7147qa2, strI2, strI4, strI3, strI, interfaceC6123mk1, interfaceC6123mk2, null), c7147qa2 != null ? Long.valueOf(c7147qa2.a) : null);
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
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
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        a.c(((String) interfaceC6123mk2.getValue()) != null, null, AbstractC3545d70.a(null, 3).a(AbstractC3545d70.c(null, 0.6f, 5)), AbstractC3545d70.b(null, 3), null, ZF2.m(-295107158, c7639sQ, new C6240nB(strI2, interfaceC6123mk2, 0)), c7639sQ, 200064, 18);
        c7639sQ.r(true);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(c7147qa2, interfaceC3170bi1, i, 9);
        }
    }

    public static final String c(C8387vC c8387vC, int i, String str, C7639sQ c7639sQ) {
        String strJ;
        int i2;
        int i3;
        c7639sQ.b0(-1311664240);
        if (c8387vC.c[18]) {
            i2 = -1545917647;
            i3 = R.string.toolsui_carrom_queen_board;
        } else {
            int i4 = c8387vC.d;
            boolean z = c8387vC.e;
            if (!z || i4 != i) {
                if (z) {
                    c7639sQ.b0(-1545912136);
                    strJ = AbstractC5952m63.j(R.string.toolsui_carrom_queen_theirs, new Object[]{str}, c7639sQ);
                    c7639sQ.r(false);
                } else if (i4 == i) {
                    i2 = -1545909324;
                    i3 = R.string.toolsui_carrom_queen_cover_me;
                } else {
                    c7639sQ.b0(-1545907172);
                    strJ = AbstractC5952m63.j(R.string.toolsui_carrom_queen_cover_them, new Object[]{str}, c7639sQ);
                    c7639sQ.r(false);
                }
                c7639sQ.r(false);
                return strJ;
            }
            i2 = -1545914480;
            i3 = R.string.toolsui_carrom_queen_mine;
        }
        strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, false);
        c7639sQ.r(false);
        return strJ;
    }

    public static final Object d(C6825pN0 c6825pN0, EnumC3344cN0 enumC3344cN0, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        Object objH;
        if (enumC3344cN0 == EnumC3344cN0.P) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        }
        EnumC3344cN0 enumC3344cN1 = c6825pN0.d;
        EnumC3344cN0 enumC3344cN2 = EnumC3344cN0.O;
        UG2 ug2 = UG2.a;
        return (enumC3344cN1 != enumC3344cN2 && (objH = AbstractC8746wY2.h(new C3904eT1(c6825pN0, enumC3344cN0, interfaceC0555Fi0, null), interfaceC4174fU)) == XU.O) ? objH : ug2;
    }

    public static final String e(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }
}
