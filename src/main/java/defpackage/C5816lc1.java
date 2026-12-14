package defpackage;

/* JADX INFO: renamed from: lc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5816lc1 implements InterfaceC6084mc1 {
    public final String a;

    public C5816lc1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5816lc1) && AbstractC2894ag3.b(this.a, ((C5816lc1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unknown(word="), this.a, ")");
    }
}
