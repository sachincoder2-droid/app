package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: yJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9220yJ0 {
    public final List a;
    public int b;

    public C9220yJ0(int i, List list) {
        this.b = i;
        this.a = list;
    }

    public boolean a() {
        return this.b < this.a.size();
    }

    public C9220yJ0(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
    }

    public C9220yJ0(ArrayList arrayList) {
        this.a = arrayList;
    }
}
