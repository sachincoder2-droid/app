package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class EL0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;

    public /* synthetic */ EL0(int i, long j) {
        this.a = i;
        this.b = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                long j = ((JK0) ((C5911ly1) obj2).O).p;
                long j2 = this.b;
                Boolean boolValueOf = Boolean.valueOf(1 <= j && j <= j2);
                long j3 = ((JK0) ((C5911ly1) obj).O).p;
                return B52.c(boolValueOf, Boolean.valueOf(1 <= j3 && j3 <= j2));
            case 1:
                long j4 = this.b;
                return B52.c(Double.valueOf(AbstractC5927m13.c((C3952ee1) obj2, j4)), Double.valueOf(AbstractC5927m13.c((C3952ee1) obj, j4)));
            case 2:
                long j5 = this.b;
                return B52.c(Double.valueOf(AbstractC5927m13.c((C3952ee1) obj2, j5)), Double.valueOf(AbstractC5927m13.c((C3952ee1) obj, j5)));
            default:
                long j6 = this.b;
                return B52.c(Double.valueOf(AbstractC5927m13.c((C3952ee1) obj2, j6)), Double.valueOf(AbstractC5927m13.c((C3952ee1) obj, j6)));
        }
    }
}
