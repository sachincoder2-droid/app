package defpackage;

/* JADX INFO: renamed from: Mf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1269Mf extends AbstractC1789Rf {
    public final String a;

    public C1269Mf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1269Mf) && AbstractC2894ag3.b(this.a, ((C1269Mf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NoInput(app="), this.a, ")");
    }
}
