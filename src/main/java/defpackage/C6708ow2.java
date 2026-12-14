package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ow2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6708ow2 {
    public final List a;
    public final int b;
    public final List c;
    public final int d;
    public final int e;

    public C6708ow2(ArrayList arrayList, int i, ArrayList arrayList2, int i2, int i3) {
        this.a = arrayList;
        this.b = i;
        this.c = arrayList2;
        this.d = i2;
        this.e = i3;
    }

    public final int a() {
        return this.c.size() + this.b;
    }

    public final String b() {
        String str;
        int iA = a();
        do {
            iA--;
            if (-1 >= iA) {
                return "";
            }
            str = c(iA).a;
        } while (!(!AbstractC8011tn2.o(str)));
        return str;
    }

    public final C6172mw2 c(int i) {
        int i2 = this.b;
        if (i >= i2) {
            return (C6172mw2) this.c.get(i - i2);
        }
        int size = i;
        for (List list : this.a) {
            if (size < list.size()) {
                return (C6172mw2) list.get(size);
            }
            size -= list.size();
        }
        throw new IndexOutOfBoundsException(String.valueOf(i));
    }
}
