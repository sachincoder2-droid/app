package defpackage;

/* JADX INFO: renamed from: Fq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0587Fq0 extends AbstractC7693sc3 {
    public final String a;

    public C0587Fq0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0587Fq0) && AbstractC2894ag3.b(this.a, ((C0587Fq0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Line(text="), this.a, ")");
    }
}
