package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: lT2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5779lT2 extends HH0 implements InterfaceC0139Bi0 {
    public static final C5779lT2 Q = new C5779lT2(1, 0);
    public static final C5779lT2 R = new C5779lT2(1, 1);
    public static final C5779lT2 S = new C5779lT2(1, 2);
    public static final C5779lT2 T = new C5779lT2(1, 3);
    public static final C5779lT2 U = new C5779lT2(1, 4);
    public static final C5779lT2 V = new C5779lT2(1, 5);
    public static final C5779lT2 W = new C5779lT2(1, 6);
    public static final C5779lT2 X = new C5779lT2(1, 7);
    public static final C5779lT2 Y = new C5779lT2(1, 8);
    public static final C5779lT2 Z = new C5779lT2(1, 9);
    public static final C5779lT2 a0 = new C5779lT2(1, 10);
    public static final C5779lT2 b0 = new C5779lT2(1, 11);
    public static final C5779lT2 c0 = new C5779lT2(1, 12);
    public static final C5779lT2 d0 = new C5779lT2(1, 13);
    public static final C5779lT2 e0 = new C5779lT2(1, 14);
    public static final C5779lT2 f0 = new C5779lT2(1, 15);
    public static final C5779lT2 g0 = new C5779lT2(1, 16);
    public static final C5779lT2 h0 = new C5779lT2(1, 17);
    public static final C5779lT2 i0 = new C5779lT2(1, 18);
    public static final C5779lT2 j0 = new C5779lT2(1, 19);
    public static final C5779lT2 k0 = new C5779lT2(1, 20);
    public static final C5779lT2 l0 = new C5779lT2(1, 21);
    public static final C5779lT2 m0 = new C5779lT2(1, 22);
    public static final C5779lT2 n0 = new C5779lT2(1, 23);
    public static final C5779lT2 o0 = new C5779lT2(1, 24);
    public static final C5779lT2 p0 = new C5779lT2(1, 25);
    public static final C5779lT2 q0 = new C5779lT2(1, 26);
    public static final C5779lT2 r0 = new C5779lT2(1, 27);
    public static final C5779lT2 s0 = new C5779lT2(1, 28);
    public static final C5779lT2 t0 = new C5779lT2(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5779lT2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String string;
        String string2;
        CharSequence text;
        CharSequence className;
        String string3;
        String str;
        String str2 = "";
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        switch (this.P) {
            case 0:
                return Boolean.valueOf(((AccessibilityNodeInfo) obj).isEditable());
            case 1:
                return (String) obj;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isEnabled()) {
                    Set set = CY.a;
                    CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                    if (contentDescription == null || (string2 = contentDescription.toString()) == null) {
                        CharSequence text2 = accessibilityNodeInfo.getText();
                        string = text2 != null ? text2.toString() : null;
                        if (string != null) {
                            str2 = string;
                        }
                    } else {
                        str2 = string2;
                    }
                    String strE = CY.e(str2);
                    if (strE.length() > 0) {
                        Set set2 = CY.e;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it = set2.iterator();
                            while (it.hasNext()) {
                                if (strE.equals((String) it.next())) {
                                    z = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo2.isClickable() && accessibilityNodeInfo2.isEnabled()) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 4:
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo3.isEditable() && (text = accessibilityNodeInfo3.getText()) != null && !AbstractC8011tn2.o(text) && (className = accessibilityNodeInfo3.getClassName()) != null && (string3 = className.toString()) != null && AbstractC5868ln2.x(string3, "TextView", false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 5:
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() + ": " + entry.getValue();
            case 6:
                EnumC5856lk2 enumC5856lk2 = (EnumC5856lk2) ((C5911ly1) obj).O;
                return Boolean.valueOf(enumC5856lk2 == EnumC5856lk2.Q || enumC5856lk2 == EnumC5856lk2.R);
            case 7:
                return Boolean.valueOf(((C8998xU2) obj).g != 1);
            case 8:
                return ((C8998xU2) obj).h;
            case 9:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                return AbstractC1258Mc0.j("- `", ((JU2) c5911ly1.O).a.O, "` — ", (String) c5911ly1.P);
            case 10:
                return ((KU2) obj).O;
            case 11:
                return ((String) obj).toLowerCase(Locale.ROOT);
            case 12:
                return "- ".concat((String) obj);
            case TYPE_UINT32_VALUE:
                return "- ".concat((String) obj);
            case TYPE_ENUM_VALUE:
                C4408gL1 c4408gL1 = (C4408gL1) obj;
                int iC = AbstractC0094Ax.C(c4408gL1.a());
                if (iC == 0) {
                    str = "seekh rahi hoon";
                } else if (iC == 1) {
                    str = "pakka";
                } else {
                    if (iC != 2) {
                        throw new C6288nN();
                    }
                    str = "shaky - haal me fail hua";
                }
                int size = c4408gL1.d.size();
                StringBuilder sb = new StringBuilder("- ");
                sb.append(c4408gL1.b);
                sb.append(" (");
                AbstractC0094Ax.s(c4408gL1.e, " baar chala, ", str, ", ", sb);
                return AbstractC3708dj.l(sb, size, " step)");
            case TYPE_SFIXED32_VALUE:
                C6758p70 c6758p70 = (C6758p70) obj;
                EnumC2167Uv1 enumC2167Uv1 = c6758p70.h;
                string = enumC2167Uv1 != null ? " — ".concat(enumC2167Uv1.name().toLowerCase(Locale.ROOT)) : null;
                return NK.h(AbstractC6079mb1.i(NU2.c.format(new Date(c6758p70.b)), "  "), c6758p70.d, string != null ? string : "");
            case 16:
                RV2 rv2 = (RV2) obj;
                return rv2.a + "." + rv2.b + "." + (rv2.c ? 1 : 0);
            case TYPE_SINT32_VALUE:
                return ((AbstractC3631dS) obj).getClass().getSimpleName();
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(((String) obj).equals("favourite"));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(((String) obj).equals("email"));
            case 20:
                return Boolean.valueOf(((String) obj).equals("phone"));
            case 21:
                return Boolean.valueOf(((String) obj).equals("birthday"));
            case 22:
                return ((C6869pY0) obj).a.group();
            case 23:
                return ((C6869pY0) obj).a.group();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((C6869pY0) obj).a.group();
            case 25:
                return ((C6869pY0) obj).a.group();
            case 26:
                return Boolean.valueOf(((C3952ee1) obj).r);
            case 27:
                return Long.valueOf(((C3952ee1) obj).a);
            case 28:
                String strGroup = ((C6869pY0) obj).a.group();
                StringBuilder sb2 = new StringBuilder();
                int length = strGroup.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = strGroup.charAt(i);
                    if (Character.isLetterOrDigit(cCharAt)) {
                        sb2.append(cCharAt);
                    }
                }
                return sb2.toString().toLowerCase(Locale.ROOT);
            default:
                return Boolean.valueOf(((String) obj).length() >= 3);
        }
    }
}
