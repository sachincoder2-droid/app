package defpackage;

/* JADX INFO: renamed from: yC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9192yC0 {
    public final int a;
    public final int b;
    public final Object c;

    public C9192yC0(int i, int i2, MJ0 mj0) {
        this.a = i;
        this.b = i2;
        this.c = mj0;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("startIndex should be >= 0, but was ", i).toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("size should be >0, but was ", i2).toString());
        }
    }
}
