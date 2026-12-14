package defpackage;

/* JADX INFO: renamed from: bW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3112bW {
    public final C3345cN1 a;
    public final boolean b;

    public C3112bW(C3345cN1 c3345cN1, boolean z) {
        this.a = c3345cN1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3112bW)) {
            return false;
        }
        C3112bW c3112bW = (C3112bW) obj;
        return c3112bW.a.equals(this.a) && c3112bW.b == this.b;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
