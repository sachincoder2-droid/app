package defpackage;

/* JADX INFO: renamed from: eQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3891eQ0 implements InterfaceC5765lQ0 {
    public final String a;

    public C3891eQ0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3891eQ0) && AbstractC2894ag3.b(this.a, ((C3891eQ0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotFound(path="), this.a, ")");
    }
}
