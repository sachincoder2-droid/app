package defpackage;

import java.util.List;

/* JADX INFO: renamed from: p42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6745p42 {
    public final C5137j42 a;
    public final C1599Pj1 b;

    public C6745p42(C6477o42 c6477o42, C1495Oj1 c1495Oj1) {
        this.a = c6477o42.d;
        int[] iArr = AbstractC3300cC0.a;
        this.b = new C1599Pj1();
        List listH = C6477o42.h(c6477o42, true, 4);
        int size = listH.size();
        for (int i = 0; i < size; i++) {
            C6477o42 c6477o43 = (C6477o42) listH.get(i);
            if (c1495Oj1.b(c6477o43.g)) {
                this.b.a(c6477o43.g);
            }
        }
    }
}
