package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class FP2 {
    public final File a;
    public final long b;
    public final String c;
    public final int d;
    public final String e;
    public final long f;

    public FP2(File file, long j, String str, int i, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = file;
        this.b = j;
        this.c = str;
        this.d = i;
        this.e = str2;
        this.f = jCurrentTimeMillis;
    }
}
