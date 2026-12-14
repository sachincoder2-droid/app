package defpackage;

/* JADX INFO: renamed from: Fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0538Fe implements InterfaceC0850Ie {
    public final String a;

    public C0538Fe(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0538Fe) && AbstractC2894ag3.b(this.a, ((C0538Fe) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotAuthorised(detail="), this.a, ")");
    }
}
