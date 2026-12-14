package defpackage;

/* JADX INFO: renamed from: ih1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5038ih1 extends Exception {
    public final int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5038ih1(String str, int i) {
        super(str);
        Je3.f(str, "Provided message must not be empty.");
        this.O = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5038ih1(String str, Exception exc) {
        super(str, exc);
        Je3.f(str, "Provided message must not be empty.");
        this.O = 13;
    }
}
