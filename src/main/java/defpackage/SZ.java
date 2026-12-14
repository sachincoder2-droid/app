package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SZ implements InterfaceC5485kN0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ List P;
    public final /* synthetic */ C1192Ll1 Q;

    public SZ(C1192Ll1 c1192Ll1, C2628Zg2 c2628Zg2, boolean z) {
        this.O = z;
        this.P = c2628Zg2;
        this.Q = c1192Ll1;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        boolean z = this.O;
        C1192Ll1 c1192Ll1 = this.Q;
        List list = this.P;
        if (z && !list.contains(c1192Ll1)) {
            list.add(c1192Ll1);
        }
        if (enumC3077bN0 == EnumC3077bN0.ON_START && !list.contains(c1192Ll1)) {
            list.add(c1192Ll1);
        }
        if (enumC3077bN0 == EnumC3077bN0.ON_STOP) {
            list.remove(c1192Ll1);
        }
    }
}
