package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MO0 {
    public final Object a;

    public MO0(Object obj) {
        this.a = obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[Result: <");
        sb.append("Value: " + this.a);
        sb.append(">]");
        return sb.toString();
    }
}
