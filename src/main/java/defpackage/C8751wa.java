package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8751wa implements Comparator {
    public static final C8751wa b = new C8751wa(0);
    public static final C8751wa c = new C8751wa(1);
    public static final C8751wa d = new C8751wa(2);
    public static final C8751wa e = new C8751wa(3);
    public static final C8751wa f = new C8751wa(4);
    public static final /* synthetic */ C8751wa g = new C8751wa(5);
    public final /* synthetic */ int a;

    public /* synthetic */ C8751wa(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = -1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                C6298nP1 c6298nP1F = ((C6477o42) obj).f();
                C6298nP1 c6298nP1F2 = ((C6477o42) obj2).f();
                int iCompare = Float.compare(c6298nP1F.a, c6298nP1F2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(c6298nP1F.b, c6298nP1F2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(c6298nP1F.d, c6298nP1F2.d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(c6298nP1F.c, c6298nP1F2.c);
            case 1:
                C6298nP1 c6298nP1F3 = ((C6477o42) obj).f();
                C6298nP1 c6298nP1F4 = ((C6477o42) obj2).f();
                int iCompare4 = Float.compare(c6298nP1F4.c, c6298nP1F3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(c6298nP1F3.b, c6298nP1F4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(c6298nP1F3.d, c6298nP1F4.d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(c6298nP1F4.a, c6298nP1F3.a);
            case 2:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                C5911ly1 c5911ly2 = (C5911ly1) obj2;
                int iCompare7 = Float.compare(((C6298nP1) c5911ly1.O).b, ((C6298nP1) c5911ly2.O).b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((C6298nP1) c5911ly1.O).d, ((C6298nP1) c5911ly2.O).d);
            case 3:
                C0751Hf0 c0751Hf0 = (C0751Hf0) obj;
                C0751Hf0 c0751Hf1 = (C0751Hf0) obj2;
                if (W83.m(c0751Hf0) && W83.m(c0751Hf1)) {
                    HI0 hi0H = S03.h(c0751Hf0);
                    HI0 hi0H2 = S03.h(c0751Hf1);
                    if (!AbstractC2894ag3.b(hi0H, hi0H2)) {
                        Object[] objArrCopyOf = new HI0[16];
                        int i3 = 0;
                        while (hi0H != null) {
                            int i4 = i3 + 1;
                            if (objArrCopyOf.length < i4) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i4, objArrCopyOf.length * 2));
                            }
                            if (i3 != 0) {
                                AbstractC0450Ei.n(objArrCopyOf, objArrCopyOf, 0 + 1, 0, i3);
                            }
                            objArrCopyOf[0] = hi0H;
                            i3++;
                            hi0H = hi0H.s();
                        }
                        Object[] objArrCopyOf2 = new HI0[16];
                        int i5 = 0;
                        while (hi0H2 != null) {
                            int i6 = i5 + 1;
                            if (objArrCopyOf2.length < i6) {
                                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i6, objArrCopyOf2.length * 2));
                            }
                            if (i5 != 0) {
                                AbstractC0450Ei.n(objArrCopyOf2, objArrCopyOf2, 0 + 1, 0, i5);
                            }
                            objArrCopyOf2[0] = hi0H2;
                            i5++;
                            hi0H2 = hi0H2.s();
                        }
                        int iMin = Math.min(i3 - 1, i5 - 1);
                        if (iMin >= 0) {
                            while (AbstractC2894ag3.b(objArrCopyOf[i2], objArrCopyOf2[i2])) {
                                if (i2 != iMin) {
                                    i2++;
                                }
                            }
                            return AbstractC2894ag3.c(((HI0) objArrCopyOf[i2]).t(), ((HI0) objArrCopyOf2[i2]).t());
                        }
                        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.".toString());
                    }
                } else {
                    if (W83.m(c0751Hf0)) {
                        return -1;
                    }
                    if (W83.m(c0751Hf1)) {
                        return 1;
                    }
                }
                return 0;
            case 4:
                HI0 hi0 = (HI0) obj;
                HI0 hi1 = (HI0) obj2;
                int iC = AbstractC2894ag3.c(hi1.Y, hi0.Y);
                return iC != 0 ? iC : AbstractC2894ag3.c(hi0.hashCode(), hi1.hashCode());
            case 5:
                C7958tc0 c7958tc0 = (C7958tc0) obj;
                C7958tc0 c7958tc1 = (C7958tc0) obj2;
                return !c7958tc0.O.equals(c7958tc1.O) ? c7958tc0.O.compareTo(c7958tc1.O) : (c7958tc0.a() > c7958tc1.a() ? 1 : (c7958tc0.a() == c7958tc1.a() ? 0 : -1));
            case 6:
                return B52.c(Integer.valueOf(((C2206Vf0) obj2).d), Integer.valueOf(((C2206Vf0) obj).d));
            case 7:
                return B52.c(Integer.valueOf(((C0846Id) obj).b), Integer.valueOf(((C0846Id) obj2).b));
            case 8:
                String str = ((C0854If) obj).b;
                Locale locale = Locale.ROOT;
                return B52.c(str.toLowerCase(locale), ((C0854If) obj2).b.toLowerCase(locale));
            case 9:
                return B52.c(Long.valueOf(((C2621Zf) obj2).d), Long.valueOf(((C2621Zf) obj).d));
            case 10:
                Map map = AbstractC2213Vh.a;
                return B52.c(Integer.valueOf(AbstractC2213Vh.a(((C0854If) obj).b).length()), Integer.valueOf(AbstractC2213Vh.a(((C0854If) obj2).b).length()));
            case 11:
                return B52.c(Long.valueOf(((C1705Qk) obj2).a), Long.valueOf(((C1705Qk) obj).a));
            case 12:
                return B52.c(Integer.valueOf(((C3952ee1) obj2).g), Integer.valueOf(((C3952ee1) obj).g));
            case TYPE_UINT32_VALUE:
                return B52.c(Integer.valueOf(((C3735dq) obj2).c), Integer.valueOf(((C3735dq) obj).c));
            case TYPE_ENUM_VALUE:
                return B52.c((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
            case TYPE_SFIXED32_VALUE:
                return B52.c(Double.valueOf(((GA) obj2).b), Double.valueOf(((GA) obj).b));
            case 16:
                return B52.c(Integer.valueOf(((C7397rW1) obj).a), Integer.valueOf(((C7397rW1) obj2).a));
            case TYPE_SINT32_VALUE:
                Integer num = 1;
                return B52.c(((Number) obj).intValue() == 18 ? 0 : num, ((Number) obj2).intValue() == 18 ? 0 : 1);
            case TYPE_SINT64_VALUE:
                C5911ly1 c5911ly3 = (C5911ly1) obj;
                long jLongValue = ((Number) c5911ly3.O).longValue() * ((Number) c5911ly3.O).longValue();
                Object obj3 = c5911ly3.P;
                Long lValueOf = Long.valueOf((((Number) obj3).longValue() * ((Number) obj3).longValue()) + jLongValue);
                C5911ly1 c5911ly4 = (C5911ly1) obj2;
                long jLongValue2 = ((Number) c5911ly4.O).longValue() * ((Number) c5911ly4.O).longValue();
                Object obj4 = c5911ly4.P;
                return B52.c(lValueOf, Long.valueOf((((Number) obj4).longValue() * ((Number) obj4).longValue()) + jLongValue2));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return B52.c(Long.valueOf(((C5244jU) obj2).a), Long.valueOf(((C5244jU) obj).a));
            case 20:
                return B52.c(Integer.valueOf(((C7397rW1) obj).a), Integer.valueOf(((C7397rW1) obj2).a));
            case 21:
                int iIntValue = ((Number) obj2).intValue();
                int[] iArr = S53.a;
                return B52.c(Integer.valueOf(iArr[iIntValue & 7]), Integer.valueOf(iArr[((Number) obj).intValue() & 7]));
            case 22:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                int iMin2 = Math.min(str2.length(), str3.length());
                int i7 = 4;
                while (true) {
                    if (i7 >= iMin2) {
                        int length = str2.length();
                        int length2 = str3.length();
                        if (length == length2) {
                            return 0;
                        }
                        if (length >= length2) {
                        }
                    } else {
                        char cCharAt = str2.charAt(i7);
                        char cCharAt2 = str3.charAt(i7);
                        if (cCharAt == cCharAt2) {
                            i7++;
                        } else if (AbstractC2894ag3.c(cCharAt, cCharAt2) >= 0) {
                        }
                    }
                    return i;
                }
                i = 1;
                return i;
            case 23:
                return B52.c((Integer) ((C5911ly1) obj2).P, (Integer) ((C5911ly1) obj).P);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return B52.c(Long.valueOf(((C3064bK) obj2).g), Long.valueOf(((C3064bK) obj).g));
            case 25:
                return B52.c((Float) ((C5911ly1) obj2).P, (Float) ((C5911ly1) obj).P);
            case 26:
                return B52.c((Float) ((Map.Entry) obj2).getValue(), (Float) ((Map.Entry) obj).getValue());
            case 27:
                return B52.c(Long.valueOf(((XS) obj).o), Long.valueOf(((XS) obj2).o));
            case 28:
                return B52.c(Long.valueOf(((XS) obj).o), Long.valueOf(((XS) obj2).o));
            default:
                return B52.c(Long.valueOf(((XS) obj2).a), Long.valueOf(((XS) obj).a));
        }
    }
}
