package defpackage;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: Uh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2109Uh implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Comparator b;
    public final /* synthetic */ String c;

    public /* synthetic */ C2109Uh(Comparator comparator, String str, int i) {
        this.a = i;
        this.b = comparator;
        this.c = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = this.c;
        Comparator comparator = this.b;
        switch (this.a) {
            case 0:
                int iCompare = comparator.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                Map map = AbstractC2213Vh.a;
                return B52.c((Comparable) AbstractC2213Vh.b((C0854If) obj, str).Q, (Comparable) AbstractC2213Vh.b((C0854If) obj2, str).Q);
            default:
                int iCompare2 = comparator.compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                Map map2 = AbstractC2213Vh.a;
                return B52.c((Comparable) AbstractC2213Vh.b((C0854If) obj2, str).P, (Comparable) AbstractC2213Vh.b((C0854If) obj, str).P);
        }
    }
}
