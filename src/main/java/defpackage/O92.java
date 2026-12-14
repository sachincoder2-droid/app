package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class O92 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ O92(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return B52.c((Float) ((C7866tF2) obj2).Q, (Float) ((C7866tF2) obj).Q);
            case 1:
                return B52.c(Integer.valueOf(((C5020id2) obj).b), Integer.valueOf(((C5020id2) obj2).b));
            case 2:
                return B52.c(Integer.valueOf(((C7397rW1) obj).a), Integer.valueOf(((C7397rW1) obj2).a));
            case 3:
                return B52.c((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
            case 4:
                return B52.c(Long.valueOf(((C2424Xh2) obj).b), Long.valueOf(((C2424Xh2) obj2).b));
            case 5:
                return B52.c(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 6:
                return B52.c((Comparable) ((C5911ly1) obj2).P, (Comparable) ((C5911ly1) obj).P);
            case 7:
                return B52.c(Long.valueOf(((C8283uo2) obj).b), Long.valueOf(((C8283uo2) obj2).b));
            case 8:
                return B52.c(Long.valueOf(((C2140Uo2) obj2).c), Long.valueOf(((C2140Uo2) obj).c));
            case 9:
                return B52.c(Long.valueOf(((C2140Uo2) obj2).c), Long.valueOf(((C2140Uo2) obj).c));
            case 10:
                return B52.c(Integer.valueOf(((C3475cr2) obj).a), Integer.valueOf(((C3475cr2) obj2).a));
            case 11:
                return B52.c(Long.valueOf(((AbstractC5418k70) obj).a), Long.valueOf(((AbstractC5418k70) obj2).a));
            case 12:
                return B52.c(Integer.valueOf(AbstractC0094Ax.C(((EB2) obj).b)), Integer.valueOf(AbstractC0094Ax.C(((EB2) obj2).b)));
            case TYPE_UINT32_VALUE:
                return B52.c(Integer.valueOf(((C4909iC2) ((C5911ly1) obj2).P).a), Integer.valueOf(((C4909iC2) ((C5911ly1) obj).P).a));
            case TYPE_ENUM_VALUE:
                return B52.c(Integer.valueOf(((AC2) obj).a), Integer.valueOf(((AC2) obj2).a));
            case TYPE_SFIXED32_VALUE:
                return B52.c((Comparable) ((C5911ly1) obj2).P, (Comparable) ((C5911ly1) obj).P);
            case 16:
                return B52.c(Long.valueOf(((C8394vD2) obj2).a), Long.valueOf(((C8394vD2) obj).a));
            case TYPE_SINT32_VALUE:
                return B52.c(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case TYPE_SINT64_VALUE:
                return B52.c(Long.valueOf(((KJ2) obj).b), Long.valueOf(((KJ2) obj2).b));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return B52.c(((File) obj).getName(), ((File) obj2).getName());
            case 20:
                return B52.c(((File) obj).getName(), ((File) obj2).getName());
            case 21:
                return B52.c(((File) obj).getName(), ((File) obj2).getName());
            case 22:
                return B52.c(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 23:
                return B52.c(Long.valueOf(((C9518zQ2) obj).a), Long.valueOf(((C9518zQ2) obj2).a));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return B52.c(Long.valueOf(((AQ2) obj).c), Long.valueOf(((AQ2) obj2).c));
            case 25:
                return B52.c((Double) ((C5911ly1) obj2).P, (Double) ((C5911ly1) obj).P);
            case 26:
                return B52.c(Long.valueOf(((JR2) obj).a), Long.valueOf(((JR2) obj2).a));
            case 27:
                return B52.c(Integer.valueOf(((C3952ee1) obj2).g), Integer.valueOf(((C3952ee1) obj).g));
            case 28:
                return B52.c(Long.valueOf(((C3952ee1) obj).d), Long.valueOf(((C3952ee1) obj2).d));
            default:
                return B52.c((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
        }
    }
}
