package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class PJ0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ TJ0 b;

    public /* synthetic */ PJ0(TJ0 tj0, int i) {
        this.a = i;
        this.b = tj0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object key = ((VJ0) obj).getKey();
                TJ0 tj0 = this.b;
                return B52.c(Integer.valueOf(tj0.b(key)), Integer.valueOf(tj0.b(((VJ0) obj2).getKey())));
            case 1:
                Object key2 = ((VJ0) obj).getKey();
                TJ0 tj1 = this.b;
                return B52.c(Integer.valueOf(tj1.b(key2)), Integer.valueOf(tj1.b(((VJ0) obj2).getKey())));
            case 2:
                Object key3 = ((VJ0) obj2).getKey();
                TJ0 tj2 = this.b;
                return B52.c(Integer.valueOf(tj2.b(key3)), Integer.valueOf(tj2.b(((VJ0) obj).getKey())));
            default:
                Object key4 = ((VJ0) obj2).getKey();
                TJ0 tj3 = this.b;
                return B52.c(Integer.valueOf(tj3.b(key4)), Integer.valueOf(tj3.b(((VJ0) obj).getKey())));
        }
    }
}
