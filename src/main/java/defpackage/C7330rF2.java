package defpackage;

/* JADX INFO: renamed from: rF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7330rF2 extends AbstractC7063qF2 {
    public final /* synthetic */ int R;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                int i = this.Q;
                this.Q = i + 2;
                Object[] objArr = this.O;
                return new JU0(objArr[i], objArr[i + 1]);
            case 1:
                int i2 = this.Q;
                this.Q = i2 + 2;
                return this.O[i2];
            default:
                int i3 = this.Q;
                this.Q = i3 + 2;
                return this.O[i3 + 1];
        }
    }
}
