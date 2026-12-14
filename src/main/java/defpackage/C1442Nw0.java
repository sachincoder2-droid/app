package defpackage;

/* JADX INFO: renamed from: Nw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1442Nw0 extends AbstractC3959ef3 {
    public final String a;

    public C1442Nw0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1442Nw0) && AbstractC2894ag3.b(this.a, ((C1442Nw0) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Empty(message="), this.a, ")");
    }
}
