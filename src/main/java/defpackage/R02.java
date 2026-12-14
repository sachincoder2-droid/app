package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class R02 implements InterfaceC2483Xw1 {
    public final int O;
    public final List P;
    public Float Q = null;
    public Float R = null;
    public K02 S = null;
    public K02 T = null;

    public R02(int i, List list) {
        this.O = i;
        this.P = list;
    }

    @Override // defpackage.InterfaceC2483Xw1
    public final boolean D() {
        return this.P.contains(this);
    }
}
