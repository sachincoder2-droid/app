package defpackage;

/* JADX INFO: renamed from: ib2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5010ib2 implements InterfaceC5276jb2 {
    public final String a;

    public C5010ib2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5010ib2) && AbstractC2894ag3.b(this.a, ((C5010ib2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(words="), this.a, ")");
    }
}
