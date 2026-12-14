package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: dU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3640dU0 extends HH0 implements InterfaceC0139Bi0 {
    public static final C3640dU0 Q = new C3640dU0(1, 0);
    public static final C3640dU0 R = new C3640dU0(1, 1);
    public static final C3640dU0 S = new C3640dU0(1, 2);
    public static final C3640dU0 T = new C3640dU0(1, 3);
    public static final C3640dU0 U = new C3640dU0(1, 4);
    public static final C3640dU0 V = new C3640dU0(1, 5);
    public static final C3640dU0 W = new C3640dU0(1, 6);
    public static final C3640dU0 X = new C3640dU0(1, 7);
    public static final C3640dU0 Y = new C3640dU0(1, 8);
    public static final C3640dU0 Z = new C3640dU0(1, 9);
    public static final C3640dU0 a0 = new C3640dU0(1, 10);
    public static final C3640dU0 b0 = new C3640dU0(1, 11);
    public static final C3640dU0 c0 = new C3640dU0(1, 12);
    public static final C3640dU0 d0 = new C3640dU0(1, 13);
    public static final C3640dU0 e0 = new C3640dU0(1, 14);
    public static final C3640dU0 f0 = new C3640dU0(1, 15);
    public static final C3640dU0 g0 = new C3640dU0(1, 16);
    public static final C3640dU0 h0 = new C3640dU0(1, 17);
    public static final C3640dU0 i0 = new C3640dU0(1, 18);
    public static final C3640dU0 j0 = new C3640dU0(1, 19);
    public static final C3640dU0 k0 = new C3640dU0(1, 20);
    public static final C3640dU0 l0 = new C3640dU0(1, 21);
    public static final C3640dU0 m0 = new C3640dU0(1, 22);
    public static final C3640dU0 n0 = new C3640dU0(1, 23);
    public static final C3640dU0 o0 = new C3640dU0(1, 24);
    public static final C3640dU0 p0 = new C3640dU0(1, 25);
    public static final C3640dU0 q0 = new C3640dU0(1, 26);
    public static final C3640dU0 r0 = new C3640dU0(1, 27);
    public static final C3640dU0 s0 = new C3640dU0(1, 28);
    public static final C3640dU0 t0 = new C3640dU0(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3640dU0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 1:
                ((Number) obj).longValue();
                return UG2.a;
            case 2:
                return UG2.a;
            case 3:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                String str = (String) c5911ly1.O;
                C2487Xx1 c2487Xx1 = (C2487Xx1) c5911ly1.P;
                String str2 = c2487Xx1.a;
                String strQ = AbstractC6552oM.Q(c2487Xx1.j, " | ", null, null, null, 62);
                String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(c2487Xx1.k, 14), " | ", null, null, null, 62);
                String strP0 = AbstractC5868ln2.p0(1200, c2487Xx1.t);
                StringBuilder sbN = AbstractC0094Ax.n("SITE: ", str, "\nTITLE: ", str2, "\nDESCRIPTION: ");
                AbstractC0707Gu0.p(sbN, c2487Xx1.b, "\nH1: ", strQ, "\nH2: ");
                return AbstractC1329Mu.i(strQ2, "\nTEXT: ", strP0, sbN);
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                return NK.g(((PG0) entry.getKey()).name(), ": ", AbstractC6552oM.Q(AbstractC6552oM.l0((List) entry.getValue(), 20), "; ", null, null, null, 62));
            case 5:
                Map.Entry entry2 = (Map.Entry) obj;
                return AbstractC7055qD2.k(((PG0) entry2.getKey()).name().toLowerCase(Locale.ROOT), ": ", AbstractC6552oM.Q(AbstractC6552oM.l0((List) entry2.getValue(), 3), ", ", null, null, null, 62), ".");
            case 6:
                String str3 = (String) obj;
                return AbstractC8011tn2.u(str3, "# ", false) ? "## ".concat(AbstractC5868ln2.X("# ", str3)) : str3;
            case 7:
                C0119Bd0 c0119Bd0 = (C0119Bd0) obj;
                return AbstractC1329Mu.i(c0119Bd0.b, ": ", AbstractC5868ln2.p0(110, c0119Bd0.c), new StringBuilder());
            case 8:
                P12 p12 = (P12) obj;
                String strP1 = AbstractC5868ln2.p0(220, p12.c);
                StringBuilder sb = new StringBuilder("- ");
                AbstractC0707Gu0.p(sb, p12.a, " | ", strP1, " | ");
                sb.append(p12.b);
                return sb.toString();
            case 9:
                return ((C4385gF2) obj).c;
            case 10:
                C7474rn1 c7474rn1 = (C7474rn1) obj;
                String str4 = c7474rn1.b;
                return NK.h(new StringBuilder("- "), c7474rn1.a, AbstractC8011tn2.o(str4) ^ true ? AbstractC6079mb1.e(" (", str4, ")") : "");
            case 11:
                C1109Kq2 c1109Kq2 = (C1109Kq2) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(c1109Kq2.a);
                sb2.append(" — ");
                sb2.append(c1109Kq2.b);
                sb2.append(" (");
                return NK.h(sb2, c1109Kq2.c, ")");
            case 12:
                return ((JK0) obj).c;
            case TYPE_UINT32_VALUE:
                return ((C4385gF2) obj).c;
            case TYPE_ENUM_VALUE:
                String str5 = (String) obj;
                return AbstractC8011tn2.u(str5, "- ", false) ? str5 : "- ".concat(str5);
            case TYPE_SFIXED32_VALUE:
                Map.Entry entry3 = (Map.Entry) obj;
                return entry3.getValue() + " " + entry3.getKey();
            case 16:
                return ((AbstractC6479o5) obj).a();
            case TYPE_SINT32_VALUE:
                XS xs = (XS) obj;
                return AbstractC7055qD2.k(xs.b(), " (", xs.n.P, ")");
            case TYPE_SINT64_VALUE:
                return " ".concat((String) obj);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return " ".concat((String) obj);
            case 20:
                return ((C5625ku) obj).b;
            case 21:
                C8201uW1 c8201uW1 = (C8201uW1) obj;
                String str6 = c8201uW1.b;
                return AbstractC8011tn2.o(str6) ? c8201uW1.a : str6;
            case 22:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                return Boolean.valueOf(accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isLongClickable() || accessibilityNodeInfo.isEditable());
            case 23:
                return Boolean.valueOf(((AccessibilityNodeInfo) obj).isEditable());
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.valueOf(((AccessibilityNodeInfo) obj).isScrollable());
            case 25:
                return "• " + ((C3952ee1) obj).b;
            case 26:
                ((C5060im1) obj).b = true;
                return UG2.a;
            case 27:
                return UG2.a;
            case 28:
                C5060im1 c5060im1 = (C5060im1) obj;
                c5060im1.a("play_match/{game}");
                c5060im1.c = -1;
                c5060im1.e = true;
                c5060im1.f = false;
                c5060im1.b = true;
                return UG2.a;
            default:
                C1381Nh.O.f((String) obj);
                return UG2.a;
        }
    }
}
