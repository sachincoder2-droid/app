package defpackage;

/* JADX INFO: renamed from: ac1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2872ac1 implements InterfaceC6084mc1 {
    public final String a;

    public C2872ac1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2872ac1) && AbstractC2894ag3.b(this.a, ((C2872ac1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("HostingDown(state="), this.a, ")");
    }
}
