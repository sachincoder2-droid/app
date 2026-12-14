package defpackage;

/* JADX INFO: renamed from: Cs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0284Cs1 implements InterfaceC0492Es1 {
    public final String a;

    public C0284Cs1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0284Cs1) && AbstractC2894ag3.b(this.a, ((C0284Cs1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unreadable(detail="), this.a, ")");
    }
}
