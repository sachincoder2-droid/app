package defpackage;

import java.util.List;

/* JADX INFO: renamed from: oT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6581oT0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ C8322uy1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6581oT0(List list, C8322uy1 c8322uy1, int i) {
        super(1);
        this.P = i;
        this.Q = list;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.R.i(((Number) this.Q.get(((Number) obj).intValue())).intValue());
                break;
            default:
                this.R.i(((Number) this.Q.get(((Number) obj).intValue())).intValue());
                break;
        }
        return UG2.a;
    }
}
