package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EN1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ float R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EN1(K k, float f, int i) {
        super(1);
        this.P = i;
        this.Q = k;
        this.R = f;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                Float fValueOf = Float.valueOf(this.R);
                return (Float) this.Q.j((String) obj, fValueOf);
            default:
                Float fValueOf2 = Float.valueOf(this.R);
                return (Float) this.Q.j((String) obj, fValueOf2);
        }
    }
}
