package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: k22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5395k22 extends HH0 implements InterfaceC0139Bi0 {
    public static final C5395k22 Q = new C5395k22(1, 0);
    public static final C5395k22 R = new C5395k22(1, 1);
    public static final C5395k22 S = new C5395k22(1, 2);
    public static final C5395k22 T = new C5395k22(1, 3);
    public static final C5395k22 U = new C5395k22(1, 4);
    public static final C5395k22 V = new C5395k22(1, 5);
    public static final C5395k22 W = new C5395k22(1, 6);
    public static final C5395k22 X = new C5395k22(1, 7);
    public static final C5395k22 Y = new C5395k22(1, 8);
    public static final C5395k22 Z = new C5395k22(1, 9);
    public static final C5395k22 a0 = new C5395k22(1, 10);
    public static final C5395k22 b0 = new C5395k22(1, 11);
    public static final C5395k22 c0 = new C5395k22(1, 12);
    public static final C5395k22 d0 = new C5395k22(1, 13);
    public static final C5395k22 e0 = new C5395k22(1, 14);
    public static final C5395k22 f0 = new C5395k22(1, 15);
    public static final C5395k22 g0 = new C5395k22(1, 16);
    public static final C5395k22 h0 = new C5395k22(1, 17);
    public static final C5395k22 i0 = new C5395k22(1, 18);
    public static final C5395k22 j0 = new C5395k22(1, 19);
    public static final C5395k22 k0 = new C5395k22(1, 20);
    public static final C5395k22 l0 = new C5395k22(1, 21);
    public static final C5395k22 m0 = new C5395k22(1, 22);
    public static final C5395k22 n0 = new C5395k22(1, 23);
    public static final C5395k22 o0 = new C5395k22(1, 24);
    public static final C5395k22 p0 = new C5395k22(1, 25);
    public static final C5395k22 q0 = new C5395k22(1, 26);
    public static final C5395k22 r0 = new C5395k22(1, 27);
    public static final C5395k22 s0 = new C5395k22(1, 28);
    public static final C5395k22 t0 = new C5395k22(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5395k22(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object nu1;
        String str;
        String strJ = "private/local address - check nahi kiya";
        switch (this.P) {
            case 0:
                C6869pY0 c6869pY0 = (C6869pY0) obj;
                JX0 jx0E = c6869pY0.c.e(2);
                if (jx0E == null) {
                    return null;
                }
                List list = C5663l22.a;
                if (!C5663l22.c((String) ((C6333nY0) c6869pY0.a()).get(1)) || C5663l22.b(jx0E.a)) {
                    return null;
                }
                ZB0 zb0 = jx0E.b;
                return new C4593h22(zb0.O, "••••••••", zb0.P + 1);
            case 1:
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                C8352v42 c8352v42 = C7548s42.e;
                UG2 ug2 = UG2.a;
                ((C5137j42) obj).f(c8352v42, ug2);
                return ug2;
            case 2:
                long j = ((C1935Sp1) obj).a;
                return R73.g(j) ? new C0118Bd(C1935Sp1.e(j), C1935Sp1.f(j)) : AbstractC6472o32.a;
            case 3:
                C0118Bd c0118Bd = (C0118Bd) obj;
                return new C1935Sp1(R73.a(c0118Bd.a, c0118Bd.b));
            case 4:
                return new C9151y32(((Number) obj).longValue());
            case 5:
                ON0 on0 = (ON0) obj;
                int i = on0.b;
                if (i != -1) {
                    strJ = i != 0 ? AbstractC6494o8.j("HTTP ", i) : "no response";
                }
                return AbstractC1329Mu.j(new StringBuilder(), on0.a, " (", strJ, ")");
            case 6:
                ON0 on1 = (ON0) obj;
                int i2 = on1.b;
                if (i2 != -1) {
                    strJ = i2 != 0 ? AbstractC6494o8.j("HTTP ", i2) : "no response";
                }
                return AbstractC1329Mu.j(new StringBuilder(), on1.a, " (", strJ, ")");
            case 7:
                return ((X42) obj).iterator();
            case 8:
            case 9:
                return obj;
            case 10:
                return Boolean.valueOf(obj == null);
            case 11:
                return (CharSequence) ((C5911ly1) obj).O;
            case 12:
                return (CharSequence) ((C5911ly1) obj).P;
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(AbstractC3707di3.a((String) obj) != null);
            case TYPE_ENUM_VALUE:
                C4178fV c4178fV = (C4178fV) obj;
                Context context = MayaApplication.O;
                Context context2 = MayaApplication.O;
                C3809e62 c3809e62 = S72.g;
                try {
                    nu1 = AbstractC3707di3.f(context2);
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                C3179bk1 c3179bk1 = (C3179bk1) (nu1 instanceof NU1 ? null : nu1);
                C3809e62 c3809e63 = S72.g;
                try {
                    File file = AbstractC3806e6.a;
                    String simpleName = C4178fV.class.getSimpleName();
                    if (c3179bk1 != null) {
                        str = "mirror n=" + c3179bk1.a().size();
                    } else {
                        str = "shadow";
                    }
                    AbstractC3806e6.c("SETTINGS datastore corrupt (" + simpleName + ") — rebuilt from " + str + " why=" + AbstractC3707di3.e(c4178fV));
                    break;
                } catch (Throwable unused) {
                }
                return c3179bk1 == null ? K82.b(context2) : c3179bk1;
            case TYPE_SFIXED32_VALUE:
                return UG2.a;
            case 16:
                return Boolean.FALSE;
            case TYPE_SINT32_VALUE:
                C2399Xb1 c2399Xb1 = (C2399Xb1) obj;
                int i3 = c2399Xb1.a;
                String str2 = i3 == 1 ? "month" : "months";
                StringBuilder sb = new StringBuilder("₹");
                AbstractC0094Ax.x(sb, c2399Xb1.b, " for ", i3, " ");
                sb.append(str2);
                return sb.toString();
            case TYPE_SINT64_VALUE:
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C2608Zb2 c2608Zb2 = (C2608Zb2) obj;
                return "- " + c2608Zb2.a + ": " + c2608Zb2.b;
            case 20:
                C2608Zb2 c2608Zb3 = (C2608Zb2) obj;
                return "- " + c2608Zb3.a + (!c2608Zb3.f ? " (off)" : "") + ": " + c2608Zb3.b;
            case 21:
                return Boolean.valueOf(AbstractC3436ci0.a((String) obj));
            case 22:
                return C5286jd2.a((C5286jd2) obj, null, null, null, null, null, null, false, 0, false, null, null, null, 0L, 31743);
            case 23:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((C2562Yq0) obj).b;
            case 25:
                return ((C5020id2) obj).d;
            case 26:
                return ((C5020id2) ((C5911ly1) obj).P).d;
            case 27:
                ((Boolean) obj).booleanValue();
                return UG2.a;
            case 28:
                return Boolean.valueOf(AbstractC5386k03.c((String) obj) != null);
            default:
                return AbstractC9320yg2.a(((Number) obj).intValue());
        }
    }
}
