package defpackage;

import java.util.List;

/* JADX INFO: renamed from: wS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8719wS {
    public static volatile List a = Q50.O;
    public static volatile long b;

    public static void a(List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a = list;
        b = jCurrentTimeMillis;
    }
}
