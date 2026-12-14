package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: Cs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0283Cs0 extends HH0 implements InterfaceC0139Bi0 {
    public static final C0283Cs0 Q = new C0283Cs0(1, 0);
    public static final C0283Cs0 R = new C0283Cs0(1, 1);
    public static final C0283Cs0 S = new C0283Cs0(1, 2);
    public static final C0283Cs0 T = new C0283Cs0(1, 3);
    public static final C0283Cs0 U = new C0283Cs0(1, 4);
    public static final C0283Cs0 V = new C0283Cs0(1, 5);
    public static final C0283Cs0 W = new C0283Cs0(1, 6);
    public static final C0283Cs0 X = new C0283Cs0(1, 7);
    public static final C0283Cs0 Y = new C0283Cs0(1, 8);
    public static final C0283Cs0 Z = new C0283Cs0(1, 9);
    public static final C0283Cs0 a0 = new C0283Cs0(1, 10);
    public static final C0283Cs0 b0 = new C0283Cs0(1, 11);
    public static final C0283Cs0 c0 = new C0283Cs0(1, 12);
    public static final C0283Cs0 d0 = new C0283Cs0(1, 13);
    public static final C0283Cs0 e0 = new C0283Cs0(1, 14);
    public static final C0283Cs0 f0 = new C0283Cs0(1, 15);
    public static final C0283Cs0 g0 = new C0283Cs0(1, 16);
    public static final C0283Cs0 h0 = new C0283Cs0(1, 17);
    public static final C0283Cs0 i0 = new C0283Cs0(1, 18);
    public static final C0283Cs0 j0 = new C0283Cs0(1, 19);
    public static final C0283Cs0 k0 = new C0283Cs0(1, 20);
    public static final C0283Cs0 l0 = new C0283Cs0(1, 21);
    public static final C0283Cs0 m0 = new C0283Cs0(1, 22);
    public static final C0283Cs0 n0 = new C0283Cs0(1, 23);
    public static final C0283Cs0 o0 = new C0283Cs0(1, 24);
    public static final C0283Cs0 p0 = new C0283Cs0(1, 25);
    public static final C0283Cs0 q0 = new C0283Cs0(1, 26);
    public static final C0283Cs0 r0 = new C0283Cs0(1, 27);
    public static final C0283Cs0 s0 = new C0283Cs0(1, 28);
    public static final C0283Cs0 t0 = new C0283Cs0(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0283Cs0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        boolean z = false;
        switch (this.P) {
            case 0:
                return AbstractC7743sn2.j(10, (String) ((C6869pY0) obj).a().get(1));
            case 1:
                return Boolean.valueOf(((Number) obj).intValue() > 480);
            case 2:
                return AbstractC7743sn2.j(10, (String) ((C6869pY0) obj).a().get(1));
            case 3:
                return ug2;
            case 4:
                return ((C6869pY0) obj).a.group();
            case 5:
                return ug2;
            case 6:
                return ug2;
            case 7:
                return Boolean.valueOf(new JSONObject((String) obj).getInt("v") == 1);
            case 8:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                return c5911ly1.O + ": " + ((C3230bx0) c5911ly1.P).a;
            case 9:
                AbstractC9121xx0.a((String) obj);
                return Boolean.TRUE;
            case 10:
                return ug2;
            case 11:
                return ((C1404Nm2) obj).b;
            case 12:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case TYPE_UINT32_VALUE:
                return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case TYPE_ENUM_VALUE:
                return new C7963td0(((Number) obj).floatValue());
            case TYPE_SFIXED32_VALUE:
                return Integer.valueOf(((Number) obj).intValue());
            case 16:
                return Boolean.valueOf(AbstractC6106mg3.b((String) obj) != null);
            case TYPE_SINT32_VALUE:
                return ug2;
            case TYPE_SINT64_VALUE:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isEditable() && accessibilityNodeInfo.isEnabled()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo2.isEditable() && accessibilityNodeInfo2.isEnabled()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 20:
                return Integer.valueOf(((C9632zr) ((C5911ly1) obj).P).b / 24);
            case 21:
                return Integer.valueOf(((C9632zr) ((C5911ly1) obj).P).a);
            case 22:
                return (AbstractC8011tn2.u(((C6869pY0) obj).a.group(), "AIza", false) ? "AIza" : "AQ.").concat("[key-hidden]");
            case 23:
                return ((C6869pY0) obj).a().get(1) + "[key-hidden]";
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 25:
                return 0;
            case 26:
                ((Number) obj).longValue();
                return Boolean.FALSE;
            case 27:
                return AbstractC0094Ax.g((String) obj, 20);
            case 28:
                return AbstractC5868ln2.t0((String) obj, '\r', ' ', '\t');
            default:
                return Boolean.valueOf(!AbstractC8011tn2.o((String) obj));
        }
    }
}
