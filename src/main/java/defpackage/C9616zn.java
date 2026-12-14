package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: zn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9616zn extends HH0 implements InterfaceC0139Bi0 {
    public static final C9616zn Q = new C9616zn(1, 0);
    public static final C9616zn R = new C9616zn(1, 1);
    public static final C9616zn S = new C9616zn(1, 2);
    public static final C9616zn T = new C9616zn(1, 3);
    public static final C9616zn U = new C9616zn(1, 4);
    public static final C9616zn V = new C9616zn(1, 5);
    public static final C9616zn W = new C9616zn(1, 6);
    public static final C9616zn X = new C9616zn(1, 7);
    public static final C9616zn Y = new C9616zn(1, 8);
    public static final C9616zn Z = new C9616zn(1, 9);
    public static final C9616zn a0 = new C9616zn(1, 10);
    public static final C9616zn b0 = new C9616zn(1, 11);
    public static final C9616zn c0 = new C9616zn(1, 12);
    public static final C9616zn d0 = new C9616zn(1, 13);
    public static final C9616zn e0 = new C9616zn(1, 14);
    public static final C9616zn f0 = new C9616zn(1, 15);
    public static final C9616zn g0 = new C9616zn(1, 16);
    public static final C9616zn h0 = new C9616zn(1, 17);
    public static final C9616zn i0 = new C9616zn(1, 18);
    public static final C9616zn j0 = new C9616zn(1, 19);
    public static final C9616zn k0 = new C9616zn(1, 20);
    public static final C9616zn l0 = new C9616zn(1, 21);
    public static final C9616zn m0 = new C9616zn(1, 22);
    public static final C9616zn n0 = new C9616zn(1, 23);
    public static final C9616zn o0 = new C9616zn(1, 24);
    public static final C9616zn p0 = new C9616zn(1, 25);
    public static final C9616zn q0 = new C9616zn(1, 26);
    public static final C9616zn r0 = new C9616zn(1, 27);
    public static final C9616zn s0 = new C9616zn(1, 28);
    public static final C9616zn t0 = new C9616zn(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9616zn(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        CharSequence contentDescription;
        InterfaceC4174fU interfaceC4174fU = null;
        boolean z = true;
        z = true;
        int i = 0;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 1:
                ((C1617Po) obj).S0();
                return ug2;
            case 2:
                return ug2;
            case 3:
                return Long.valueOf(((Number) obj).longValue());
            case 4:
                ((JI0) obj).b();
                return ug2;
            case 5:
                return ug2;
            case 6:
                return ug2;
            case 7:
                AB1 ab1 = (AB1) obj;
                C7204qm2 c7204qm2 = AndroidCompositionLocals_androidKt.b;
                ab1.getClass();
                if (((Context) AbstractC4510gi3.o(ab1, c7204qm2)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC1633Ps.b;
                }
                InterfaceC1425Ns.a.getClass();
                return C1321Ms.c;
            case 8:
                return ug2;
            case 9:
                C1381Nh.O.f((String) obj);
                return ug2;
            case 10:
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() + ":" + entry.getValue();
            case 11:
                return AbstractC0286Ct.e((Integer) obj);
            case 12:
                return ((C5625ku) obj).b;
            case TYPE_UINT32_VALUE:
                AbstractC8084u42.g((C5137j42) obj, 0);
                return ug2;
            case TYPE_ENUM_VALUE:
                return ((C6869pY0) obj).a.group();
            case TYPE_SFIXED32_VALUE:
                FS fs = (FS) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(fs.a);
                sb.append(" (");
                return NK.h(sb, fs.b, ")");
            case 16:
                return AbstractC5868ln2.p0(18, ((C9448z91) obj).a);
            case TYPE_SINT32_VALUE:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                CharSequence text = accessibilityNodeInfo.getText();
                if ((text == null || AbstractC8011tn2.o(text)) && ((contentDescription = accessibilityNodeInfo.getContentDescription()) == null || AbstractC8011tn2.o(contentDescription))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case TYPE_SINT64_VALUE:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) obj).byteValue() & 255)}, 1));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC5030if3.f(HB.c, null, 0, new C8115uB((C6879pa2) obj, null), 3);
                return ug2;
            case 20:
                return ug2;
            case 21:
                return Boolean.valueOf(AbstractC8249ug3.a((String) obj) != null);
            case 22:
                ((Boolean) obj).booleanValue();
                return ug2;
            case 23:
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 25:
                C3040bE c3040bE = (C3040bE) obj;
                boolean z2 = c3040bE.a;
                String str = z2 ? "Maya" : "Boss";
                String strC = c3040bE.b;
                if (z2) {
                    List list = AbstractC8656wC0.a;
                    strC = AbstractC8656wC0.c(K50.b(strC), false);
                }
                return NK.g(str, ": ", AbstractC5868ln2.p0(220, strC.replace('\n', ' ')));
            case 26:
                ((Number) obj).intValue();
                return ug2;
            case 27:
                int iIntValue = ((Number) obj).intValue();
                C9203yF c9203yF = C9203yF.a;
                C9203yF.i(new C6796pG(iIntValue, i, interfaceC4174fU));
                return ug2;
            case 28:
                int iIntValue2 = ((Number) obj).intValue();
                C9203yF c9203yF2 = C9203yF.a;
                C9203yF.i(new C6796pG(iIntValue2, z ? 1 : 0, interfaceC4174fU));
                return ug2;
            default:
                int iIntValue3 = ((Number) obj).intValue();
                C9203yF c9203yF3 = C9203yF.a;
                C9203yF.i(new C6796pG(iIntValue3, 2, interfaceC4174fU));
                return ug2;
        }
    }
}
