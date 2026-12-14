package defpackage;

/* JADX INFO: renamed from: iQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4963iQ0 implements InterfaceC5765lQ0 {
    public final String a;

    public C4963iQ0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4963iQ0) && AbstractC2894ag3.b(this.a, ((C4963iQ0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Outside(path="), this.a, ")");
    }
}
