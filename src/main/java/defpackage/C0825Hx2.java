package defpackage;

/* JADX INFO: renamed from: Hx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0825Hx2 extends AbstractC0929Ix2 {
    public final String b;

    public C0825Hx2(String str) {
        super("FAILED");
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0825Hx2) && AbstractC2894ag3.b(this.b, ((C0825Hx2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.b, ")");
    }
}
