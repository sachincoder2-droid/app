package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Lk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1187Lk0 implements X42 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ C1187Lk0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new C1083Kk0(this);
            case 1:
                List listO = Z42.o((X42) this.b);
                AbstractC7891tM.t(listO, (Comparator) this.c);
                return listO.iterator();
            default:
                return new C8767wd0(this);
        }
    }
}
