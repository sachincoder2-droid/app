package defpackage;

/* JADX INFO: renamed from: Tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2037Tp implements InterfaceC2245Vp {
    public final String a;

    public C2037Tp(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2037Tp) && AbstractC2894ag3.b(this.a, ((C2037Tp) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Key(accessKey="), this.a, ")");
    }
}
