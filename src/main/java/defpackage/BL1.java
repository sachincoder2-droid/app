package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class BL1 {
    public final Map a;

    public /* synthetic */ BL1() {
        this(R50.O);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BL1) && AbstractC2894ag3.b(this.a, ((BL1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Card(fields=" + this.a + ")";
    }

    public BL1(Map map) {
        this.a = map;
    }
}
