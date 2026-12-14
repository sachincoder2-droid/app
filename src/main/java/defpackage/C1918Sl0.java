package defpackage;

/* JADX INFO: renamed from: Sl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1918Sl0 extends Ra3 {
    public final String b;

    public C1918Sl0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1918Sl0) && AbstractC2894ag3.b(this.b, ((C1918Sl0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.b, ")");
    }
}
