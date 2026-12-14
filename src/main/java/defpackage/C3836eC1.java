package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;

/* JADX INFO: renamed from: eC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3836eC1 extends HH0 implements InterfaceC0139Bi0 {
    public static final C3836eC1 Q = new C3836eC1(1, 0);
    public static final C3836eC1 R = new C3836eC1(1, 1);
    public static final C3836eC1 S = new C3836eC1(1, 2);
    public static final C3836eC1 T = new C3836eC1(1, 3);
    public static final C3836eC1 U = new C3836eC1(1, 4);
    public static final C3836eC1 V = new C3836eC1(1, 5);
    public static final C3836eC1 W = new C3836eC1(1, 6);
    public static final C3836eC1 X = new C3836eC1(1, 7);
    public static final C3836eC1 Y = new C3836eC1(1, 8);
    public static final C3836eC1 Z = new C3836eC1(1, 9);
    public static final C3836eC1 a0 = new C3836eC1(1, 10);
    public static final C3836eC1 b0 = new C3836eC1(1, 11);
    public static final C3836eC1 c0 = new C3836eC1(1, 12);
    public static final C3836eC1 d0 = new C3836eC1(1, 13);
    public static final C3836eC1 e0 = new C3836eC1(1, 14);
    public static final C3836eC1 f0 = new C3836eC1(1, 15);
    public static final C3836eC1 g0 = new C3836eC1(1, 16);
    public static final C3836eC1 h0 = new C3836eC1(1, 17);
    public static final C3836eC1 i0 = new C3836eC1(1, 18);
    public static final C3836eC1 j0 = new C3836eC1(1, 19);
    public static final C3836eC1 k0 = new C3836eC1(1, 20);
    public static final C3836eC1 l0 = new C3836eC1(1, 21);
    public static final C3836eC1 m0 = new C3836eC1(1, 22);
    public static final C3836eC1 n0 = new C3836eC1(1, 23);
    public static final C3836eC1 o0 = new C3836eC1(1, 24);
    public static final C3836eC1 p0 = new C3836eC1(1, 25);
    public static final C3836eC1 q0 = new C3836eC1(1, 26);
    public static final C3836eC1 r0 = new C3836eC1(1, 27);
    public static final C3836eC1 s0 = new C3836eC1(1, 28);
    public static final C3836eC1 t0 = new C3836eC1(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3836eC1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 1:
                return Boolean.valueOf(!((Boolean) obj).booleanValue());
            case 2:
                return ((FS) obj).a;
            case 3:
                FS fs = (FS) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(fs.a);
                sb.append(" (");
                return NK.h(sb, fs.b, ")");
            case 4:
                FS fs2 = (FS) ((C5911ly1) obj).O;
                return NK.g(fs2.a, ": ", fs2.b);
            case 5:
                return ((FS) obj).a;
            case 6:
                return ((FS) obj).a;
            case 7:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 8:
                return ((EnumC7877tI1) obj).name().toLowerCase(Locale.ROOT);
            case 9:
                FS fs3 = (FS) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fs3.a);
                sb2.append(" (");
                return NK.h(sb2, fs3.b, ")");
            case 10:
                return Boolean.valueOf(((RG2) obj) == RG2.P);
            case 11:
                return ((C0854If) obj).b;
            case 12:
                return ((C0854If) obj).b;
            case TYPE_UINT32_VALUE:
                C7321rD1 c7321rD1 = (C7321rD1) obj;
                C7857tD1 c7857tD1 = c7321rD1.a;
                String str = c7857tD1.b;
                List list = c7321rD1.b;
                int size = list.size();
                String str2 = list.size() == 1 ? "" : "s";
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(" ko ");
                sb3.append(size);
                sb3.append(" photo");
                sb3.append(str2);
                sb3.append(" (WhatsApp: '");
                return NK.h(sb3, c7857tD1.c, "')");
            case TYPE_ENUM_VALUE:
                return ((C6786pD1) obj).b;
            case TYPE_SFIXED32_VALUE:
                C7321rD1 c7321rD2 = (C7321rD1) obj;
                return NK.g(c7321rD2.a.c, "=", AbstractC6552oM.Q(c7321rD2.b, "|", null, null, e0, 30));
            case 16:
                C7321rD1 c7321rD3 = (C7321rD1) obj;
                return AbstractC6494o8.k(c7321rD3.a.b, c7321rD3.b.size(), " ko ");
            case TYPE_SINT32_VALUE:
                return new C2338Wm0(AbstractC3702dh3.a(3));
            case TYPE_SINT64_VALUE:
                return ((AccessibilityNodeInfo) obj).getParent();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ug2;
            case 20:
                int iIntValue = ((Number) obj).intValue();
                List list2 = KH1.a;
                return KH1.p("play.stats", iIntValue, new C5911ly1[0]);
            case 21:
                return Long.valueOf(((E00) obj).d);
            case 22:
                return Long.valueOf(((E00) obj).e);
            case 23:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AbstractC5030if3.f(XF.b, null, 0, new JF(((Number) obj).intValue(), null), 3);
                return ug2;
            case 25:
                return Boolean.valueOf(AbstractC3409cc3.a((String) obj) != null);
            case 26:
                ED0 ed0 = (ED0) obj;
                return AbstractC6642og3.f(ed0.d.b, ed0.e);
            case 27:
                ED0 ed1 = (ED0) obj;
                return AbstractC6642og3.f(ed1.d.b, ed1.e);
            case 28:
                return ((C3971ei0) obj).b;
            default:
                C3971ei0 c3971ei0 = (C3971ei0) obj;
                String str3 = c3971ei0.b;
                return AbstractC8011tn2.o(str3) ? c3971ei0.a : str3;
        }
    }
}
