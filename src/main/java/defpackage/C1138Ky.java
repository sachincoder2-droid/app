package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: renamed from: Ky, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1138Ky {
    public HashSet a;

    public static C1138Ky a() {
        C1138Ky c1138Ky = new C1138Ky();
        c1138Ky.a = new HashSet();
        c1138Ky.a.addAll(Arrays.asList(new Nf3[0]));
        return c1138Ky;
    }

    public final Object clone() {
        C1138Ky c1138KyA = a();
        c1138KyA.a.addAll(Collections.unmodifiableList(new ArrayList(this.a)));
        return c1138KyA;
    }
}
