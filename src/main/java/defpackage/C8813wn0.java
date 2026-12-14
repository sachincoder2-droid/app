package defpackage;

/* JADX INFO: renamed from: wn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8813wn0 extends AbstractC0055An0 {
    public final String a;

    public C8813wn0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8813wn0) && AbstractC2894ag3.b(this.a, ((C8813wn0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Error(message="), this.a, ")");
    }
}
