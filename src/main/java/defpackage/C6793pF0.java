package defpackage;

import android.service.notification.StatusBarNotification;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Comparator;

/* JADX INFO: renamed from: pF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6793pF0 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C6793pF0(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return B52.c(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case 1:
                return B52.c((Comparable) ((C7866tF2) obj2).P, (Comparable) ((C7866tF2) obj).P);
            case 2:
                return B52.c(Long.valueOf(((JK0) obj).a), Long.valueOf(((JK0) obj2).a));
            case 3:
                return B52.c(Long.valueOf(((JK0) obj).a), Long.valueOf(((JK0) obj2).a));
            case 4:
                return B52.c(Long.valueOf(((JK0) obj2).a), Long.valueOf(((JK0) obj).a));
            case 5:
                return B52.c(Integer.valueOf(((MK0) ((C5911ly1) obj2).P).a), Integer.valueOf(((MK0) ((C5911ly1) obj).P).a));
            case 6:
                return B52.c(Integer.valueOf(((MK0) ((C5911ly1) obj2).P).a), Integer.valueOf(((MK0) ((C5911ly1) obj).P).a));
            case 7:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 8:
                return B52.c(Float.valueOf(((QR0) obj).e), Float.valueOf(((QR0) obj2).e));
            case 9:
                return B52.c(Integer.valueOf(((C7397rW1) obj).a), Integer.valueOf(((C7397rW1) obj2).a));
            case 10:
                return B52.c((Comparable) ((C5911ly1) obj).P, (Comparable) ((C5911ly1) obj2).P);
            case 11:
                Long l = ((ZK1) obj2).h;
                Long lValueOf = Long.valueOf(l != null ? l.longValue() : 0L);
                Long l2 = ((ZK1) obj).h;
                return B52.c(lValueOf, Long.valueOf(l2 != null ? l2.longValue() : 0L));
            case 12:
                return B52.c(Long.valueOf(((XS) obj2).q), Long.valueOf(((XS) obj).q));
            case TYPE_UINT32_VALUE:
                return B52.c(Integer.valueOf(((C5020id2) obj).b), Integer.valueOf(((C5020id2) obj2).b));
            case TYPE_ENUM_VALUE:
                return B52.c(Long.valueOf(((StatusBarNotification) obj).getPostTime()), Long.valueOf(((StatusBarNotification) obj2).getPostTime()));
            case TYPE_SFIXED32_VALUE:
                return B52.c(Integer.valueOf(((C2399Xb1) obj).a), Integer.valueOf(((C2399Xb1) obj2).a));
            case 16:
                return B52.c((Comparable) ((C5911ly1) obj2).P, (Comparable) ((C5911ly1) obj).P);
            case TYPE_SINT32_VALUE:
                return B52.c(Long.valueOf(((C9036xd1) obj2).e), Long.valueOf(((C9036xd1) obj).e));
            case TYPE_SINT64_VALUE:
                return B52.c((Long) ((C7866tF2) obj2).O, (Long) ((C7866tF2) obj).O);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return B52.c(Long.valueOf(((C3952ee1) obj).d), Long.valueOf(((C3952ee1) obj2).d));
            case 20:
                return B52.c(Long.valueOf(((C3952ee1) obj2).d), Long.valueOf(((C3952ee1) obj).d));
            case 21:
                return B52.c(Double.valueOf(((C6898pe1) obj2).c), Double.valueOf(((C6898pe1) obj).c));
            case 22:
                return B52.c(Long.valueOf(((C0336Df1) obj).d), Long.valueOf(((C0336Df1) obj2).d));
            case 23:
                return B52.c(Integer.valueOf(((C4781hj1) obj2).e), Integer.valueOf(((C4781hj1) obj).e));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return B52.c(Integer.valueOf(((C0132Bg1) obj2).b), Integer.valueOf(((C0132Bg1) obj).b));
            case 25:
                return B52.c(Integer.valueOf(((C0132Bg1) obj2).b), Integer.valueOf(((C0132Bg1) obj).b));
            case 26:
                return B52.c(Long.valueOf(AbstractC4311g.d(obj2).getTimestamp()), Long.valueOf(AbstractC4311g.d(obj).getTimestamp()));
            case 27:
                return B52.c((Integer) ((C7866tF2) obj).O, (Integer) ((C7866tF2) obj2).O);
            case 28:
                return B52.c((Integer) ((C5911ly1) obj).O, (Integer) ((C5911ly1) obj2).O);
            default:
                return B52.c(Long.valueOf(((C8282uo1) obj2).i), Long.valueOf(((C8282uo1) obj).i));
        }
    }
}
