package defpackage;

/* JADX INFO: renamed from: Uq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2147Uq1 implements InterfaceC2355Wq1 {
    public final String a;

    public C2147Uq1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2147Uq1) && AbstractC2894ag3.b(this.a, ((C2147Uq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Here(voice="), this.a, ")");
    }
}
