package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: fY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4191fY0 {
    public static final EQ a = AbstractC4242fi3.d(C4643hD0.o0);

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:71:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x016a  */
    /* JADX WARN: Code duplicated, block: B:73:0x016d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public static final void a(C5261jY0 c5261jY0, FW1 fw1, String str, String str2, KZ0 kz0, C7639sQ c7639sQ, int i) {
        FW1 fw2;
        boolean z;
        String str3;
        C4804hp0 c4804hp0;
        String str4;
        boolean z2;
        int i2;
        int i3;
        String strJ;
        c7639sQ.d0(-249113558);
        if (fw1 == null) {
            fw2 = null;
        } else if (AbstractC2894ag3.b(fw1.a, c5261jY0.b)) {
            fw2 = fw1;
        } else {
            fw2 = null;
        }
        String str5 = c5261jY0.b;
        c7639sQ.b0(1188295563);
        boolean zG = c7639sQ.g(str5);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = T03.h(null, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        c7639sQ.r(false);
        KX0 kx0 = new KX0(2, null);
        String str6 = c5261jY0.b;
        A03.e(c7639sQ, kx0, str6);
        A03.f(str6, Boolean.valueOf(fw2 != null), new LX0(fw2, kz0, interfaceC6123mk1, null), c7639sQ);
        C8201uW1 c8201uW1G = fw2 != null ? fw2.g(str2) : null;
        if (fw2 != null) {
            String str7 = fw2.e;
            if (str7.length() <= 0 || !AbstractC2894ag3.b(fw2.j(str2), str7)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        List listH = fw2 != null ? fw2.h(str2) : null;
        if (listH == null) {
            listH = Q50.O;
        }
        boolean z3 = listH.size() > 1;
        String str8 = c5261jY0.a;
        String strH = AbstractC6622oc3.h(str8, c7639sQ);
        c7639sQ.b0(1188323891);
        String strI = AbstractC8011tn2.o(str) ? AbstractC5952m63.i(R.string.toolsui_pmatch_you, c7639sQ) : str;
        c7639sQ.r(false);
        C4804hp0 c4804hp1 = new C4804hp0(strI, AbstractC8011tn2.o(str2) ? null : str2, C0247Cj0.u, (fw2 == null || (strJ = fw2.j(str2)) == null) ? null : f(str8, strJ), g(str8, fw2 != null ? fw2.j(str2) : null, z, c7639sQ));
        if (z3) {
            c7639sQ.b0(1188334457);
            String strQ = AbstractC6552oM.Q(listH, " · ", null, null, C3640dU0.l0, 30);
            String str9 = ((C8201uW1) AbstractC6552oM.I(listH)).a;
            List list = C0247Cj0.H;
            int size = list.size();
            c4804hp0 = new C4804hp0(strQ, null, ((C8427vM) list.get(size <= 0 ? 0 : Math.floorMod(str9.hashCode(), size))).a, null, AbstractC5952m63.j(R.string.toolsui_plobby_live_group, new Object[]{AbstractC6622oc3.h(str8, c7639sQ), String.valueOf(listH.size() + 1)}, c7639sQ));
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(1188345783);
            if (c8201uW1G != null && (str3 = c8201uW1G.b) != null) {
                if (AbstractC8011tn2.o(str3)) {
                    str3 = null;
                }
                if (str3 == null) {
                    if (c8201uW1G != null) {
                        str3 = c8201uW1G.a;
                    } else {
                        str3 = "?";
                    }
                }
            } else if (c8201uW1G != null) {
                str3 = c8201uW1G.a;
            } else {
                str3 = "?";
            }
            String str10 = str3;
            String str11 = c8201uW1G != null ? c8201uW1G.a : null;
            String str12 = c8201uW1G != null ? c8201uW1G.a : null;
            if (str12 == null) {
                str12 = "";
            }
            List list2 = C0247Cj0.H;
            int size2 = list2.size();
            C4804hp0 c4804hp2 = new C4804hp0(str10, str11, ((C8427vM) list2.get(size2 <= 0 ? 0 : Math.floorMod(str12.hashCode(), size2))).a, (c8201uW1G == null || (str4 = c8201uW1G.c) == null) ? null : f(str8, str4), g(str8, c8201uW1G != null ? c8201uW1G.c : null, false, c7639sQ));
            c7639sQ.r(false);
            c4804hp0 = c4804hp2;
        }
        Integer num = (Integer) interfaceC6123mk1.getValue();
        String string = num != null ? num.toString() : null;
        if (fw2 != null) {
            i2 = 1188357899;
            i3 = R.string.toolsui_gz_vs_starting;
            z2 = false;
        } else {
            z2 = false;
            i2 = 1188359595;
            i3 = R.string.toolsui_pmatch_opening;
        }
        String strC = PU1.c(c7639sQ, i2, i3, c7639sQ, z2);
        c7639sQ.b0(1188361733);
        String strI2 = fw2 == null ? AbstractC5952m63.i(R.string.toolsui_pmatch_play_now, c7639sQ) : null;
        c7639sQ.r(z2);
        Db3.a(strH, c4804hp1, c4804hp0, string, null, strC, strI2, fw2 == null ? kz0 : null, c7639sQ, 0);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(c5261jY0, fw1, str, str2, kz0, i, 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0254  */
    /* JADX WARN: Code duplicated, block: B:128:0x0352  */
    /* JADX WARN: Code duplicated, block: B:161:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:164:0x03be A[LOOP:0: B:159:0x039a->B:164:0x03be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:168:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:171:0x042a  */
    /* JADX WARN: Code duplicated, block: B:172:0x042d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0447  */
    /* JADX WARN: Code duplicated, block: B:176:0x044d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0450  */
    /* JADX WARN: Code duplicated, block: B:179:0x0457  */
    /* JADX WARN: Code duplicated, block: B:182:0x0474  */
    /* JADX WARN: Code duplicated, block: B:185:0x047f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0482  */
    /* JADX WARN: Code duplicated, block: B:188:0x0486  */
    /* JADX WARN: Code duplicated, block: B:189:0x0489  */
    /* JADX WARN: Code duplicated, block: B:193:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:194:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:196:0x04da  */
    /* JADX WARN: Code duplicated, block: B:202:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:232:0x062c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0647 A[LOOP:1: B:230:0x0626->B:235:0x0647, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x0666  */
    /* JADX WARN: Code duplicated, block: B:240:0x0669  */
    /* JADX WARN: Code duplicated, block: B:243:0x0672  */
    /* JADX WARN: Code duplicated, block: B:244:0x0675  */
    /* JADX WARN: Code duplicated, block: B:251:0x03ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x064d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0636 A[SYNTHETIC] */
    public static final void b(String str, KZ0 kz0, VZ0 vz0, TZ0 tz0, C7639sQ c7639sQ, int i) {
        int i2;
        int iCharCount;
        String upperCase;
        C6806pI1 c6806pI1;
        Integer num;
        String strJ;
        int iCodePointAt;
        int i3;
        int i4;
        String strC;
        C7639sQ c7639sQ2;
        Integer num2;
        int i5;
        String upperCase2;
        Integer numValueOf;
        int iCharCount2;
        String strC2;
        String strJ2;
        boolean z;
        String string;
        String string2;
        long jLongValue;
        boolean z2;
        boolean z3;
        String strI;
        String str2;
        int iCodePointAt2;
        Map map;
        c7639sQ.d0(1136254613);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(kz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(vz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(tz0) ? 2048 : 1024;
        }
        int i6 = i2;
        if ((i6 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5730lH1 c5730lH1O = AbstractC6622oc3.o(c7639sQ);
            H53.S.a(6, c7639sQ);
            AbstractC6622oc3.b(c5730lH1O, c7639sQ, 8);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1O.c, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1O.o, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(c5730lH1O.i, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(c5730lH1O.e, c7639sQ);
            c7639sQ.b0(1493397652);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(1493399327, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            c7639sQ.r(false);
            boolean zContains = LH1.b.contains(str);
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            List listI = (str.equals("ludo") || str.equals("snakes")) ? AbstractC6820pM.i(2, 4) : Collections.singletonList(2);
            c7639sQ.b0(1493409394);
            boolean z4 = true;
            boolean z5 = (i6 & 14) == 4;
            Object objQ3 = c7639sQ.Q();
            if (z5 || objQ3 == c6536oI) {
                objQ3 = R03.d(2);
                c7639sQ.l0(objQ3);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objQ3;
            c7639sQ.r(false);
            A03.e(c7639sQ, new OX0(c5730lH1O, zContains, str, context, c8322uy1, interfaceC6123mk1, null), str);
            A03.e(c7639sQ, new PX0(c5730lH1O, interfaceC6123mk2, null), str);
            A03.a(str, new RX0(c5730lH1O, 0), c7639sQ);
            AbstractC6065mY0 abstractC6065mY0 = (AbstractC6065mY0) interfaceC6123mk1F2.getValue();
            c7639sQ.b0(1493466713);
            if (abstractC6065mY0 instanceof C5261jY0) {
                C5261jY0 c5261jY0 = (C5261jY0) abstractC6065mY0;
                FW1 fw1 = (FW1) interfaceC6123mk1F3.getValue();
                XI1 xi1 = ((C5998mH1) interfaceC6123mk1F4.getValue()).a;
                String str3 = xi1 != null ? xi1.b : null;
                if (str3 == null) {
                    str3 = "";
                }
                XI1 xi2 = ((C5998mH1) interfaceC6123mk1F4.getValue()).a;
                String str4 = xi2 != null ? xi2.a : null;
                a(c5261jY0, fw1, str3, str4 == null ? "" : str4, kz0, c7639sQ, ((i6 << 9) & 57344) | 64);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new NX0(str, kz0, vz0, tz0, i, 1);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            XI1 xi3 = ((C5998mH1) interfaceC6123mk1F4.getValue()).a;
            String str5 = xi3 != null ? xi3.b : null;
            String str6 = str5 == null ? "" : str5;
            String strJ3 = AbstractC5952m63.j(R.string.toolsui_gz_mm_title, new Object[]{AbstractC6622oc3.h(str, c7639sQ), c8322uy1.h() > 2 ? AbstractC6494o8.j("2-", c8322uy1.h()) : "2"}, c7639sQ);
            C3639dU c3639dU = (C3639dU) wu;
            String str7 = str6;
            JN jnM = ZF2.m(-438617105, c7639sQ, new VX0(listI, interfaceC6123mk1F, c5730lH1O, c8322uy1, c3639dU, context, str, interfaceC6123mk1));
            FW1 fw2 = (FW1) interfaceC6123mk1F3.getValue();
            if (fw2 == null) {
                fw2 = null;
            } else {
                XI1 xi4 = ((C5998mH1) interfaceC6123mk1F4.getValue()).a;
                String str8 = xi4 != null ? xi4.a : null;
                if (str8 == null) {
                    str8 = "";
                }
                if (!fw2.f(str8)) {
                    fw2 = null;
                }
            }
            String strI2 = AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ);
            String strI3 = AbstractC5952m63.i(R.string.toolsui_pmatch_retry, c7639sQ);
            String strI4 = AbstractC5952m63.i(R.string.toolsui_pmatch_with_maya, c7639sQ);
            if (!zContains) {
                c7639sQ.b0(1493525675);
                c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, AbstractC5952m63.i(R.string.toolsui_pmatch_fail_game, c7639sQ), null, false, false, false, c7639sQ, 16);
                c7639sQ2 = c7639sQ;
                c7639sQ2.r(false);
            } else if (fw2 != null) {
                c7639sQ.b0(1493532413);
                c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, AbstractC5952m63.i(R.string.toolsui_pmatch_fail_in_room, c7639sQ), null, false, false, true, c7639sQ, 0);
                c7639sQ2 = c7639sQ;
                c7639sQ2.r(false);
            } else if (abstractC6065mY0 instanceof C5529kY0) {
                C5529kY0 c5529kY0 = (C5529kY0) abstractC6065mY0;
                if (AbstractC2894ag3.b(c5529kY0.a, str)) {
                    c7639sQ.b0(-944920869);
                    Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
                    long j = c5529kY0.b;
                    InterfaceC6123mk1 interfaceC6123mk1L = T03.l(lValueOf, Long.valueOf(j), new YX0(2, null), c7639sQ, 512);
                    long jC = AbstractC9316yf3.c((((Number) interfaceC6123mk1L.getValue()).longValue() - j) / 1000, 0L);
                    Integer num3 = c5529kY0.d;
                    if (num3 == null) {
                        C6806pI1 c6806pI2 = (C6806pI1) interfaceC6123mk2.getValue();
                        num3 = c6806pI2 != null ? c6806pI2.a : null;
                    }
                    String str9 = c5529kY0.a;
                    Integer num4 = c5529kY0.c;
                    if (num4 == null) {
                        if (c5529kY0.f > 2) {
                            C6806pI1 c6806pI3 = (C6806pI1) interfaceC6123mk2.getValue();
                            if (c6806pI3 != null) {
                                map = c6806pI3.d;
                            } else {
                                map = null;
                            }
                        } else {
                            C6806pI1 c6806pI4 = (C6806pI1) interfaceC6123mk2.getValue();
                            if (c6806pI4 != null) {
                                map = c6806pI4.c;
                            } else {
                                map = null;
                            }
                        }
                        num2 = map != null ? (Integer) map.get(str9) : null;
                    } else {
                        num2 = num4;
                    }
                    boolean z6 = abstractC6065mY0 instanceof C5529kY0;
                    C5529kY0 c5529kY1 = z6 ? c5529kY0 : null;
                    if (c5529kY1 != null && (i5 = c5529kY1.f) > 2) {
                        Integer num5 = c5529kY1.c;
                        upperCase2 = "?";
                        if (num5 != null) {
                            if (num5.intValue() < 2) {
                                num5 = null;
                            }
                            if (num5 != null) {
                                int iIntValue = num5.intValue();
                                if (iIntValue <= i5) {
                                    i5 = iIntValue;
                                }
                                numValueOf = Integer.valueOf(i5);
                            }
                        }
                        iCharCount2 = 0;
                        while (iCharCount2 < str7.length()) {
                            str2 = str7;
                            iCodePointAt2 = str2.codePointAt(iCharCount2);
                            if (Character.isLetterOrDigit(iCodePointAt2)) {
                                upperCase2 = new String(Character.toChars(iCodePointAt2)).toUpperCase(Locale.ROOT);
                                break;
                            } else {
                                iCharCount2 += Character.charCount(iCodePointAt2);
                                str7 = str2;
                            }
                        }
                        if (numValueOf != null) {
                            c7639sQ.b0(1493566810);
                            strC2 = AbstractC5952m63.j(R.string.toolsui_plobby_mm_gathered, new Object[]{numValueOf.toString()}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            strC2 = PU1.c(c7639sQ, 1493569794, R.string.toolsui_gz_mm_searching, c7639sQ, false);
                        }
                        String str10 = strC2;
                        long jMax = Math.max(jC, 0L);
                        long j2 = 60;
                        String str11 = (jMax / j2) + ":" + AbstractC5868ln2.U(String.valueOf(jMax % j2), 2, '0');
                        SX0 sx0 = new SX0(c5730lH1O, tz0, 0);
                        c7639sQ.b0(1493575123);
                        if (num3 == null) {
                            z = false;
                            strJ2 = null;
                        } else {
                            strJ2 = AbstractC5952m63.j(R.string.toolsui_gz_online, new Object[]{String.valueOf(num3.intValue())}, c7639sQ);
                            z = false;
                        }
                        c7639sQ.r(z);
                        if (num3 != null) {
                            string = num3.toString();
                        } else {
                            string = null;
                        }
                        if (num2 != null) {
                            string2 = num2.toString();
                        } else {
                            string2 = null;
                        }
                        String strJ4 = AbstractC5952m63.j(R.string.toolsui_gz_mm_searching_stat, new Object[]{AbstractC6622oc3.h(str9, c7639sQ)}, c7639sQ);
                        jLongValue = ((Number) interfaceC6123mk1L.getValue()).longValue();
                        if (z6) {
                            if (abstractC6065mY0 instanceof C5797lY0) {
                                z2 = true;
                            } else {
                                z2 = abstractC6065mY0 instanceof C4459gY0;
                            }
                            if (!z2) {
                                z4 = false;
                            }
                        } else if (jLongValue - c5529kY0.b < 45000) {
                            z4 = false;
                        }
                        TX0 tx0 = new TX0(c5730lH1O, vz0, str, 0);
                        c7639sQ.b0(1493591608);
                        if (c5529kY0.e) {
                            strI = AbstractC5952m63.i(R.string.toolsui_pmatch_paused, c7639sQ);
                            z3 = false;
                        } else {
                            z3 = false;
                            strI = null;
                        }
                        c7639sQ.r(z3);
                        AbstractC1618Po0.e(strJ3, upperCase2, str10, str11, sx0, null, strJ2, string, string2, strJ4, z4, tx0, strI, jnM, c7639sQ, 0, 3072, 32);
                        c7639sQ2 = c7639sQ;
                        c7639sQ2.r(false);
                    } else {
                        upperCase2 = "?";
                    }
                    numValueOf = null;
                    iCharCount2 = 0;
                    while (iCharCount2 < str7.length()) {
                        str2 = str7;
                        iCodePointAt2 = str2.codePointAt(iCharCount2);
                        if (Character.isLetterOrDigit(iCodePointAt2)) {
                            upperCase2 = new String(Character.toChars(iCodePointAt2)).toUpperCase(Locale.ROOT);
                            break;
                        } else {
                            iCharCount2 += Character.charCount(iCodePointAt2);
                            str7 = str2;
                        }
                    }
                    if (numValueOf != null) {
                        c7639sQ.b0(1493566810);
                        strC2 = AbstractC5952m63.j(R.string.toolsui_plobby_mm_gathered, new Object[]{numValueOf.toString()}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        strC2 = PU1.c(c7639sQ, 1493569794, R.string.toolsui_gz_mm_searching, c7639sQ, false);
                    }
                    String str12 = strC2;
                    long jMax2 = Math.max(jC, 0L);
                    long j3 = 60;
                    String str13 = (jMax2 / j3) + ":" + AbstractC5868ln2.U(String.valueOf(jMax2 % j3), 2, '0');
                    SX0 sx1 = new SX0(c5730lH1O, tz0, 0);
                    c7639sQ.b0(1493575123);
                    if (num3 == null) {
                        z = false;
                        strJ2 = null;
                    } else {
                        strJ2 = AbstractC5952m63.j(R.string.toolsui_gz_online, new Object[]{String.valueOf(num3.intValue())}, c7639sQ);
                        z = false;
                    }
                    c7639sQ.r(z);
                    if (num3 != null) {
                        string = num3.toString();
                    } else {
                        string = null;
                    }
                    if (num2 != null) {
                        string2 = num2.toString();
                    } else {
                        string2 = null;
                    }
                    String strJ5 = AbstractC5952m63.j(R.string.toolsui_gz_mm_searching_stat, new Object[]{AbstractC6622oc3.h(str9, c7639sQ)}, c7639sQ);
                    jLongValue = ((Number) interfaceC6123mk1L.getValue()).longValue();
                    if (z6) {
                        if (abstractC6065mY0 instanceof C5797lY0) {
                            z2 = true;
                        } else {
                            z2 = abstractC6065mY0 instanceof C4459gY0;
                        }
                        if (!z2) {
                            z4 = false;
                        }
                    } else if (jLongValue - c5529kY0.b < 45000) {
                        z4 = false;
                    }
                    TX0 tx1 = new TX0(c5730lH1O, vz0, str, 0);
                    c7639sQ.b0(1493591608);
                    if (c5529kY0.e) {
                        strI = AbstractC5952m63.i(R.string.toolsui_pmatch_paused, c7639sQ);
                        z3 = false;
                    } else {
                        z3 = false;
                        strI = null;
                    }
                    c7639sQ.r(z3);
                    AbstractC1618Po0.e(strJ3, upperCase2, str12, str13, sx1, null, strJ2, string, string2, strJ5, z4, tx1, strI, jnM, c7639sQ, 0, 3072, 32);
                    c7639sQ2 = c7639sQ;
                    c7639sQ2.r(false);
                } else if (!(abstractC6065mY0 instanceof C4995iY0) || ((abstractC6065mY0 instanceof C4727hY0) && !((Boolean) interfaceC6123mk1.getValue()).booleanValue())) {
                    c7639sQ.b0(1493598203);
                    iCharCount = 0;
                    while (true) {
                        if (iCharCount >= str7.length()) {
                            upperCase = "?";
                            break;
                        }
                        iCodePointAt = str7.codePointAt(iCharCount);
                        if (Character.isLetterOrDigit(iCodePointAt)) {
                            upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                            break;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_pmatch_joining, c7639sQ);
                    SX0 sx2 = new SX0(c5730lH1O, tz0, 1);
                    c6806pI1 = (C6806pI1) interfaceC6123mk2.getValue();
                    if (c6806pI1 != null) {
                        num = c6806pI1.a;
                    } else {
                        num = null;
                    }
                    c7639sQ.b0(1493606195);
                    if (num == null) {
                        strJ = null;
                    } else {
                        strJ = AbstractC5952m63.j(R.string.toolsui_gz_online, new Object[]{String.valueOf(num.intValue())}, c7639sQ);
                    }
                    c7639sQ.r(false);
                    AbstractC1618Po0.e(strJ3, upperCase, strI5, null, sx2, null, strJ, null, null, null, false, null, null, jnM, c7639sQ, 3072, 3072, 8096);
                    c7639sQ.r(false);
                } else if (abstractC6065mY0 instanceof C5797lY0) {
                    c7639sQ.b0(1493610745);
                    c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, AbstractC5952m63.i(R.string.toolsui_pmatch_timeout, c7639sQ), AbstractC5952m63.i(R.string.toolsui_pmatch_timeout_sub, c7639sQ), true, true, false, c7639sQ, 16);
                    c7639sQ2 = c7639sQ;
                    c7639sQ2.r(false);
                } else if (abstractC6065mY0 instanceof C4459gY0) {
                    c7639sQ.b0(1493617091);
                    C4459gY0 c4459gY0 = (C4459gY0) abstractC6065mY0;
                    c7639sQ.b0(1029475801);
                    switch (AbstractC0094Ax.C(c4459gY0.b)) {
                        case 0:
                            i3 = -2005797470;
                            i4 = R.string.toolsui_pmatch_fail_unsupported;
                            strC = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                            String str14 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str14, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        case 1:
                            strC = PU1.c(c7639sQ, -2005794949, R.string.toolsui_pmatch_fail_game, c7639sQ, false);
                            String str15 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str15, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        case 2:
                            strC = PU1.c(c7639sQ, -2005792546, R.string.toolsui_pmatch_fail_in_room, c7639sQ, false);
                            String str16 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str16, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        case 3:
                            i3 = -2005790053;
                            i4 = R.string.toolsui_play_err_offline;
                            strC = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                            String str17 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str17, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        case 4:
                            i3 = -2005787584;
                            i4 = R.string.toolsui_pmatch_fail_no_answer;
                            strC = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                            String str18 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str18, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        case 5:
                            i3 = -2005785026;
                            i4 = R.string.toolsui_pmatch_fail_dropped;
                            strC = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                            String str19 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str19, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        case 6:
                            i3 = -2005782376;
                            i4 = R.string.toolsui_play_err_rate;
                            strC = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                            String str110 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str110, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        case 7:
                            i3 = -2005780069;
                            i4 = R.string.toolsui_play_err_licence;
                            strC = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                            String str111 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str111, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        case 8:
                            c7639sQ.b0(-2005777642);
                            String str20 = c4459gY0.c;
                            strC = AbstractC5952m63.j(R.string.toolsui_pmatch_fail_other, new Object[]{AbstractC8011tn2.o(str20) ? "?" : str20}, c7639sQ);
                            c7639sQ.r(false);
                            String str112 = strC;
                            c7639sQ.r(false);
                            c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, str112, null, true, true, false, c7639sQ, 16);
                            c7639sQ2 = c7639sQ;
                            c7639sQ2.r(false);
                            break;
                        default:
                            throw AbstractC3708dj.f(-2006286326, c7639sQ, false);
                    }
                } else {
                    c7639sQ.b0(1493622087);
                    c(strJ3, jnM, strI3, kz0, strI4, strI2, tz0, c3639dU, interfaceC6123mk1, c5730lH1O, str, c8322uy1, interfaceC6123mk2, vz0, AbstractC5952m63.i(R.string.toolsui_pmatch_stopped, c7639sQ), null, true, true, false, c7639sQ, 16);
                    c7639sQ.r(false);
                }
            } else if (abstractC6065mY0 instanceof C4995iY0) {
                c7639sQ.b0(1493598203);
                iCharCount = 0;
                while (true) {
                    if (iCharCount >= str7.length()) {
                        upperCase = "?";
                        break;
                    }
                    iCodePointAt = str7.codePointAt(iCharCount);
                    if (Character.isLetterOrDigit(iCodePointAt)) {
                        upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                String strI6 = AbstractC5952m63.i(R.string.toolsui_pmatch_joining, c7639sQ);
                SX0 sx3 = new SX0(c5730lH1O, tz0, 1);
                c6806pI1 = (C6806pI1) interfaceC6123mk2.getValue();
                if (c6806pI1 != null) {
                    num = c6806pI1.a;
                } else {
                    num = null;
                }
                c7639sQ.b0(1493606195);
                if (num == null) {
                    strJ = null;
                } else {
                    strJ = AbstractC5952m63.j(R.string.toolsui_gz_online, new Object[]{String.valueOf(num.intValue())}, c7639sQ);
                }
                c7639sQ.r(false);
                AbstractC1618Po0.e(strJ3, upperCase, strI6, null, sx3, null, strJ, null, null, null, false, null, null, jnM, c7639sQ, 3072, 3072, 8096);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1493598203);
                iCharCount = 0;
                while (true) {
                    if (iCharCount >= str7.length()) {
                        upperCase = "?";
                        break;
                    }
                    iCodePointAt = str7.codePointAt(iCharCount);
                    if (Character.isLetterOrDigit(iCodePointAt)) {
                        upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                String strI7 = AbstractC5952m63.i(R.string.toolsui_pmatch_joining, c7639sQ);
                SX0 sx4 = new SX0(c5730lH1O, tz0, 1);
                c6806pI1 = (C6806pI1) interfaceC6123mk2.getValue();
                if (c6806pI1 != null) {
                    num = c6806pI1.a;
                } else {
                    num = null;
                }
                c7639sQ.b0(1493606195);
                if (num == null) {
                    strJ = null;
                } else {
                    strJ = AbstractC5952m63.j(R.string.toolsui_gz_online, new Object[]{String.valueOf(num.intValue())}, c7639sQ);
                }
                c7639sQ.r(false);
                AbstractC1618Po0.e(strJ3, upperCase, strI7, null, sx4, null, strJ, null, null, null, false, null, null, jnM, c7639sQ, 3072, 3072, 8096);
                c7639sQ.r(false);
            }
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new NX0(str, kz0, vz0, tz0, i, 0);
        }
    }

    public static final void c(String str, JN jn, String str2, KZ0 kz0, String str3, String str4, TZ0 tz0, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, String str5, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, VZ0 vz0, String str6, String str7, boolean z, boolean z2, boolean z3, C7639sQ c7639sQ, int i) {
        c7639sQ.b0(616340188);
        AbstractC1618Po0.a(null, C8289uq0.a0, ZF2.m(-1780448736, c7639sQ, new XX0(str, jn, str6, str7, (i & 16) != 0 ? false : z3, str2, kz0, z, str3, z2, str4, tz0, c3639dU, interfaceC6123mk1, c5730lH1, str5, c8322uy1, interfaceC6123mk2, vz0)), c7639sQ, 432, 1);
        c7639sQ.r(false);
    }

    public static final void d(String str, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(870370170);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            interfaceC3170bi1 = C2527Yh1.b;
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) c7639sQ.l(a);
            if (interfaceC0139Bi0 == null) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C3728do0(i, 4, interfaceC3170bi1, str);
                    return;
                }
                return;
            }
            String strI = AbstractC5952m63.i(R.string.toolsui_pmatch_online_random, c7639sQ);
            c7639sQ.b0(1162718822);
            boolean zG = ((i3 & 14) == 4) | c7639sQ.g(interfaceC0139Bi0);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C6406no0(1, str, interfaceC0139Bi0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.r(strI, (InterfaceC0035Ai0) objQ, interfaceC3170bi1, AbstractC6726p03.L(), AbstractC4532go0.r, false, c7639sQ, ((i3 << 3) & 896) | 24576, 32);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C3728do0(i, 3, interfaceC3170bi1, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [Q50] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public static final void e(FW1 fw1, C5730lH1 c5730lH1, C7639sQ c7639sQ, int i) {
        GW1 gw1;
        ?? arrayList;
        Object next;
        C7639sQ c7639sQ2 = c7639sQ;
        int i2 = i;
        c7639sQ2.d0(1243495117);
        if (!fw1.c()) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3656dY0(fw1, c5730lH1, i2, 0);
                return;
            }
            return;
        }
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1.e, c7639sQ2);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ2);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ2.b0(627749854);
        String str = fw1.a;
        boolean zG = c7639sQ2.g(str);
        Object objQ2 = c7639sQ.Q();
        if (zG || objQ2 == c6536oI) {
            objQ2 = new C3166bh2();
            c7639sQ2.l0(objQ2);
        }
        C3166bh2 c3166bh2 = (C3166bh2) objQ2;
        c7639sQ2.r(false);
        c7639sQ2.b0(627753461);
        boolean zG2 = c7639sQ2.g(str);
        Object objQ3 = c7639sQ.Q();
        if (zG2 || objQ3 == c6536oI) {
            objQ3 = new C3166bh2();
            c7639sQ2.l0(objQ3);
        }
        C3166bh2 c3166bh3 = (C3166bh2) objQ3;
        c7639sQ2.r(false);
        c7639sQ2.b0(627756422);
        GW1 gw2 = GW1.PLAYING;
        GW1 gw3 = fw1.h;
        if (gw3 == gw2 || gw3 == (gw1 = GW1.LOBBY)) {
            AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_pmatch_random_note, c7639sQ2), false, c7639sQ2, 0, 2);
            c7639sQ2.r(false);
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C3656dY0(fw1, c5730lH1, i2, 1);
                return;
            }
            return;
        }
        c7639sQ2.r(false);
        XI1 xi1 = ((C5998mH1) interfaceC6123mk1F.getValue()).a;
        String str2 = xi1 != null ? xi1.a : null;
        if (str2 == null) {
            str2 = "";
        }
        C5998mH1 c5998mH1 = (C5998mH1) interfaceC6123mk1F.getValue();
        if (!fw1.c() || gw3 == gw2 || gw3 == gw1) {
            arrayList = Q50.O;
        } else {
            ArrayList arrayListH = fw1.h(str2);
            arrayList = new ArrayList();
            for (Object obj : arrayListH) {
                C8201uW1 c8201uW1 = (C8201uW1) obj;
                if (!AbstractC8011tn2.o(c8201uW1.a)) {
                    String str3 = c8201uW1.a;
                    if (!AbstractC2894ag3.b(str3, str2) && !c5998mH1.d(str3) && !c5998mH1.c(str3)) {
                        List list = c5998mH1.c;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    C5042ii0 c5042ii0 = (C5042ii0) it.next();
                                    if (AbstractC2894ag3.b(c5042ii0.a, str3) && c5042ii0.c) {
                                        break;
                                    }
                                }
                            }
                        }
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ?? r24 = arrayList;
        ArrayList arrayListH2 = fw1.h(str2);
        ArrayList<C8201uW1> arrayList2 = new ArrayList();
        for (Object obj2 : arrayListH2) {
            C8201uW1 c8201uW2 = (C8201uW1) obj2;
            if (!r24.isEmpty()) {
                Iterator it2 = r24.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (AbstractC2894ag3.b(((C8201uW1) it2.next()).a, c8201uW2.a)) {
                        }
                    } else if (c3166bh2.containsKey(c8201uW2.a)) {
                    }
                    arrayList2.add(obj2);
                }
            } else if (c3166bh2.containsKey(c8201uW2.a)) {
                arrayList2.add(obj2);
            }
        }
        for (C8201uW1 c8201uW3 : arrayList2) {
            Iterator it3 = r24.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!AbstractC2894ag3.b(((C8201uW1) next).a, c8201uW3.a));
            Bb3.d(d.d(C2527Yh1.b, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(1233258524, c7639sQ2, new C7530s1(c8201uW3, (SF1) c3166bh2.get(c8201uW3.a), c3166bh3, (C8201uW1) next, (C3639dU) wu, c3166bh2, c5730lH1)), c7639sQ, 14155782, 62);
            i2 = i2;
            c7639sQ2 = c7639sQ2;
            wu = wu;
            c3166bh2 = c3166bh2;
        }
        int i3 = i2;
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new C3656dY0(fw1, c5730lH1, i3, 2);
        }
    }

    public static final C8427vM f(String str, String str2) {
        Integer num;
        if (!AbstractC2894ag3.b(str, "chess")) {
            return null;
        }
        String string = AbstractC5868ln2.s0(str2).toString();
        if (AbstractC2894ag3.b(string, "0")) {
            num = 0;
        } else {
            num = AbstractC2894ag3.b(string, "1") ? 1 : null;
        }
        if (num == null) {
            return null;
        }
        return num.intValue() == 0 ? new C8427vM(C0247Cj0.m) : new C8427vM(C0247Cj0.a);
    }

    public static final String g(String str, String str2, boolean z, C7639sQ c7639sQ) {
        Integer num;
        int i;
        int i2;
        c7639sQ.b0(263421085);
        c7639sQ.b0(-2011910565);
        String strC = null;
        if (AbstractC2894ag3.b(str, "chess") && str2 != null) {
            String string = AbstractC5868ln2.s0(str2).toString();
            if (AbstractC2894ag3.b(string, "0")) {
                num = 0;
            } else {
                num = AbstractC2894ag3.b(string, "1") ? 1 : null;
            }
            if (num == null) {
                c7639sQ.b0(2055371516);
                c7639sQ.r(false);
            } else {
                if (num.intValue() == 0) {
                    i = -2011905903;
                    i2 = R.string.toolsui_gz_colour_white;
                } else {
                    i = -2011903823;
                    i2 = R.string.toolsui_gz_colour_black;
                }
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
            }
        }
        c7639sQ.r(false);
        if (strC != null && z) {
            c7639sQ.b0(-2011900043);
            strC = AbstractC5952m63.j(R.string.toolsui_gz_vs_first, new Object[]{strC}, c7639sQ);
            c7639sQ.r(false);
        } else if (strC != null) {
            c7639sQ.b0(-2011897561);
            c7639sQ.r(false);
        } else if (z) {
            strC = PU1.c(c7639sQ, -2011896751, R.string.toolsui_gz_vs_you_first, c7639sQ, false);
        } else {
            c7639sQ.b0(2055773213);
            c7639sQ.r(false);
            strC = "";
        }
        c7639sQ.r(false);
        return strC;
    }
}
