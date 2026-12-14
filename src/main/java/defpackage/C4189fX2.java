package defpackage;

import java.util.Comparator;

/* JADX INFO: renamed from: fX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4189fX2 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C4189fX2(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return B52.c(Long.valueOf(((JJ2) obj2).e), Long.valueOf(((JJ2) obj).e));
            case 1:
                return B52.c(Long.valueOf(((C3952ee1) obj2).d), Long.valueOf(((C3952ee1) obj).d));
            case 2:
                return B52.c(Float.valueOf(((N90) obj2).a), Float.valueOf(((N90) obj).a));
            default:
                return B52.c(((C6335nY2) obj).a, ((C6335nY2) obj2).a);
        }
    }
}
