package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* JADX INFO: renamed from: sZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7677sZ1 extends HH0 implements InterfaceC0139Bi0 {
    public static final C7677sZ1 Q = new C7677sZ1(1, 0);
    public static final C7677sZ1 R = new C7677sZ1(1, 1);
    public static final C7677sZ1 S = new C7677sZ1(1, 2);
    public static final C7677sZ1 T = new C7677sZ1(1, 3);
    public static final C7677sZ1 U = new C7677sZ1(1, 4);
    public static final C7677sZ1 V = new C7677sZ1(1, 5);
    public static final C7677sZ1 W = new C7677sZ1(1, 6);
    public static final C7677sZ1 X = new C7677sZ1(1, 7);
    public static final C7677sZ1 Y = new C7677sZ1(1, 8);
    public static final C7677sZ1 Z = new C7677sZ1(1, 9);
    public static final C7677sZ1 a0 = new C7677sZ1(1, 10);
    public static final C7677sZ1 b0 = new C7677sZ1(1, 11);
    public static final C7677sZ1 c0 = new C7677sZ1(1, 12);
    public static final C7677sZ1 d0 = new C7677sZ1(1, 13);
    public static final C7677sZ1 e0 = new C7677sZ1(1, 14);
    public static final C7677sZ1 f0 = new C7677sZ1(1, 15);
    public static final C7677sZ1 g0 = new C7677sZ1(1, 16);
    public static final C7677sZ1 h0 = new C7677sZ1(1, 17);
    public static final C7677sZ1 i0 = new C7677sZ1(1, 18);
    public static final C7677sZ1 j0 = new C7677sZ1(1, 19);
    public static final C7677sZ1 k0 = new C7677sZ1(1, 20);
    public static final C7677sZ1 l0 = new C7677sZ1(1, 21);
    public static final C7677sZ1 m0 = new C7677sZ1(1, 22);
    public static final C7677sZ1 n0 = new C7677sZ1(1, 23);
    public static final C7677sZ1 o0 = new C7677sZ1(1, 24);
    public static final C7677sZ1 p0 = new C7677sZ1(1, 25);
    public static final C7677sZ1 q0 = new C7677sZ1(1, 26);
    public static final C7677sZ1 r0 = new C7677sZ1(1, 27);
    public static final C7677sZ1 s0 = new C7677sZ1(1, 28);
    public static final C7677sZ1 t0 = new C7677sZ1(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7677sZ1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Integer num;
        C7677sZ1 c7677sZ1 = t0;
        switch (this.P) {
            case 0:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 1:
                return C7409rZ1.a((C7409rZ1) obj, 0L, 0L, 0L, 0, "cancelled", 0L, 0L, 0L, false, false, 0, 0, 126207);
            case 2:
                return C7409rZ1.a((C7409rZ1) obj, 0L, 0L, 0L, 0, null, 0L, 0L, 0L, false, true, 0, 0, 114687);
            case 3:
                return Boolean.valueOf(((OY1) obj) == OY1.P);
            case 4:
                C0223Cd0 c0223Cd0 = (C0223Cd0) obj;
                String strQ = AbstractC6552oM.Q(c0223Cd0.c, ", ", null, null, null, 62);
                StringBuilder sb = new StringBuilder("Q: ");
                sb.append(c0223Cd0.a);
                sb.append("\n");
                return AbstractC1329Mu.i(c0223Cd0.b, "\nSources: ", strQ, sb);
            case 5:
                return ((P12) obj).c;
            case 6:
                return Integer.valueOf(((N02) obj).b);
            case 7:
                return Integer.valueOf(((N02) obj).c.b());
            case 8:
                return Long.valueOf(((S02) obj).b.c());
            case 9:
                return Integer.valueOf(((S02) obj).a);
            case 10:
                return Long.valueOf(((S02) obj).b.c());
            case 11:
                return Integer.valueOf(-((S02) obj).a);
            case 12:
                return new X02(((Number) obj).intValue());
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(!AbstractC9301yc3.f(((C9489zJ1) obj).i, 2));
            case TYPE_ENUM_VALUE:
                C0512Ex1 c0512Ex1 = (C0512Ex1) obj;
                return c0512Ex1.a + ":" + c0512Ex1.b + ":" + c0512Ex1.c + ":" + c0512Ex1.d + ":" + c0512Ex1.e;
            case TYPE_SFIXED32_VALUE:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 16:
                C5127j22 c5127j22 = (C5127j22) obj;
                StringBuilder sbB = AbstractC2868ab2.b("(?<![A-Za-z0-9_])", Pattern.quote(c5127j22.a), "[");
                sbB.append(c5127j22.c);
                sbB.append("]{");
                return AbstractC3708dj.l(sbB, c5127j22.b, ",}");
            case TYPE_SINT32_VALUE:
                C6869pY0 c6869pY0 = (C6869pY0) obj;
                List list = C5663l22.a;
                String strGroup = c6869pY0.a.group();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : C5663l22.a) {
                    if (AbstractC8011tn2.u(strGroup, ((C5127j22) obj2).a, false)) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((C5127j22) it.next()).a.length());
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((C5127j22) it.next()).a.length());
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    num = numValueOf;
                } else {
                    num = null;
                }
                return new C4593h22(c6869pY0.b().O + (num != null ? num.intValue() : 0), "••••••••", c6869pY0.b().P + 1);
            case TYPE_SINT64_VALUE:
                return Z42.n(new HE2(LQ1.c(C5663l22.b, (String) obj), h0));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C6869pY0 c6869pY1 = (C6869pY0) obj;
                return new C4593h22(c6869pY1.b().O + 3, "••••••••", c6869pY1.b().P + 1);
            case 20:
                return Z42.n(new HE2(LQ1.c(C5663l22.c, (String) obj), j0));
            case 21:
                return Z42.n(Z42.k(LQ1.c(C5663l22.d, (String) obj), new C7949ta1(c7677sZ1)));
            case 22:
                return Z42.n(Z42.k(LQ1.c(C5663l22.e, (String) obj), new C7949ta1(c7677sZ1)));
            case 23:
                return Z42.n(Z42.k(LQ1.c(C5663l22.f, (String) obj), new C7949ta1(c7677sZ1)));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.valueOf(!C5663l22.b((String) obj));
            case 25:
                List list2 = C5663l22.a;
                return Z42.n(Z42.k(LQ1.c(C5663l22.g, (String) obj), new C7949ta1(o0)));
            case 26:
                return C5663l22.a(C5663l22.h, (String) obj);
            case 27:
                return C5663l22.a(C5663l22.i, (String) obj);
            case 28:
                return C5663l22.a(C5663l22.j, (String) obj);
            default:
                return Boolean.TRUE;
        }
    }
}
