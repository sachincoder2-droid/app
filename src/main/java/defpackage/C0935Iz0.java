package defpackage;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: renamed from: Iz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0935Iz0 extends SX {
    public final /* synthetic */ int n = 1;
    public final Object o;

    public C0935Iz0(Surface surface, Size size, int i) {
        super(size, i);
        this.o = surface;
    }

    @Override // defpackage.SX
    public final InterfaceFutureC7364rO0 e() {
        switch (this.n) {
            case 0:
                return Z03.f((Surface) this.o);
            default:
                return ((C1105Kp2) this.o).f;
        }
    }

    public C0935Iz0(Surface surface) {
        super(SX.k, 0);
        this.o = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0935Iz0(C1105Kp2 c1105Kp2, Size size) {
        super(size, 34);
        this.o = c1105Kp2;
    }
}
