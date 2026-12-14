package defpackage;

/* JADX INFO: renamed from: kg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5568kg1 {
    public final long a;
    public final byte[] b;
    public int c;

    public C5568kg1(byte[] bArr, long j, int i) {
        this.a = j;
        this.b = bArr;
        this.c = i;
    }

    public final long a() {
        return this.b.length / 32;
    }
}
