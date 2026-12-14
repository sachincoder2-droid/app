package defpackage;

/* JADX INFO: renamed from: uj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8260uj extends AbstractC8528vj {
    public final String a;

    public C8260uj(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8260uj) && AbstractC2894ag3.b(this.a, ((C8260uj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unsupported(label="), this.a, ")");
    }
}
