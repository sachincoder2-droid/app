package defpackage;

/* JADX INFO: renamed from: ys2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9371ys2 extends AbstractC0493Es2 {
    public final String b;

    public C9371ys2(String str) {
        super("permission");
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9371ys2) && AbstractC2894ag3.b(this.b, ((C9371ys2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("PermissionMissing(which="), this.b, ")");
    }
}
