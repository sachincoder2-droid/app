package defpackage;

/* JADX INFO: renamed from: sP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7638sP2 {
    public final C7370rP2 a;
    public final C7370rP2 b;
    public final float c;
    public final float d;

    public C7638sP2(C7370rP2 c7370rP2, C7370rP2 c7370rP3, float f, float f2) {
        this.a = c7370rP2;
        this.b = c7370rP3;
        this.c = f;
        this.d = f2;
    }

    public final String a() {
        String str = this.a.a;
        String str2 = this.b.a;
        return str.compareTo(str2) <= 0 ? NK.g(str, "|", str2) : NK.g(str2, "|", str);
    }

    public final float b() {
        return Math.min(this.c, this.d);
    }
}
