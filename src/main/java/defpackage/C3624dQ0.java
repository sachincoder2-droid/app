package defpackage;

/* JADX INFO: renamed from: dQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3624dQ0 implements InterfaceC5765lQ0 {
    public final String a;

    public C3624dQ0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3624dQ0) && AbstractC2894ag3.b(this.a, ((C3624dQ0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotApk(path="), this.a, ")");
    }
}
