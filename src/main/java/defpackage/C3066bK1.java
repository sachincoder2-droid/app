package defpackage;

/* JADX INFO: renamed from: bK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3066bK1 {
    public final String a;

    public C3066bK1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3066bK1)) {
            return false;
        }
        return AbstractC2894ag3.b(this.a, ((C3066bK1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
