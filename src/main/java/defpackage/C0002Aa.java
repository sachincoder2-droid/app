package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0002Aa implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Comparator b;

    public C0002Aa(Comparator comparator) {
        this.a = 0;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int iCompare = this.b.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return HI0.z0.compare(((C6477o42) obj).c, ((C6477o42) obj2).c);
            case 1:
                int iCompare2 = this.b.compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : B52.c(Integer.valueOf(((C6477o42) obj).g), Integer.valueOf(((C6477o42) obj2).g));
            case 2:
                int iCompare3 = this.b.compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : B52.c(Long.valueOf(((C3952ee1) obj2).j), Long.valueOf(((C3952ee1) obj).j));
            case 3:
                int iCompare4 = this.b.compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : B52.c(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(((Number) obj2).intValue()));
            case 4:
                int iCompare5 = this.b.compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : B52.c((Comparable) ((C5911ly1) obj).P, (Comparable) ((C5911ly1) obj2).P);
            case 5:
                int iCompare6 = this.b.compare(obj, obj2);
                return iCompare6 != 0 ? iCompare6 : B52.c((Comparable) ((C5911ly1) obj).O, (Comparable) ((C5911ly1) obj2).O);
            case 6:
                int iCompare7 = this.b.compare(obj, obj2);
                if (iCompare7 != 0) {
                    return iCompare7;
                }
                Iterator it = ((List) obj).iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Long lValueOf = Long.valueOf(((C6351nc0) it.next()).b);
                while (it.hasNext()) {
                    Long lValueOf2 = Long.valueOf(((C6351nc0) it.next()).b);
                    if (lValueOf.compareTo(lValueOf2) < 0) {
                        lValueOf = lValueOf2;
                    }
                }
                Iterator it2 = ((List) obj2).iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                Long lValueOf3 = Long.valueOf(((C6351nc0) it2.next()).b);
                while (it2.hasNext()) {
                    Long lValueOf4 = Long.valueOf(((C6351nc0) it2.next()).b);
                    if (lValueOf3.compareTo(lValueOf4) < 0) {
                        lValueOf3 = lValueOf4;
                    }
                }
                return B52.c(lValueOf, lValueOf3);
            case 7:
                int iCompare8 = this.b.compare(obj, obj2);
                return iCompare8 != 0 ? iCompare8 : B52.c(((C1902Sh0) obj).a, ((C1902Sh0) obj2).a);
            case 8:
                int iCompare9 = this.b.compare(obj, obj2);
                return iCompare9 != 0 ? iCompare9 : B52.c(Double.valueOf(((C1902Sh0) obj2).d), Double.valueOf(((C1902Sh0) obj).d));
            case 9:
                int iCompare10 = this.b.compare(obj, obj2);
                return iCompare10 != 0 ? iCompare10 : B52.c(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(((Number) obj2).intValue()));
            case 10:
                int iCompare11 = this.b.compare(obj, obj2);
                return iCompare11 != 0 ? iCompare11 : B52.c((Comparable) ((C7866tF2) obj).Q, (Comparable) ((C7866tF2) obj2).Q);
            case 11:
                int iCompare12 = this.b.compare(obj, obj2);
                return iCompare12 != 0 ? iCompare12 : B52.c(Long.valueOf(((JK0) ((C5911ly1) obj2).O).a), Long.valueOf(((JK0) ((C5911ly1) obj).O).a));
            case 12:
                int iCompare13 = this.b.compare(obj, obj2);
                return iCompare13 != 0 ? iCompare13 : B52.c(Integer.valueOf(((MK0) ((C5911ly1) obj2).P).a), Integer.valueOf(((MK0) ((C5911ly1) obj).P).a));
            case TYPE_UINT32_VALUE:
                int iCompare14 = this.b.compare(obj, obj2);
                return iCompare14 != 0 ? iCompare14 : B52.c(Long.valueOf(((JK0) ((C5911ly1) obj2).O).a), Long.valueOf(((JK0) ((C5911ly1) obj).O).a));
            case TYPE_ENUM_VALUE:
                int iCompare15 = this.b.compare(obj, obj2);
                return iCompare15 != 0 ? iCompare15 : B52.c(Long.valueOf(((C2837aU0) ((C5911ly1) obj).O).f), Long.valueOf(((C2837aU0) ((C5911ly1) obj2).O).f));
            case TYPE_SFIXED32_VALUE:
                int iCompare16 = this.b.compare(obj, obj2);
                return iCompare16 != 0 ? iCompare16 : B52.c(Long.valueOf(((C9036xd1) ((C5911ly1) obj2).O).e), Long.valueOf(((C9036xd1) ((C5911ly1) obj).O).e));
            case 16:
                int iCompare17 = this.b.compare(obj, obj2);
                return iCompare17 != 0 ? iCompare17 : B52.c(Long.valueOf(((C3952ee1) obj2).d), Long.valueOf(((C3952ee1) obj).d));
            case TYPE_SINT32_VALUE:
                int iCompare18 = this.b.compare(obj, obj2);
                return iCompare18 != 0 ? iCompare18 : B52.c(Long.valueOf(((C6898pe1) obj2).a.d), Long.valueOf(((C6898pe1) obj).a.d));
            case TYPE_SINT64_VALUE:
                int iCompare19 = this.b.compare(obj, obj2);
                if (iCompare19 != 0) {
                    return iCompare19;
                }
                String str = ((C0854If) obj).b;
                Locale locale = Locale.ROOT;
                return B52.c(str.toLowerCase(locale), ((C0854If) obj2).b.toLowerCase(locale));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iCompare20 = this.b.compare(obj, obj2);
                return iCompare20 != 0 ? iCompare20 : B52.c(Integer.valueOf(((C4781hj1) obj).a), Integer.valueOf(((C4781hj1) obj2).a));
            case 20:
                int iCompare21 = this.b.compare(obj, obj2);
                if (iCompare21 != 0) {
                    return iCompare21;
                }
                String str2 = ((C7321rD1) obj).a.b;
                Locale locale2 = Locale.ROOT;
                return B52.c(str2.toLowerCase(locale2), ((C7321rD1) obj2).a.b.toLowerCase(locale2));
            case 21:
                int iCompare22 = this.b.compare(obj, obj2);
                if (iCompare22 != 0) {
                    return iCompare22;
                }
                Object obj3 = ((C5911ly1) obj2).O;
                Integer numValueOf = Integer.valueOf(((C4408gL1) obj3).e - ((C4408gL1) obj3).f);
                Object obj4 = ((C5911ly1) obj).O;
                return B52.c(numValueOf, Integer.valueOf(((C4408gL1) obj4).e - ((C4408gL1) obj4).f));
            case 22:
                int iCompare23 = this.b.compare(obj, obj2);
                return iCompare23 != 0 ? iCompare23 : B52.c(Long.valueOf(((C4408gL1) obj).h), Long.valueOf(((C4408gL1) obj2).h));
            case 23:
                int iCompare24 = this.b.compare(obj, obj2);
                return iCompare24 != 0 ? iCompare24 : B52.c(Long.valueOf(((C6018mM1) obj).a), Long.valueOf(((C6018mM1) obj2).a));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int iCompare25 = this.b.compare(obj, obj2);
                return iCompare25 != 0 ? iCompare25 : B52.c(Long.valueOf(((C3952ee1) obj).a), Long.valueOf(((C3952ee1) obj2).a));
            case 25:
                int iCompare26 = this.b.compare(obj, obj2);
                return iCompare26 != 0 ? iCompare26 : B52.c(Long.valueOf(((C6018mM1) obj).a), Long.valueOf(((C6018mM1) obj2).a));
            case 26:
                int iCompare27 = this.b.compare(obj, obj2);
                return iCompare27 != 0 ? iCompare27 : B52.c(Long.valueOf(((C3952ee1) obj).a), Long.valueOf(((C3952ee1) obj2).a));
            case 27:
                int iCompare28 = this.b.compare(obj, obj2);
                return iCompare28 != 0 ? iCompare28 : B52.c(Long.valueOf(((C3952ee1) obj).d), Long.valueOf(((C3952ee1) obj2).d));
            case 28:
                int iCompare29 = this.b.compare(obj, obj2);
                return iCompare29 != 0 ? iCompare29 : B52.c(Long.valueOf(((C3952ee1) obj).a), Long.valueOf(((C3952ee1) obj2).a));
            default:
                int iCompare30 = this.b.compare(obj, obj2);
                return iCompare30 != 0 ? iCompare30 : B52.c(Integer.valueOf(((LY1) obj2).d), Integer.valueOf(((LY1) obj).d));
        }
    }

    public /* synthetic */ C0002Aa(Comparator comparator, int i) {
        this.a = i;
        this.b = comparator;
    }
}
