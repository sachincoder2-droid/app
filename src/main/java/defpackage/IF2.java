package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class IF2 extends HH0 implements InterfaceC0139Bi0 {
    public static final IF2 Q = new IF2(1, 0);
    public static final IF2 R = new IF2(1, 1);
    public static final IF2 S = new IF2(1, 2);
    public static final IF2 T = new IF2(1, 3);
    public static final IF2 U = new IF2(1, 4);
    public static final IF2 V = new IF2(1, 5);
    public static final IF2 W = new IF2(1, 6);
    public static final IF2 X = new IF2(1, 7);
    public static final IF2 Y = new IF2(1, 8);
    public static final IF2 Z = new IF2(1, 9);
    public static final IF2 a0 = new IF2(1, 10);
    public static final IF2 b0 = new IF2(1, 11);
    public static final IF2 c0 = new IF2(1, 12);
    public static final IF2 d0 = new IF2(1, 13);
    public static final IF2 e0 = new IF2(1, 14);
    public static final IF2 f0 = new IF2(1, 15);
    public static final IF2 g0 = new IF2(1, 16);
    public static final IF2 h0 = new IF2(1, 17);
    public static final IF2 i0 = new IF2(1, 18);
    public static final IF2 j0 = new IF2(1, 19);
    public static final IF2 k0 = new IF2(1, 20);
    public static final IF2 l0 = new IF2(1, 21);
    public static final IF2 m0 = new IF2(1, 22);
    public static final IF2 n0 = new IF2(1, 23);
    public static final IF2 o0 = new IF2(1, 24);
    public static final IF2 p0 = new IF2(1, 25);
    public static final IF2 q0 = new IF2(1, 26);
    public static final IF2 r0 = new IF2(1, 27);
    public static final IF2 s0 = new IF2(1, 28);
    public static final IF2 t0 = new IF2(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IF2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws InterruptedException {
        Object nu1;
        CharSequence text;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        z = false;
        switch (this.P) {
            case 0:
                return HF2.a((HF2) obj, true, 0.85f, 60);
            case 1:
                return HF2.a((HF2) obj, false, 0.0f, 62);
            case 2:
                String str = (String) obj;
                Object obj2 = BG2.a;
                try {
                    S72.g.getClass();
                    List list = S72.S0;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC2894ag3.b(((QH0) it.next()).a, str)) {
                                z = true;
                            }
                        }
                    }
                    nu1 = Boolean.valueOf(z);
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Boolean bool = Boolean.TRUE;
                boolean z4 = nu1 instanceof NU1;
                Object obj3 = nu1;
                if (z4) {
                    obj3 = bool;
                }
                return (Boolean) obj3;
            case 3:
                Thread.sleep(((Number) obj).longValue());
                return UG2.a;
            case 4:
                return String.format(Locale.ROOT, "%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isEditable() && accessibilityNodeInfo.isEnabled()) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 6:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo2.isEditable() && (text = accessibilityNodeInfo2.getText()) != null && !AbstractC8011tn2.o(text) && accessibilityNodeInfo2.getText().length() <= 80) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 7:
                C6525oF0 c6525oF0 = (C6525oF0) obj;
                String lowerCase = c6525oF0.a.name().toLowerCase(Locale.ROOT);
                int i = c6525oF0.b;
                return AbstractC3708dj.j(lowerCase, i > 1 ? AbstractC6494o8.j("*", i) : "");
            case 8:
                long j = ((M10) obj).a;
                return new C0118Bd(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case 9:
                C0118Bd c0118Bd = (C0118Bd) obj;
                return new M10((((long) Float.floatToRawIntBits(c0118Bd.a)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(c0118Bd.b))));
            case 10:
                return new C0014Ad(((K10) obj).O);
            case 11:
                return new K10(((C0014Ad) obj).a);
            case 12:
                return new C0014Ad(((Number) obj).floatValue());
            case TYPE_UINT32_VALUE:
                return Float.valueOf(((C0014Ad) obj).a);
            case TYPE_ENUM_VALUE:
                long j2 = ((WB0) obj).a;
                return new C0118Bd((int) (j2 >> 32), (int) (j2 & 4294967295L));
            case TYPE_SFIXED32_VALUE:
                C0118Bd c0118Bd2 = (C0118Bd) obj;
                return new WB0(Kf3.a(Math.round(c0118Bd2.a), Math.round(c0118Bd2.b)));
            case 16:
                long j3 = ((C3568dC0) obj).a;
                return new C0118Bd((int) (j3 >> 32), (int) (j3 & 4294967295L));
            case TYPE_SINT32_VALUE:
                C0118Bd c0118Bd3 = (C0118Bd) obj;
                int iRound = Math.round(c0118Bd3.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(c0118Bd3.b);
                return new C3568dC0(Mf3.a(iRound, iRound2 >= 0 ? iRound2 : 0));
            case TYPE_SINT64_VALUE:
                return new C0014Ad(((Number) obj).intValue());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Integer.valueOf((int) ((C0014Ad) obj).a);
            case 20:
                long j4 = ((C1935Sp1) obj).a;
                return new C0118Bd(C1935Sp1.e(j4), C1935Sp1.f(j4));
            case 21:
                C0118Bd c0118Bd4 = (C0118Bd) obj;
                return new C1935Sp1(R73.a(c0118Bd4.a, c0118Bd4.b));
            case 22:
                C6298nP1 c6298nP1 = (C6298nP1) obj;
                return new C0326Dd(c6298nP1.a, c6298nP1.b, c6298nP1.c, c6298nP1.d);
            case 23:
                C0326Dd c0326Dd = (C0326Dd) obj;
                return new C6298nP1(c0326Dd.a, c0326Dd.b, c0326Dd.c, c0326Dd.d);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                long j5 = ((C2088Ub2) obj).a;
                return new C0118Bd(C2088Ub2.d(j5), C2088Ub2.b(j5));
            case 25:
                C0118Bd c0118Bd5 = (C0118Bd) obj;
                return new C2088Ub2(AbstractC4986iW.a(c0118Bd5.a, c0118Bd5.b));
            case 26:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 27:
                return new C2338Wm0(AbstractC3702dh3.a(2));
            case 28:
                Object parent = ((View) obj).getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                Object tag = ((View) obj).getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC6289nN0) {
                    return (InterfaceC6289nN0) tag;
                }
                return null;
        }
    }
}
