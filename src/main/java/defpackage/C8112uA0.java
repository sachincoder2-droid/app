package defpackage;

/* JADX INFO: renamed from: uA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8112uA0 extends AbstractC8380vA0 {
    public final String a;

    public C8112uA0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8112uA0) && AbstractC2894ag3.b(this.a, ((C8112uA0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ok(key="), this.a, ")");
    }
}
