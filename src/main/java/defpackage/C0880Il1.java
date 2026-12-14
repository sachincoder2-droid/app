package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Il1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0880Il1 extends HH0 implements InterfaceC0139Bi0 {
    public static final C0880Il1 Q = new C0880Il1(1, 0);
    public static final C0880Il1 R = new C0880Il1(1, 1);
    public static final C0880Il1 S = new C0880Il1(1, 2);
    public static final C0880Il1 T = new C0880Il1(1, 3);
    public static final C0880Il1 U = new C0880Il1(1, 4);
    public static final C0880Il1 V = new C0880Il1(1, 5);
    public static final C0880Il1 W = new C0880Il1(1, 6);
    public static final C0880Il1 X = new C0880Il1(1, 7);
    public static final C0880Il1 Y = new C0880Il1(1, 8);
    public static final C0880Il1 Z = new C0880Il1(1, 9);
    public static final C0880Il1 a0 = new C0880Il1(1, 10);
    public static final C0880Il1 b0 = new C0880Il1(1, 11);
    public static final C0880Il1 c0 = new C0880Il1(1, 12);
    public static final C0880Il1 d0 = new C0880Il1(1, 13);
    public static final C0880Il1 e0 = new C0880Il1(1, 14);
    public static final C0880Il1 f0 = new C0880Il1(1, 15);
    public static final C0880Il1 g0 = new C0880Il1(1, 16);
    public static final C0880Il1 h0 = new C0880Il1(1, 17);
    public static final C0880Il1 i0 = new C0880Il1(1, 18);
    public static final C0880Il1 j0 = new C0880Il1(1, 19);
    public static final C0880Il1 k0 = new C0880Il1(1, 20);
    public static final C0880Il1 l0 = new C0880Il1(1, 21);
    public static final C0880Il1 m0 = new C0880Il1(1, 22);
    public static final C0880Il1 n0 = new C0880Il1(1, 23);
    public static final C0880Il1 o0 = new C0880Il1(1, 24);
    public static final C0880Il1 p0 = new C0880Il1(1, 25);
    public static final C0880Il1 q0 = new C0880Il1(1, 26);
    public static final C0880Il1 r0 = new C0880Il1(1, 27);
    public static final C0880Il1 s0 = new C0880Il1(1, 28);
    public static final C0880Il1 t0 = new C0880Il1(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0880Il1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = false;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 1:
                Context context = (Context) obj;
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 2:
                AbstractC2439Xl1 abstractC2439Xl1 = (AbstractC2439Xl1) obj;
                C2647Zl1 c2647Zl1 = abstractC2439Xl1.P;
                if (c2647Zl1 == null || c2647Zl1.Y != abstractC2439Xl1.U) {
                    return null;
                }
                return c2647Zl1;
            case 3:
                AbstractC2439Xl1 abstractC2439Xl2 = (AbstractC2439Xl1) obj;
                C2647Zl1 c2647Zl2 = abstractC2439Xl2.P;
                if (c2647Zl2 == null || c2647Zl2.Y != abstractC2439Xl2.U) {
                    return null;
                }
                return c2647Zl2;
            case 4:
                return ((AbstractC2439Xl1) obj).P;
            case 5:
                AbstractC2439Xl1 abstractC2439Xl3 = (AbstractC2439Xl1) obj;
                if (!(abstractC2439Xl3 instanceof C2647Zl1)) {
                    return null;
                }
                C2647Zl1 c2647Zl3 = (C2647Zl1) abstractC2439Xl3;
                return c2647Zl3.j(c2647Zl3.Y, true);
            case 6:
                return ((C1192Ll1) obj).T;
            case 7:
                return AbstractC3545d70.a(Ea3.h(700, 0, null, 6), 2);
            case 8:
                return AbstractC3545d70.b(Ea3.h(700, 0, null, 6), 2);
            case 9:
                AbstractC8084u42.g((C5137j42) obj, 4);
                return ug2;
            case 10:
                return Boolean.TRUE;
            case 11:
                String message = ((Throwable) obj).getMessage();
                return message == null ? "" : message;
            case 12:
                InterfaceC1339Mw1 interfaceC1339Mw1 = ((AbstractC0472En1) obj).s0;
                if (interfaceC1339Mw1 != null) {
                    interfaceC1339Mw1.invalidate();
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) obj;
                if (abstractC0472En1.D()) {
                    C7073qI0 c7073qI0 = abstractC0472En1.o0;
                    if (c7073qI0 == null) {
                        abstractC0472En1.w1(true);
                    } else {
                        C7073qI0 c7073qI1 = AbstractC0472En1.v0;
                        c7073qI1.getClass();
                        c7073qI1.a = c7073qI0.a;
                        c7073qI1.b = c7073qI0.b;
                        c7073qI1.c = c7073qI0.c;
                        c7073qI1.d = c7073qI0.d;
                        c7073qI1.e = c7073qI0.e;
                        c7073qI1.f = c7073qI0.f;
                        c7073qI1.g = c7073qI0.g;
                        c7073qI1.h = c7073qI0.h;
                        c7073qI1.i = c7073qI0.i;
                        abstractC0472En1.w1(true);
                        if (c7073qI1.a != c7073qI0.a || c7073qI1.b != c7073qI0.b || c7073qI1.c != c7073qI0.c || c7073qI1.d != c7073qI0.d || c7073qI1.e != c7073qI0.e || c7073qI1.f != c7073qI0.f || c7073qI1.g != c7073qI0.g || c7073qI1.h != c7073qI0.h || !BE2.a(c7073qI1.i, c7073qI0.i)) {
                            HI0 hi0 = abstractC0472En1.Z;
                            OI0 oi0 = hi0.l0;
                            if (oi0.n > 0) {
                                if (oi0.m || oi0.l) {
                                    hi0.T(false);
                                }
                                oi0.r.F0();
                            }
                            InterfaceC1443Nw1 interfaceC1443Nw1 = hi0.W;
                            if (interfaceC1443Nw1 != null) {
                                C6608oa c6608oa = (C6608oa) interfaceC1443Nw1;
                                ((C8266uk1) c6608oa.y0.e.P).c(hi0);
                                hi0.t0 = true;
                                c6608oa.B(null);
                            }
                        }
                    }
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isEditable() && accessibilityNodeInfo.isEnabled()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case TYPE_SFIXED32_VALUE:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 16:
                Map.Entry entry = (Map.Entry) obj;
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Set set = C8018tp1.a;
                return NK.g(AbstractC8011tn2.r(URLEncoder.encode(str, "UTF-8"), "+", "%20", false), "=", AbstractC8011tn2.r(URLEncoder.encode(str2, "UTF-8"), "+", "%20", false));
            case TYPE_SINT32_VALUE:
                C0480Ep1 c0480Ep1 = (C0480Ep1) obj;
                if (c0480Ep1.D()) {
                    c0480Ep1.O.O();
                }
                return ug2;
            case TYPE_SINT64_VALUE:
                C0464El1 c0464El1 = (C0464El1) obj;
                Map map = C5619ks1.a;
                return Boolean.valueOf(c0464El1.a(C5619ks1.d("neutral", c0464El1.c)));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(((C0464El1) obj).a("neutral"));
            case 20:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 21:
                ((Number) obj).longValue();
                return ug2;
            case 22:
                ((Number) obj).longValue();
                return ug2;
            case 23:
                return Boolean.FALSE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.FALSE;
            case 25:
                return Boolean.FALSE;
            case 26:
                return ((JSONObject) obj).getString("name");
            case 27:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 28:
                return new C0554Fi(((C6163mu1) obj).c, 1);
            default:
                return new C0554Fi(((C5895lu1) obj).f, 1);
        }
    }
}
