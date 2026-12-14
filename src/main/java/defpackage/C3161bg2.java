package defpackage;

/* JADX INFO: renamed from: bg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3161bg2 extends A03 {
    public final C7739sm2 b;

    public C3161bg2(C7739sm2 c7739sm2) {
        this.b = c7739sm2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3161bg2) && AbstractC2894ag3.b(this.b, ((C3161bg2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Played(step=" + this.b + ")";
    }
}
