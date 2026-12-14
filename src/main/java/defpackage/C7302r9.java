package defpackage;

/* JADX INFO: renamed from: r9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7302r9 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ D9 Q;
    public final /* synthetic */ C4964iQ1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7302r9(D9 d9, C4964iQ1 c4964iQ1, int i) {
        super(2);
        this.P = i;
        this.Q = d9;
        this.R = c4964iQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                C9274yW2 c9274yW2 = this.Q.a;
                ((C8054ty1) c9274yW2.j).i(fFloatValue);
                ((C8054ty1) c9274yW2.k).i(fFloatValue2);
                this.R.O = fFloatValue;
                break;
            default:
                float fFloatValue3 = ((Number) obj).floatValue();
                float fFloatValue4 = ((Number) obj2).floatValue();
                C9274yW2 c9274yW3 = this.Q.a;
                ((C8054ty1) c9274yW3.j).i(fFloatValue3);
                ((C8054ty1) c9274yW3.k).i(fFloatValue4);
                this.R.O = fFloatValue3;
                break;
        }
        return UG2.a;
    }
}
