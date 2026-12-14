package defpackage;

/* JADX INFO: renamed from: Ul0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2126Ul0 extends Ra3 {
    public final String b;

    public C2126Ul0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2126Ul0) && AbstractC2894ag3.b(this.b, ((C2126Ul0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("UpToDate(sha="), this.b, ")");
    }
}
