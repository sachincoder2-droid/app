package defpackage;

/* JADX INFO: renamed from: Nx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1447Nx1 implements InterfaceC1551Ox1 {
    public final String a;

    public C1447Nx1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1447Nx1) && AbstractC2894ag3.b(this.a, ((C1447Nx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(why="), this.a, ")");
    }
}
