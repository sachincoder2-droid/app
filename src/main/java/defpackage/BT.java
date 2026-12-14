package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class BT implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ BT(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return B52.c(Long.valueOf(((XS) obj).a), Long.valueOf(((XS) obj2).a));
            case 1:
                return B52.c(((File) obj).getName(), ((File) obj2).getName());
            case 2:
                return B52.c(Long.valueOf(((C5784lV) obj2).b), Long.valueOf(((C5784lV) obj).b));
            case 3:
                Map.Entry entry = (Map.Entry) obj2;
                LQ1 lq1 = BV.a;
                Map.Entry entry2 = (Map.Entry) obj;
                return B52.c(Double.valueOf(BV.c(((AV) entry.getValue()).a, ((AV) entry.getValue()).b) + ((C9535zV) entry.getKey()).f), Double.valueOf(BV.c(((AV) entry2.getValue()).a, ((AV) entry2.getValue()).b) + ((C9535zV) entry2.getKey()).f));
            case 4:
                return B52.c((Double) ((C5911ly1) obj2).P, (Double) ((C5911ly1) obj).P);
            case 5:
                return B52.c(Integer.valueOf(((C6869pY0) obj).b().O), Integer.valueOf(((C6869pY0) obj2).b().O));
            case 6:
                return B52.c((Integer) ((C5911ly1) obj).O, (Integer) ((C5911ly1) obj2).O);
            case 7:
                return B52.c(Integer.valueOf(((C9547zY) obj2).d), Integer.valueOf(((C9547zY) obj).d));
            case 8:
                HI0 hi0 = (HI0) obj;
                HI0 hi1 = (HI0) obj2;
                int iC = AbstractC2894ag3.c(hi0.Y, hi1.Y);
                return iC != 0 ? iC : AbstractC2894ag3.c(hi0.hashCode(), hi1.hashCode());
            case 9:
                return B52.c(Long.valueOf(((M00) obj2).b), Long.valueOf(((M00) obj).b));
            case 10:
                return B52.c(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 11:
                return B52.c(Integer.valueOf(AbstractC8070u13.i((String) obj)), Integer.valueOf(AbstractC8070u13.i((String) obj2)));
            case 12:
                return B52.c(Long.valueOf(((C8124uD0) obj2).b), Long.valueOf(((C8124uD0) obj).b));
            case TYPE_UINT32_VALUE:
                N90 n90 = (N90) obj2;
                N90 n91 = (N90) obj;
                return B52.c(Float.valueOf(n90.d * n90.e), Float.valueOf(n91.d * n91.e));
            case TYPE_ENUM_VALUE:
                return B52.c(Integer.valueOf(((List) obj).size()), Integer.valueOf(((List) obj2).size()));
            case TYPE_SFIXED32_VALUE:
                return B52.c(Integer.valueOf(((C2206Vf0) obj2).d), Integer.valueOf(((C2206Vf0) obj).d));
            case 16:
                return B52.c(Integer.valueOf(((C2206Vf0) obj2).d), Integer.valueOf(((C2206Vf0) obj).d));
            case TYPE_SINT32_VALUE:
                return B52.c((Integer) ((C7866tF2) obj2).Q, (Integer) ((C7866tF2) obj).Q);
            case TYPE_SINT64_VALUE:
                return B52.c(Boolean.valueOf(((C1902Sh0) obj).e), Boolean.valueOf(((C1902Sh0) obj2).e));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return B52.c((Long) ((Map.Entry) obj).getValue(), (Long) ((Map.Entry) obj2).getValue());
            case 20:
                return B52.c((Float) ((C5911ly1) obj2).P, (Float) ((C5911ly1) obj).P);
            case 21:
                return B52.c(Integer.valueOf(((JA) obj).a), Integer.valueOf(((JA) obj2).a));
            case 22:
                return B52.c(Long.valueOf(((DV) obj).a), Long.valueOf(((DV) obj2).a));
            case 23:
                return B52.c(Float.valueOf(((DV) obj2).c), Float.valueOf(((DV) obj).c));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return B52.c(Long.valueOf(((DV) obj).a), Long.valueOf(((DV) obj2).a));
            case 25:
                return B52.c(Long.valueOf(((C2646Zl0) obj2).d), Long.valueOf(((C2646Zl0) obj).d));
            case 26:
                return B52.c((Integer) ((C5911ly1) obj2).P, (Integer) ((C5911ly1) obj).P);
            case 27:
                return B52.c(Long.valueOf(((C7485rq0) obj).a), Long.valueOf(((C7485rq0) obj2).a));
            case 28:
                return B52.c(Long.valueOf(((AbstractC6978px0) obj2).a()), Long.valueOf(((AbstractC6978px0) obj).a()));
            default:
                return B52.c(Long.valueOf(((C8124uD0) obj).b), Long.valueOf(((C8124uD0) obj2).b));
        }
    }
}
