package defpackage;

/* JADX INFO: renamed from: Of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1477Of extends AbstractC1789Rf {
    public final String a;

    public C1477Of(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1477Of) && AbstractC2894ag3.b(this.a, ((C1477Of) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotOpened(app="), this.a, ")");
    }
}
