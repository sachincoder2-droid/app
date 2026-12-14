package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum Tf3 implements I43 {
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_GMV(3);

    public final int O;

    Tf3(int i) {
        this.O = i;
    }

    @Override // defpackage.I43
    public final int a() {
        return this.O;
    }
}
