package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SL0 extends WL0 {
    public final String a;

    public SL0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SL0) && AbstractC2894ag3.b(this.a, ((SL0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("TrialOff(reason="), this.a, ")");
    }
}
