package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: Gg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0653Gg2 extends HH0 implements InterfaceC0139Bi0 {
    public static final C0653Gg2 Q = new C0653Gg2(1, 0);
    public static final C0653Gg2 R = new C0653Gg2(1, 1);
    public static final C0653Gg2 S = new C0653Gg2(1, 2);
    public static final C0653Gg2 T = new C0653Gg2(1, 3);
    public static final C0653Gg2 U = new C0653Gg2(1, 4);
    public static final C0653Gg2 V = new C0653Gg2(1, 5);
    public static final C0653Gg2 W = new C0653Gg2(1, 6);
    public static final C0653Gg2 X = new C0653Gg2(1, 7);
    public static final C0653Gg2 Y = new C0653Gg2(1, 8);
    public static final C0653Gg2 Z = new C0653Gg2(1, 9);
    public static final C0653Gg2 a0 = new C0653Gg2(1, 10);
    public static final C0653Gg2 b0 = new C0653Gg2(1, 11);
    public static final C0653Gg2 c0 = new C0653Gg2(1, 12);
    public static final C0653Gg2 d0 = new C0653Gg2(1, 13);
    public static final C0653Gg2 e0 = new C0653Gg2(1, 14);
    public static final C0653Gg2 f0 = new C0653Gg2(1, 15);
    public static final C0653Gg2 g0 = new C0653Gg2(1, 16);
    public static final C0653Gg2 h0 = new C0653Gg2(1, 17);
    public static final C0653Gg2 i0 = new C0653Gg2(1, 18);
    public static final C0653Gg2 j0 = new C0653Gg2(1, 19);
    public static final C0653Gg2 k0 = new C0653Gg2(1, 20);
    public static final C0653Gg2 l0 = new C0653Gg2(1, 21);
    public static final C0653Gg2 m0 = new C0653Gg2(1, 22);
    public static final C0653Gg2 n0 = new C0653Gg2(1, 23);
    public static final C0653Gg2 o0 = new C0653Gg2(1, 24);
    public static final C0653Gg2 p0 = new C0653Gg2(1, 25);
    public static final C0653Gg2 q0 = new C0653Gg2(1, 26);
    public static final C0653Gg2 r0 = new C0653Gg2(1, 27);
    public static final C0653Gg2 s0 = new C0653Gg2(1, 28);
    public static final C0653Gg2 t0 = new C0653Gg2(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0653Gg2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = false;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return ug2;
            case 1:
                return ug2;
            case 2:
                return AbstractC5868ln2.p0(60, (String) obj);
            case 3:
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (AbstractC2894ag3.b(mayaAccessibilityService.k(), "com.facebook.katana")) {
                    return mayaAccessibilityService;
                }
                return null;
            case 4:
                MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) obj;
                return (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService2.i(new C5705lB0(mayaAccessibilityService2, 6)));
            case 5:
                return ((EnumC2778aF1) obj).P;
            case 6:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isVisibleToUser()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                return ((C5013ic0) obj).b;
            case 8:
                return ug2;
            case 9:
                FS fs = (FS) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(fs.a);
                sb.append(" (");
                return NK.h(sb, fs.b, ")");
            case 10:
                FS fs2 = (FS) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fs2.a);
                sb2.append(" (");
                return NK.h(sb2, fs2.b, ")");
            case 11:
                C5013ic0 c5013ic0 = (C5013ic0) obj;
                return "- " + c5013ic0.b + " (" + c5013ic0.c + ") · priority " + c5013ic0.d + " · " + AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{c5013ic0.h ? "call" : null, c5013ic0.f ? "sms" : null, c5013ic0.g ? "whatsapp" : null}), "/", null, null, null, 62) + (c5013ic0.e ? " [SOS]" : "");
            case 12:
                return ug2;
            case TYPE_UINT32_VALUE:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case TYPE_ENUM_VALUE:
                return (CharSequence) ((C6869pY0) obj).a().get(1);
            case TYPE_SFIXED32_VALUE:
                return ((C5592kl2) obj).a;
            case 16:
                AbstractC6128ml2.a.getClass();
                return Collections.singletonList(new AD1(C0985Jl2.G, Collections.singletonMap("who", (InterfaceC2300Wc2) obj)));
            case TYPE_SINT32_VALUE:
                return C6718oz0.o((String) obj, "maya");
            case TYPE_SINT64_VALUE:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 20:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 21:
                return ((EnumC1612Pm2) obj).name();
            case 22:
                String str = (String) obj;
                return str != null ? str : "none";
            case 23:
                ((Number) obj).longValue();
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.valueOf(C7057qE0.j((String) obj) != null);
            case 25:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                return c5911ly1.O + " " + c5911ly1.P;
            case 26:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 27:
                return Boolean.TRUE;
            case 28:
                AbstractC3806e6.c((String) obj);
                return ug2;
            default:
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                C8352v42 c8352v42 = C7548s42.l;
                InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[5];
                c8352v42.a((C5137j42) obj, Boolean.TRUE);
                return ug2;
        }
    }
}
