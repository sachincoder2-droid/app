package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: bi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3169bi0 extends HH0 implements InterfaceC0139Bi0 {
    public static final C3169bi0 Q = new C3169bi0(1, 0);
    public static final C3169bi0 R = new C3169bi0(1, 1);
    public static final C3169bi0 S = new C3169bi0(1, 2);
    public static final C3169bi0 T = new C3169bi0(1, 3);
    public static final C3169bi0 U = new C3169bi0(1, 4);
    public static final C3169bi0 V = new C3169bi0(1, 5);
    public static final C3169bi0 W = new C3169bi0(1, 6);
    public static final C3169bi0 X = new C3169bi0(1, 7);
    public static final C3169bi0 Y = new C3169bi0(1, 8);
    public static final C3169bi0 Z = new C3169bi0(1, 9);
    public static final C3169bi0 a0 = new C3169bi0(1, 10);
    public static final C3169bi0 b0 = new C3169bi0(1, 11);
    public static final C3169bi0 c0 = new C3169bi0(1, 12);
    public static final C3169bi0 d0 = new C3169bi0(1, 13);
    public static final C3169bi0 e0 = new C3169bi0(1, 14);
    public static final C3169bi0 f0 = new C3169bi0(1, 15);
    public static final C3169bi0 g0 = new C3169bi0(1, 16);
    public static final C3169bi0 h0 = new C3169bi0(1, 17);
    public static final C3169bi0 i0 = new C3169bi0(1, 18);
    public static final C3169bi0 j0 = new C3169bi0(1, 19);
    public static final C3169bi0 k0 = new C3169bi0(1, 20);
    public static final C3169bi0 l0 = new C3169bi0(1, 21);
    public static final C3169bi0 m0 = new C3169bi0(1, 22);
    public static final C3169bi0 n0 = new C3169bi0(1, 23);
    public static final C3169bi0 o0 = new C3169bi0(1, 24);
    public static final C3169bi0 p0 = new C3169bi0(1, 25);
    public static final C3169bi0 q0 = new C3169bi0(1, 26);
    public static final C3169bi0 r0 = new C3169bi0(1, 27);
    public static final C3169bi0 s0 = new C3169bi0(1, 28);
    public static final C3169bi0 t0 = new C3169bi0(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3169bi0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object nu1;
        boolean z = false;
        switch (this.P) {
            case 0:
                return AbstractC6079mb1.e("`", (String) obj, "`");
            case 1:
                return Integer.valueOf(((C3971ei0) obj).c.ordinal());
            case 2:
                return ((C3971ei0) obj).b.toLowerCase(Locale.ROOT);
            case 3:
                C8201uW1 c8201uW1 = (C8201uW1) obj;
                String str = c8201uW1.b;
                return AbstractC8011tn2.o(str) ? c8201uW1.a : str;
            case 4:
                return Boolean.valueOf(AbstractC3399ca3.c((String) obj) != null);
            case 5:
                return UG2.a;
            case 6:
                return Integer.valueOf(((C3971ei0) obj).c.ordinal());
            case 7:
                return ((C3971ei0) obj).b.toLowerCase(Locale.ROOT);
            case 8:
                String str2 = (String) obj;
                C1702Qj0 c1702Qj0 = C6390nk0.a;
                try {
                    nu1 = new JSONObject(str2);
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                return Boolean.valueOf(!(nu1 instanceof NU1));
            case 9:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 10:
                C0432Ed1 c0432Ed1 = C8537vl0.b;
                return C0675Gm0.z((String) obj);
            case 11:
                return Boolean.valueOf(!AbstractC8011tn2.l((String) obj, "/", false));
            case 12:
                return ((String) obj).toLowerCase(Locale.ROOT);
            case TYPE_UINT32_VALUE:
                return AbstractC5868ln2.s0((String) obj).toString();
            case TYPE_ENUM_VALUE:
                return Boolean.valueOf(((String) obj).length() > 0);
            case TYPE_SFIXED32_VALUE:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 16:
                File file = (File) obj;
                if (!AbstractC2894ag3.b(file.getName(), ".git")) {
                    Set set = C3186bm0.b;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        z = true;
                    } else {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            if (AbstractC2894ag3.b(file.getName(), (String) it.next())) {
                            }
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case TYPE_SINT32_VALUE:
                return Boolean.valueOf(!AbstractC2894ag3.b(((File) obj).getName(), ".git"));
            case TYPE_SINT64_VALUE:
                return ((C2646Zl0) obj).a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return UG2.a;
            case 20:
                InterfaceC2990b30.e0((InterfaceC2990b30) obj, C8427vM.g, 0L, 0L, 0.0f, null, 126);
                return UG2.a;
            case 21:
                return ((C7069qH0) obj).b;
            case 22:
                return String.valueOf(((EnumC0783Hn0) obj).O);
            case 23:
                ((Number) obj).intValue();
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 25:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 26:
                return UG2.a;
            case 27:
                return UG2.a;
            case 28:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                AbstractC6885pb3.k(interfaceC2990b30, 1.0f, 1.0f, 76.0f, 76.0f, 6.0f, C0247Cj0.V);
                AbstractC6885pb3.k(interfaceC2990b30, 7.0f, 7.0f, 64.0f, 64.0f, 3.0f, C0247Cj0.W);
                long j = C0247Cj0.X;
                AbstractC6885pb3.m(interfaceC2990b30, 11.0f, 11.0f, 5.0f, j);
                AbstractC6885pb3.m(interfaceC2990b30, 67.0f, 11.0f, 5.0f, j);
                AbstractC6885pb3.m(interfaceC2990b30, 11.0f, 67.0f, 5.0f, j);
                AbstractC6885pb3.m(interfaceC2990b30, 67.0f, 67.0f, 5.0f, j);
                interfaceC2990b30.G(C0247Cj0.S, 12.0f, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(39.0f, 39.0f), 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(1.5f, 0.0f, 0, 0, null, 30), null, 3);
                AbstractC6885pb3.m(interfaceC2990b30, 39.0f, 39.0f, 4.0f, C0247Cj0.Y);
                long j2 = C0247Cj0.Z;
                AbstractC6885pb3.m(interfaceC2990b30, 31.0f, 35.0f, 4.0f, j2);
                AbstractC6885pb3.l(interfaceC2990b30, 47.0f, 35.0f);
                AbstractC6885pb3.l(interfaceC2990b30, 35.0f, 46.0f);
                AbstractC6885pb3.m(interfaceC2990b30, 44.0f, 46.0f, 4.0f, j2);
                AbstractC6885pb3.m(interfaceC2990b30, 39.0f, 62.0f, 5.0f, C0247Cj0.b0);
                return UG2.a;
            default:
                return UG2.a;
        }
    }
}
