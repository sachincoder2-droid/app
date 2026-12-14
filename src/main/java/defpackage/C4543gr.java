package defpackage;

/* JADX INFO: renamed from: gr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4543gr extends AbstractC4811hr {
    public final String a;

    public C4543gr(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4543gr) && AbstractC2894ag3.b(this.a, ((C4543gr) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Text(text="), this.a, ")");
    }
}
