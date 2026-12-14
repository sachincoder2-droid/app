package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class VF2 extends WF2 {
    public final /* synthetic */ WF2 a;

    public VF2(WF2 wf2) {
        this.a = wf2;
    }

    @Override // defpackage.WF2
    public final Object read(HE0 he0) {
        if (he0.s0() != IE0.W) {
            return this.a.read(he0);
        }
        he0.c0();
        return null;
    }

    @Override // defpackage.WF2
    public final void write(OE0 oe0, Object obj) throws IOException {
        if (obj == null) {
            oe0.F();
        } else {
            this.a.write(oe0, obj);
        }
    }
}
