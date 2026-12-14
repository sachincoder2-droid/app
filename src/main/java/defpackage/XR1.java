package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XR1 extends AbstractC5506kS1 {
    public final String a;

    public XR1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XR1) && AbstractC2894ag3.b(this.a, ((XR1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("BadImage(why="), this.a, ")");
    }
}
