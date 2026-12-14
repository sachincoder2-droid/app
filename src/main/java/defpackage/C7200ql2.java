package defpackage;

/* JADX INFO: renamed from: ql2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7200ql2 implements InterfaceC8003tl2 {
    public final String a;

    public C7200ql2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7200ql2) && AbstractC2894ag3.b(this.a, ((C7200ql2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Cannot(why="), this.a, ")");
    }
}
