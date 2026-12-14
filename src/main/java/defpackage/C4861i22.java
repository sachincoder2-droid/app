package defpackage;

import java.util.Comparator;

/* JADX INFO: renamed from: i22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4861i22 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Comparator b;

    public /* synthetic */ C4861i22(Comparator comparator, int i) {
        this.a = i;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int iCompare = this.b.compare(obj, obj2);
                return iCompare != 0 ? iCompare : B52.c(Integer.valueOf(((C4593h22) obj2).b), Integer.valueOf(((C4593h22) obj).b));
            case 1:
                int iCompare2 = this.b.compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : B52.c(Integer.valueOf(((C2390Wz0) obj).a), Integer.valueOf(((C2390Wz0) obj2).a));
            case 2:
                int iCompare3 = this.b.compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : B52.c((Comparable) ((C5911ly1) obj).O, (Comparable) ((C5911ly1) obj2).O);
            case 3:
                int iCompare4 = this.b.compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : B52.c(Integer.valueOf(((C2493Xz) obj).e.b), Integer.valueOf(((C2493Xz) obj2).e.b));
            case 4:
                int iCompare5 = this.b.compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : B52.c(Integer.valueOf(((C2493Xz) obj).e.a), Integer.valueOf(((C2493Xz) obj2).e.a));
            case 5:
                int iCompare6 = this.b.compare(obj, obj2);
                if (iCompare6 != 0) {
                    return iCompare6;
                }
                String str = ((C4105fC2) ((C5911ly1) obj).O).a;
                int i = 0;
                for (int i2 = 0; i2 < str.length(); i2++) {
                    if (str.charAt(i2) == '_') {
                        i++;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                String str2 = ((C4105fC2) ((C5911ly1) obj2).O).a;
                int i3 = 0;
                for (int i4 = 0; i4 < str2.length(); i4++) {
                    if (str2.charAt(i4) == '_') {
                        i3++;
                    }
                }
                return B52.c(numValueOf, Integer.valueOf(i3));
            case 6:
                int iCompare7 = this.b.compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : B52.c(((C4105fC2) ((C5911ly1) obj).O).a, ((C4105fC2) ((C5911ly1) obj2).O).a);
            case 7:
                int iCompare8 = this.b.compare(obj, obj2);
                return iCompare8 != 0 ? iCompare8 : B52.c(Integer.valueOf(((C4909iC2) ((C5911ly1) obj2).P).b), Integer.valueOf(((C4909iC2) ((C5911ly1) obj).P).b));
            case 8:
                int iCompare9 = this.b.compare(obj, obj2);
                return iCompare9 != 0 ? iCompare9 : B52.c(Long.valueOf(((DC2) ((C5911ly1) obj2).O).c), Long.valueOf(((DC2) ((C5911ly1) obj).O).c));
            default:
                int iCompare10 = this.b.compare(obj, obj2);
                return iCompare10 != 0 ? iCompare10 : B52.c(Long.valueOf(((C3952ee1) obj).a), Long.valueOf(((C3952ee1) obj2).a));
        }
    }
}
