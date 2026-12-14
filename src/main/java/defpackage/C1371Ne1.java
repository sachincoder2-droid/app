package defpackage;

import android.net.Uri;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;

/* JADX INFO: renamed from: Ne1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1371Ne1 extends HH0 implements InterfaceC0139Bi0 {
    public static final C1371Ne1 Q = new C1371Ne1(1, 0);
    public static final C1371Ne1 R = new C1371Ne1(1, 1);
    public static final C1371Ne1 S = new C1371Ne1(1, 2);
    public static final C1371Ne1 T = new C1371Ne1(1, 3);
    public static final C1371Ne1 U = new C1371Ne1(1, 4);
    public static final C1371Ne1 V = new C1371Ne1(1, 5);
    public static final C1371Ne1 W = new C1371Ne1(1, 6);
    public static final C1371Ne1 X = new C1371Ne1(1, 7);
    public static final C1371Ne1 Y = new C1371Ne1(1, 8);
    public static final C1371Ne1 Z = new C1371Ne1(1, 9);
    public static final C1371Ne1 a0 = new C1371Ne1(1, 10);
    public static final C1371Ne1 b0 = new C1371Ne1(1, 11);
    public static final C1371Ne1 c0 = new C1371Ne1(1, 12);
    public static final C1371Ne1 d0 = new C1371Ne1(1, 13);
    public static final C1371Ne1 e0 = new C1371Ne1(1, 14);
    public static final C1371Ne1 f0 = new C1371Ne1(1, 15);
    public static final C1371Ne1 g0 = new C1371Ne1(1, 16);
    public static final C1371Ne1 h0 = new C1371Ne1(1, 17);
    public static final C1371Ne1 i0 = new C1371Ne1(1, 18);
    public static final C1371Ne1 j0 = new C1371Ne1(1, 19);
    public static final C1371Ne1 k0 = new C1371Ne1(1, 20);
    public static final C1371Ne1 l0 = new C1371Ne1(1, 21);
    public static final C1371Ne1 m0 = new C1371Ne1(1, 22);
    public static final C1371Ne1 n0 = new C1371Ne1(1, 23);
    public static final C1371Ne1 o0 = new C1371Ne1(1, 24);
    public static final C1371Ne1 p0 = new C1371Ne1(1, 25);
    public static final C1371Ne1 q0 = new C1371Ne1(1, 26);
    public static final C1371Ne1 r0 = new C1371Ne1(1, 27);
    public static final C1371Ne1 s0 = new C1371Ne1(1, 28);
    public static final C1371Ne1 t0 = new C1371Ne1(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1371Ne1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String strJ;
        String strConcat;
        String str;
        boolean z = false;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                AbstractC8070u13.b((String) obj);
                return Boolean.TRUE;
            case 1:
                C7443rg1 c7443rg1 = (C7443rg1) obj;
                int i = c7443rg1.a;
                if (i == 0) {
                    strJ = "default";
                } else if (i == 1) {
                    strJ = "mic";
                } else if (i == 4) {
                    strJ = "voice_call";
                } else if (i == 5) {
                    strJ = "camcorder";
                } else if (i == 6) {
                    strJ = "voice_recognition";
                } else if (i == 7) {
                    strJ = "voice_communication";
                } else if (i == 9) {
                    strJ = "unprocessed";
                } else if (i == 10) {
                    strJ = "voice_performance";
                } else if (i != 1997) {
                    strJ = i != 1999 ? AbstractC6494o8.j("src", i) : "hotword";
                } else {
                    strJ = "echo_reference";
                }
                String str2 = c7443rg1.c;
                if (str2 == null || (strConcat = "=ours:".concat(str2)) == null) {
                    strConcat = "";
                }
                return NK.g(strJ, strConcat, AbstractC2894ag3.b(c7443rg1.d, Boolean.TRUE) ? "(silenced)" : "");
            case 2:
                E5 e5 = (E5) obj;
                int iC = AbstractC0094Ax.C(e5.c);
                if (iC == 1) {
                    str = "current";
                } else if (iC != 2) {
                    str = iC != 3 ? "pending" : "failed";
                } else {
                    str = "done";
                }
                StringBuilder sb = new StringBuilder();
                AbstractC0094Ax.s(e5.a, ". [", str, "] ", sb);
                sb.append(e5.b);
                return sb.toString();
            case 3:
                return ((E5) obj).b;
            case 4:
                return "- ".concat((String) obj);
            case 5:
                C3165bh1 c3165bh1 = (C3165bh1) obj;
                String str3 = c3165bh1.d ? "✅" : "❌";
                String strP0 = AbstractC5868ln2.p0(80, c3165bh1.e.replace('\n', ' '));
                StringBuilder sb2 = new StringBuilder("#");
                sb2.append(c3165bh1.a);
                sb2.append(" ");
                AbstractC0707Gu0.p(sb2, c3165bh1.b, " -> ", str3, " ");
                sb2.append(strP0);
                return sb2.toString();
            case 6:
                AbstractC8084u42.h((C5137j42) obj);
                return ug2;
            case 7:
                return Boolean.TRUE;
            case 8:
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                ((C5137j42) obj).f(C7548s42.r, ug2);
                return ug2;
            case 9:
                return ug2;
            case 10:
                return ug2;
            case 11:
                return AbstractC1329Mu.h("https://music.youtube.com/search?q=", Uri.encode((String) obj));
            case 12:
                return AbstractC1329Mu.h("https://music.youtube.com/search?q=", Uri.encode((String) obj));
            case TYPE_UINT32_VALUE:
                return AbstractC1329Mu.h("spotify:search:", Uri.encode((String) obj));
            case TYPE_ENUM_VALUE:
                return AbstractC1329Mu.h("https://open.spotify.com/search/", Uri.encode((String) obj));
            case TYPE_SFIXED32_VALUE:
                return AbstractC1329Mu.h("https://gaana.com/search/", Uri.encode((String) obj));
            case 16:
                return AbstractC1329Mu.h("https://gaana.com/search/", Uri.encode((String) obj));
            case TYPE_SINT32_VALUE:
                return AbstractC1329Mu.h("https://www.youtube.com/results?search_query=", Uri.encode((String) obj));
            case TYPE_SINT64_VALUE:
                return AbstractC1329Mu.h("https://www.youtube.com/results?search_query=", Uri.encode((String) obj));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Map.Entry entry = (Map.Entry) obj;
                Object value = entry.getValue();
                return AbstractC1329Mu.i(((C3066bK1) entry.getKey()).a, " = ", value instanceof byte[] ? AbstractC0450Ei.D((byte[]) value, ", ", "[", "]", null, 56) : String.valueOf(entry.getValue()), new StringBuilder("  "));
            case 20:
                return Boolean.valueOf(AbstractC6392nk2.n((String) obj, AbstractC6392nk2.l0) == 2);
            case 21:
                return new C2338Wm0(AbstractC3702dh3.a(2));
            case 22:
                return new C2338Wm0(AbstractC3702dh3.a(2));
            case 23:
                return new C2338Wm0(AbstractC3702dh3.a(2));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return AbstractC5868ln2.s0((String) obj).toString();
            case 25:
                String str4 = (String) obj;
                if (str4.length() >= 3) {
                    for (int i2 = 0; i2 < str4.length(); i2++) {
                        char cCharAt = str4.charAt(i2);
                        if (!Qg3.j(cCharAt)) {
                            QD qd = new QD((char) 55296, (char) 57343);
                            if (AbstractC2894ag3.c(55296, cCharAt) > 0 || AbstractC2894ag3.c(cCharAt, qd.P) > 0) {
                            }
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 26:
                return ((C8270ul1) obj).b;
            case 27:
                return ((C8270ul1) obj).c;
            case 28:
                return ((C8270ul1) obj).c;
            default:
                return ((C8270ul1) obj).b;
        }
    }
}
