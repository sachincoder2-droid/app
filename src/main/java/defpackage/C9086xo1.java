package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9086xo1 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C9086xo1(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 0:
                return B52.c(Long.valueOf(((C8282uo1) obj2).i), Long.valueOf(((C8282uo1) obj).i));
            case 1:
                return B52.c(Long.valueOf(((C6801pH0) obj2).a), Long.valueOf(((C6801pH0) obj).a));
            case 2:
                return B52.c(((File) obj).getName(), ((File) obj2).getName());
            case 3:
                return B52.c(((File) obj).getName(), ((File) obj2).getName());
            case 4:
                return B52.c(Integer.valueOf(((C3952ee1) obj2).g), Integer.valueOf(((C3952ee1) obj).g));
            case 5:
                C9185yA1 c9185yA1 = (C9185yA1) obj;
                C9185yA1 c9185yA2 = (C9185yA1) obj2;
                return B52.c(Long.valueOf(Math.max(c9185yA1.h, c9185yA1.g)), Long.valueOf(Math.max(c9185yA2.h, c9185yA2.g)));
            case 6:
                return B52.c(Long.valueOf(((C9185yA1) obj2).f), Long.valueOf(((C9185yA1) obj).f));
            case 7:
                return B52.c(Long.valueOf(((KA1) obj).s), Long.valueOf(((KA1) obj2).s));
            case 8:
                return B52.c(Long.valueOf(((KA1) obj2).r), Long.valueOf(((KA1) obj).r));
            case 9:
                return B52.c(Integer.valueOf(((String) ((C5911ly1) obj2).O).length()), Integer.valueOf(((String) ((C5911ly1) obj).O).length()));
            case 10:
                return B52.c(Integer.valueOf(((C7321rD1) obj2).b.size()), Integer.valueOf(((C7321rD1) obj).b.size()));
            case 11:
                return B52.c(Integer.valueOf(((C7397rW1) obj).a), Integer.valueOf(((C7397rW1) obj2).a));
            case 12:
                return B52.c(Integer.valueOf(((C7341rI1) obj).b.b), Integer.valueOf(((C7341rI1) obj2).b.b));
            case TYPE_UINT32_VALUE:
                EnumC8689wK1 enumC8689wK1 = ((C3971ei0) obj).c;
                EnumC8689wK1 enumC8689wK2 = EnumC8689wK1.ONLINE;
                int i2 = 2;
                if (enumC8689wK1 == enumC8689wK2) {
                    i = 0;
                } else {
                    i = enumC8689wK1 == EnumC8689wK1.PLAYING ? 1 : 2;
                }
                Integer numValueOf = Integer.valueOf(i);
                EnumC8689wK1 enumC8689wK3 = ((C3971ei0) obj2).c;
                if (enumC8689wK3 == enumC8689wK2) {
                    i2 = 0;
                } else if (enumC8689wK3 == EnumC8689wK1.PLAYING) {
                    i2 = 1;
                }
                return B52.c(numValueOf, Integer.valueOf(i2));
            case TYPE_ENUM_VALUE:
                return B52.c((Comparable) ((C5911ly1) obj2).P, (Comparable) ((C5911ly1) obj).P);
            case TYPE_SFIXED32_VALUE:
                return B52.c(Long.valueOf(((C4408gL1) obj2).h), Long.valueOf(((C4408gL1) obj).h));
            case 16:
                C4408gL1 c4408gL1 = (C4408gL1) obj;
                C4408gL1 c4408gL2 = (C4408gL1) obj2;
                return B52.c(Integer.valueOf(c4408gL1.e - c4408gL1.f), Integer.valueOf(c4408gL2.e - c4408gL2.f));
            case TYPE_SINT32_VALUE:
                return B52.c(Long.valueOf(((C6018mM1) obj).c), Long.valueOf(((C6018mM1) obj2).c));
            case TYPE_SINT64_VALUE:
                return B52.c(Long.valueOf(((C3952ee1) obj).d), Long.valueOf(((C3952ee1) obj2).d));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return B52.c(Long.valueOf(((C6018mM1) obj).c), Long.valueOf(((C6018mM1) obj2).c));
            case 20:
                long j = ((C8453vS1) obj).c;
                if (j == 0) {
                    j = Long.MAX_VALUE;
                }
                Long lValueOf = Long.valueOf(j);
                long j2 = ((C8453vS1) obj2).c;
                return B52.c(lValueOf, Long.valueOf(j2 != 0 ? j2 : Long.MAX_VALUE));
            case 21:
                return B52.c((String) ((C5911ly1) obj).O, (String) ((C5911ly1) obj2).O);
            case 22:
                return B52.c(Long.valueOf(((LY1) obj2).b()), Long.valueOf(((LY1) obj).b()));
            case 23:
                return B52.c(Long.valueOf(((C7409rZ1) obj).d), Long.valueOf(((C7409rZ1) obj2).d));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7409rZ1 c7409rZ1 = (C7409rZ1) obj;
                C7409rZ1 c7409rZ2 = (C7409rZ1) obj2;
                return B52.c(Long.valueOf(Math.max(c7409rZ1.g, c7409rZ1.d)), Long.valueOf(Math.max(c7409rZ2.g, c7409rZ2.d)));
            case 25:
                return B52.c(Integer.valueOf(((C4593h22) obj).a), Integer.valueOf(((C4593h22) obj2).a));
            case 26:
                return B52.c(Integer.valueOf(((C5127j22) obj2).a.length()), Integer.valueOf(((C5127j22) obj).a.length()));
            case 27:
                return B52.c(Integer.valueOf(((ZB0) obj).O), Integer.valueOf(((ZB0) obj2).O));
            case 28:
                return B52.c(Float.valueOf(((W52) ((C2390Wz0) obj2).b).b), Float.valueOf(((W52) ((C2390Wz0) obj).b).b));
            default:
                List list = (List) ((C5911ly1) obj2).O;
                Iterator it = list.iterator();
                int length = 0;
                int length2 = 0;
                while (it.hasNext()) {
                    length2 += ((String) it.next()).length();
                }
                Integer numValueOf2 = Integer.valueOf(list.size() + length2);
                List list2 = (List) ((C5911ly1) obj).O;
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    length += ((String) it2.next()).length();
                }
                return B52.c(numValueOf2, Integer.valueOf(list2.size() + length));
        }
    }
}
