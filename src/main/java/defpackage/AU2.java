package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AU2 {
    public final List a;
    public final int b;
    public final int c;
    public final String d;
    public final long e;
    public final long f;
    public final int g;

    public AU2(ArrayList arrayList, int i, int i2, String str, long j, long j2) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = j;
        this.f = j2;
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            i3 += ((C9534zU2) it.next()).b;
        }
        this.g = i3;
    }
}
