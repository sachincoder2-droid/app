package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: za1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9557za1 extends HH0 implements InterfaceC0139Bi0 {
    public static final C9557za1 Q = new C9557za1(1, 0);
    public static final C9557za1 R = new C9557za1(1, 1);
    public static final C9557za1 S = new C9557za1(1, 2);
    public static final C9557za1 T = new C9557za1(1, 3);
    public static final C9557za1 U = new C9557za1(1, 4);
    public static final C9557za1 V = new C9557za1(1, 5);
    public static final C9557za1 W = new C9557za1(1, 6);
    public static final C9557za1 X = new C9557za1(1, 7);
    public static final C9557za1 Y = new C9557za1(1, 8);
    public static final C9557za1 Z = new C9557za1(1, 9);
    public static final C9557za1 a0 = new C9557za1(1, 10);
    public static final C9557za1 b0 = new C9557za1(1, 11);
    public static final C9557za1 c0 = new C9557za1(1, 12);
    public static final C9557za1 d0 = new C9557za1(1, 13);
    public static final C9557za1 e0 = new C9557za1(1, 14);
    public static final C9557za1 f0 = new C9557za1(1, 15);
    public static final C9557za1 g0 = new C9557za1(1, 16);
    public static final C9557za1 h0 = new C9557za1(1, 17);
    public static final C9557za1 i0 = new C9557za1(1, 18);
    public static final C9557za1 j0 = new C9557za1(1, 19);
    public static final C9557za1 k0 = new C9557za1(1, 20);
    public static final C9557za1 l0 = new C9557za1(1, 21);
    public static final C9557za1 m0 = new C9557za1(1, 22);
    public static final C9557za1 n0 = new C9557za1(1, 23);
    public static final C9557za1 o0 = new C9557za1(1, 24);
    public static final C9557za1 p0 = new C9557za1(1, 25);
    public static final C9557za1 q0 = new C9557za1(1, 26);
    public static final C9557za1 r0 = new C9557za1(1, 27);
    public static final C9557za1 s0 = new C9557za1(1, 28);
    public static final C9557za1 t0 = new C9557za1(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9557za1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String strB;
        String string;
        boolean z = false;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                P42 p42 = P42.a;
                return P42.c(jLongValue);
            case 1:
                return Boolean.valueOf(AbstractC3436ci0.a((String) obj));
            case 2:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 3:
                return ((C3859eI0) obj).a;
            case 4:
                C0784Hn1 c0784Hn1 = (C0784Hn1) obj;
                if (c0784Hn1 != null && c0784Hn1.a == 4) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 6:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 7:
                File file = AbstractC3806e6.a;
                AbstractC1258Mc0.m("TOOLTEXT fault ", (Throwable) obj);
                return ug2;
            case 8:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 9:
                C6347nb1 c6347nb1 = (C6347nb1) obj;
                String str = (String) AbstractC6552oM.K(AbstractC6552oM.D(c6347nb1.b, 1));
                String str2 = c6347nb1.a;
                if (str == null) {
                    return str2;
                }
                String strK = !AbstractC2894ag3.b(AbstractC0216Cb1.d(str), AbstractC0216Cb1.d(str2)) ? AbstractC7055qD2.k(str2, " (", str, ")") : str2;
                return strK != null ? strK : str2;
            case 10:
                return ((C7954tb1) obj).b;
            case 11:
                return ((C6615ob1) obj).b;
            case 12:
                return ((UB1) obj).b;
            case TYPE_UINT32_VALUE:
                return ((C7954tb1) obj).a;
            case TYPE_ENUM_VALUE:
                return ((C6347nb1) obj).a;
            case TYPE_SFIXED32_VALUE:
                C6347nb1 c6347nb2 = (C6347nb1) obj;
                List list = c6347nb2.b;
                return (CharSequence) (1 <= AbstractC6820pM.f(list) ? list.get(1) : c6347nb2.a);
            case 16:
                return ((C7954tb1) obj).a;
            case TYPE_SINT32_VALUE:
                return (String) ((C6869pY0) obj).a().get(1);
            case TYPE_SINT64_VALUE:
                return (String) ((C6869pY0) obj).a().get(1);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C2399Xb1 c2399Xb1 = (C2399Xb1) obj;
                int i = c2399Xb1.a;
                StringBuilder sbI = AbstractC6079mb1.i(i == 1 ? "1 mahine ka" : AbstractC0094Ax.e(i, " mahine ka"), " ₹");
                sbI.append(c2399Xb1.b);
                return sbI.toString();
            case 20:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                Set set = V2.a;
                String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                if (viewIdResourceName != null && (string = AbstractC5868ln2.s0(viewIdResourceName).toString()) != null) {
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0) {
                        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.j0(lowerCase, '/', lowerCase), new char[]{'_', '-', '.', ':'}, 0, 6);
                        if (!listD0.isEmpty()) {
                            Iterator it = listD0.iterator();
                            while (it.hasNext()) {
                                if (V2.a.contains((String) it.next())) {
                                    return Boolean.TRUE;
                                }
                            }
                        }
                    }
                }
                Set set2 = U2.a;
                CharSequence text = accessibilityNodeInfo.getText();
                if (text == null) {
                    text = accessibilityNodeInfo.getContentDescription();
                }
                String string2 = text != null ? text.toString() : null;
                if (U2.a(string2) || ((strB = U2.b(string2)) != null && (AbstractC8011tn2.u(strB, "skip ad", false) || AbstractC8011tn2.u(strB, "ad ·", false) || AbstractC8011tn2.u(strB, "ad •", false)))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 21:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                String viewIdResourceName2 = accessibilityNodeInfo2.getViewIdResourceName();
                String lowerCase2 = viewIdResourceName2 != null ? viewIdResourceName2.toLowerCase(Locale.ROOT) : null;
                if (lowerCase2 == null) {
                    lowerCase2 = "";
                }
                if (AbstractC5868ln2.x(lowerCase2, "skip_ad", false)) {
                    return Boolean.TRUE;
                }
                Set set3 = U2.a;
                CharSequence contentDescription = accessibilityNodeInfo2.getContentDescription();
                if (contentDescription == null) {
                    contentDescription = accessibilityNodeInfo2.getText();
                }
                String strB2 = U2.b(contentDescription != null ? contentDescription.toString() : null);
                if (strB2 != null && (strB2.equals("skip") || AbstractC8011tn2.u(strB2, "skip ad", false) || AbstractC8011tn2.u(strB2, "skip ads", false))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 22:
                ((Number) obj).longValue();
                return "?";
            case 23:
                return "mime_type=?";
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((C6898pe1) obj).a;
            case 25:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 26:
                return "- " + ((C3952ee1) obj).b;
            case 27:
                return "- " + ((C8169uO1) obj).a;
            case 28:
                C3952ee1 c3952ee1 = (C3952ee1) obj;
                return "- [" + c3952ee1.c + "] " + c3952ee1.b;
            default:
                List list2 = GL1.a;
                return GL1.a((String) obj);
        }
    }
}
