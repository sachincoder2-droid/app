package defpackage;

import java.io.File;

/* JADX INFO: renamed from: vM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8428vM0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WM0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8428vM0(WM0 wm0, int i) {
        super(0);
        this.P = i;
        this.Q = wm0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return this.Q.k();
            case 1:
                return new File(this.Q.a.getFilesDir(), "tool_bundle.json");
            case 2:
                return Boolean.valueOf(this.Q.F());
            default:
                return this.Q.G();
        }
    }
}
