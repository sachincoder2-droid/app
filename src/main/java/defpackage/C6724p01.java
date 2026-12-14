package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: p01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6724p01 extends HH0 implements InterfaceC0139Bi0 {
    public static final C6724p01 Q = new C6724p01(1, 0);
    public static final C6724p01 R = new C6724p01(1, 1);
    public static final C6724p01 S = new C6724p01(1, 2);
    public static final C6724p01 T = new C6724p01(1, 3);
    public static final C6724p01 U = new C6724p01(1, 4);
    public static final C6724p01 V = new C6724p01(1, 5);
    public static final C6724p01 W = new C6724p01(1, 6);
    public static final C6724p01 X = new C6724p01(1, 7);
    public static final C6724p01 Y = new C6724p01(1, 8);
    public static final C6724p01 Z = new C6724p01(1, 9);
    public static final C6724p01 a0 = new C6724p01(1, 10);
    public static final C6724p01 b0 = new C6724p01(1, 11);
    public static final C6724p01 c0 = new C6724p01(1, 12);
    public static final C6724p01 d0 = new C6724p01(1, 13);
    public static final C6724p01 e0 = new C6724p01(1, 14);
    public static final C6724p01 f0 = new C6724p01(1, 15);
    public static final C6724p01 g0 = new C6724p01(1, 16);
    public static final C6724p01 h0 = new C6724p01(1, 17);
    public static final C6724p01 i0 = new C6724p01(1, 18);
    public static final C6724p01 j0 = new C6724p01(1, 19);
    public static final C6724p01 k0 = new C6724p01(1, 20);
    public static final C6724p01 l0 = new C6724p01(1, 21);
    public static final C6724p01 m0 = new C6724p01(1, 22);
    public static final C6724p01 n0 = new C6724p01(1, 23);
    public static final C6724p01 o0 = new C6724p01(1, 24);
    public static final C6724p01 p0 = new C6724p01(1, 25);
    public static final C6724p01 q0 = new C6724p01(1, 26);
    public static final C6724p01 r0 = new C6724p01(1, 27);
    public static final C6724p01 s0 = new C6724p01(1, 28);
    public static final C6724p01 t0 = new C6724p01(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6724p01(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str;
        Long lC;
        String strC;
        String strG = "";
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                ((C5060im1) obj).b = true;
                return ug2;
            case 1:
                ((C5060im1) obj).b = true;
                return ug2;
            case 2:
                return String.format(Locale.ROOT, "%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) obj).byteValue() & 255)}, 1));
            case 3:
                C3416ce0 c3416ce0 = (C3416ce0) obj;
                ZK1 zk1 = c3416ce0.a;
                String str2 = zk1.b;
                String str3 = zk1.d ? "upar" : "neeche";
                double d = zk1.e;
                String str4 = "?";
                String str5 = (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                double d2 = c3416ce0.b;
                if (!Double.isNaN(d2) && !Double.isInfinite(d2)) {
                    str4 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
                }
                String str6 = zk1.f;
                return AbstractC1329Mu.j(AbstractC2868ab2.c(str2, " ", str3, " nikal gaya — ", str5), " ka level, abhi ", str4, " pe hai", AbstractC8011tn2.o(str6) ^ true ? AbstractC6079mb1.e(" (note: ", str6, ")") : "");
            case 4:
                return ((C8479vZ) obj).a.O;
            case 5:
                return ((C5592kl2) obj).a;
            case 6:
                return ((C1404Nm2) obj).b;
            case 7:
                C1404Nm2 c1404Nm2 = (C1404Nm2) obj;
                return AbstractC1329Mu.j(new StringBuilder(), c1404Nm2.b, " (", K73.h(c1404Nm2.c), ")");
            case 8:
                return ((C1404Nm2) obj).b;
            case 9:
                return ((C2837aU0) obj).b;
            case 10:
                return ((C2837aU0) obj).b;
            case 11:
                return C7191qj1.J(600, (String) obj);
            case 12:
                C0336Df1 c0336Df1 = (C0336Df1) obj;
                String str7 = c0336Df1.b ? "WhatsApp Business" : "WhatsApp";
                List list = c0336Df1.c;
                strG = list.size() > 1 ? AbstractC1329Mu.g(" (", list.size(), " message)") : "";
                String strJ = C7191qj1.J(80, c0336Df1.a);
                String strQ = AbstractC6552oM.Q(c0336Df1.c, " / ", null, null, b0, 30);
                StringBuilder sbC = AbstractC2868ab2.c(str7, " pe ", strJ, strG, ": ");
                sbC.append(strQ);
                return sbC.toString();
            case TYPE_UINT32_VALUE:
                return NK.h(new StringBuilder("'"), ((C0336Df1) obj).a, "'");
            case TYPE_ENUM_VALUE:
                return new C5911ly1(new C1441Nw(false, false, false), null);
            case TYPE_SFIXED32_VALUE:
                MayaForegroundService.T6.i((C3004b6) obj);
                return ug2;
            case 16:
                MayaForegroundService.T6.i((C3004b6) obj);
                return ug2;
            case TYPE_SINT32_VALUE:
                return C7191qj1.J(160, (String) obj);
            case TYPE_SINT64_VALUE:
                return AbstractC1329Mu.h("\n\n", AbstractC5868ln2.s0((String) obj).toString());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String str8 = (String) obj;
                I91 i91 = I91.a;
                Long lC2 = I91.c(str8);
                if (lC2 != null) {
                    long jLongValue = lC2.longValue();
                    File file = AbstractC3806e6.a;
                    AbstractC0094Ax.y(AbstractC0094Ax.m("PUSH matched id=", str8, ": its invite arrived ", jLongValue), "ms after the push");
                }
                return ug2;
            case 20:
                C2061Tv c2061Tv = (C2061Tv) obj;
                I91 i92 = I91.a;
                String str9 = c2061Tv.a;
                if (!AbstractC2894ag3.b(str9, "answering") && (lC = I91.c((str = c2061Tv.b))) != null) {
                    long jLongValue2 = lC.longValue();
                    int iHashCode = str9.hashCode();
                    String str10 = c2061Tv.c;
                    if (iHashCode != -1281977283) {
                        if (iHashCode != 96651962) {
                            if (iHashCode == 1085547216 && str9.equals("refused")) {
                                strG = " reason=" + ((Object) (str10.length() != 0 ? str10 : "-"));
                            }
                        } else if (str9.equals("ended")) {
                            strG = " reason=" + ((Object) (str10.length() != 0 ? str10 : "-")) + " missed=" + c2061Tv.d;
                        }
                    } else if (str9.equals("failed")) {
                        strG = " why=" + ((Object) (str10.length() != 0 ? str10 : "-"));
                    }
                    File file2 = AbstractC3806e6.a;
                    StringBuilder sbN = AbstractC0094Ax.n("PUSH outcome id=", str, " ", str9, strG);
                    sbN.append(" ");
                    sbN.append(jLongValue2);
                    sbN.append("ms after the push");
                    AbstractC3806e6.c(sbN.toString());
                }
                return ug2;
            case 21:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 22:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 23:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                String str11 = (String) obj;
                String strN = AbstractC7753sq0.e.n(System.currentTimeMillis(), str11, true);
                if (strN != null) {
                    C3302cC2 c3302cC2 = C3302cC2.a;
                    strC = C3302cC2.c("heardSoundsNote", new C5911ly1("sounds", strN));
                } else {
                    strC = null;
                }
                String strA = AbstractC7186qi1.a.a(strN, str11, true, n0);
                C3449cl0 c3449cl0A = C2538Yk0.a(AbstractC3717dl0.b, strN, str11, true, 1, m0);
                if (c3449cl0A != null && c3449cl0A.b) {
                    strA = null;
                }
                String strQ2 = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strC, strA, c3449cl0A != null ? c3449cl0A.a : null}), "\n\n", null, null, null, 62);
                if (strQ2.length() == 0) {
                    return null;
                }
                return strQ2;
            case 25:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 26:
                return ((C4200fa1) obj).a;
            case 27:
                return AbstractC6392nk2.i((String) obj);
            case 28:
                return AbstractC0707Gu0.s(((ZH0) obj).b).toLowerCase(Locale.ROOT);
            default:
                return ((ZH0) obj).a;
        }
    }
}
